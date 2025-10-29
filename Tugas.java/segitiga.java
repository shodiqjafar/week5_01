import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner uinput = new Scanner(System.in);
        float nLuas,nKeliling;

        System.out.print("masukkan tinggi alas :");
        float tinngi = uinput.nextFloat();

        System.out.print("Masukkan alas: ");
        float alas = uinput.nextFloat(); 

        System.out.print("masukan keliling:");
        float keliling = uinput.nextFloat();

        System.out.print("masukkan panjang sisi A:");
        float panjangSisiA = uinput.nextFloat();

        System.out.print("masukkan panjang sisi B:");
        float panajangSisiB = uinput.nextFloat();

        System.out.print("masukkan panjang sisi C:");
        float panajangSisiC = uinput.nextFloat(); 



        





        System.out.println("hasil luas dan keliling segitiga ");
        
        System.out.println("keliling segitiga = " + panjangSisiA+panajangSisiB+panajangSisiC);
        System.out.println("hasil luas segitiga =" + alas*tinngi*0.5);
        



    }

}