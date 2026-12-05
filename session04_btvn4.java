import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class session04_btvn4 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Khoi tao mang
        System.out.println("Nhap kich thuoc mang: ");
        int size = Integer.parseInt(sc.nextLine());
        int[] array = new int[size];
        if(size ==0){
            System.err.println("Kich thuoc rong");
            return;
        }else{
            System.out.println("Nhap cac phan tu trong mang: ");
            for (int i=0; i< array.length; i++){
                System.out.print("");
                array[i] = Integer.parseInt(sc.nextLine());
            }
        }

        // Dao nguoc mang
        for (int i=0; i< array.length /2; i++){
            // Hoan doi
            int temp = array[i];
            array[i] = array[array.length -1 -i];
            array[array.length -1 -i] = temp;
        }

        // In ra ket qua
        System.out.println("Mang sau khi da sap xep dao chieu: ");
        System.out.println(Arrays.toString(array));

        // Dong may nhap
        sc.close();
    }
}