import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arrA = new int[10];
        for (int i = 0; i < arrA.length; i++) {
            arrA[i] = i + 1;
        }
        System.out.println("a: " + Arrays.toString(arrA));

        int[] arrB = new int[11];
        for (int i = 0; i < arrB.length; i++) {
            arrB[i] = i * 2;
        }
        System.out.println("b: " + Arrays.toString(arrB));

        int[] arrC = new int[10];
        for (int i = 0; i < arrC.length; i++) {
            arrC[i] = i * i;
        }
        System.out.println("c: " + Arrays.toString(arrC));

        int[] arrD = new int[10];
        for (int i = 0; i < arrD.length; i++) {
            arrD[i] = i * 0;
        }
        System.out.println("d: " + Arrays.toString(arrD));

        int[] arrE = new int[]{1, 4, 9, 16, 9, 7, 4, 9, 11};
        System.out.println("e: " + Arrays.toString(arrE));

        int[] arrF = new int[10];
        for (int i = 0; i < arrD.length; i++) {
            arrF[i] = i % 2;
        }
        System.out.println("f: " + Arrays.toString(arrF));

        int[] arrG = new int[10];
        for (int i = 0; i < arrG.length; i++) {
            arrG[i] = i % 5;
        }
        System.out.println("g: " + Arrays.toString(arrG));
    }
}



