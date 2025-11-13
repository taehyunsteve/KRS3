import java.util.ArrayList;
import java.util.Scanner;

class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }
}

class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> daftarMK;
    private static final int MAKS_SKS = 24;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarMK = new ArrayList<>();
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public int getTotalSks() {
        int total = 0;
        for (MataKuliah mk : daftarMK) {
            total += mk.getSks();
        }
        return total;
    }

    public boolean tambahMataKuliah(MataKuliah mk) {
        int totalSetelahTambah = getTotalSks() + mk.getSks();
        if (totalSetelahTambah > MAKS_SKS) {
            return false; 
        }
        daftarMK.add(mk);
        return true;
    }

    public void cetakKRS() {
        System.out.println("====================================");
        System.out.println("           KARTU RENCANA STUDI      ");
        System.out.println("====================================");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("------------------------------------");
        System.out.println("Daftar Mata Kuliah yang Diambil:");
        if (daftarMK.isEmpty()) {
            System.out.println("(Belum ada mata kuliah yang diambil)");
        } else {
            System.out.printf("%-4s %-10s %-25s %-3s%n", "No", "Kode", "Nama Mata Kuliah", "SKS");
            System.out.println("--------------------------------------------------------");
            int no = 1;
            for (MataKuliah mk : daftarMK) {
                System.out.printf("%-4d %-10s %-25s %-3d%n",
                        no,
                        mk.getKode(),
                        mk.getNama(),
                        mk.getSks());
                no++;
            }
            System.out.println("--------------------------------------------------------");
            System.out.println("Total SKS: " + getTotalSks());
        }
        System.out.println("====================================");
        System.out.println();
        System.out.println("Malang, ....................");
        System.out.println();
        System.out.println("TTD Mahasiswa:");
        System.out.println(nama + " (" + nim + ")");
        System.out.println();
        System.out.println("TTD KPS:");
        System.out.println("..................................");
    }
}

public class MainKRS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        boolean lanjut = true;
        while (lanjut) {
            System.out.println();
            System.out.println("Total SKS saat ini: " + mhs.getTotalSks() + " (maksimal 24 SKS)");
            if (mhs.getTotalSks() == 24) {
                System.out.println("Total SKS sudah mencapai batas maksimal. Tidak bisa menambah mata kuliah lagi.");
                break;
            }

            System.out.print("Tambah mata kuliah? (y/n): ");
            String pilih = input.nextLine();

            if (pilih.equalsIgnoreCase("n")) {
                lanjut = false;
            } else if (pilih.equalsIgnoreCase("y")) {
                System.out.print("Masukkan kode mata kuliah  : ");
                String kode = input.nextLine();
                System.out.print("Masukkan nama mata kuliah  : ");
                String namaMK = input.nextLine();
                System.out.print("Masukkan SKS mata kuliah   : ");
                int sks = Integer.parseInt(input.nextLine());

                MataKuliah mkBaru = new MataKuliah(kode, namaMK, sks);

                if (mhs.tambahMataKuliah(mkBaru)) {
                    System.out.println("Mata kuliah berhasil ditambahkan.");
                } else {
                    System.out.println("Gagal menambahkan mata kuliah.");
                    System.out.println("Penambahan SKS akan melebihi batas maksimal 24 SKS.");
                }

            } else {
                System.out.println("Pilihan tidak dikenal. Silakan masukkan 'y' atau 'n'.");
            }
        }

        System.out.println();
        mhs.cetakKRS();

        input.close();
    }
}
