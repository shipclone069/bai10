/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class bai10 {
 public static void main(String[] args) {
        System.out.println("CHUONG TRINH TINH SO TRUNG BINH CONG");
        Scanner nhap = new Scanner(System.in);
        System.out.println("Nhap so:");
        int so = nhap.nextInt();
        int tong =0;
        int dem =0;
        for (int i = 27; i <= 250; i++) {
            if (i % so == 0) {
                tong += i;
                dem++;
            }
        }
         if (dem > 0) {
            double trungbinh = (double) tong / dem;
            System.out.println("Trung binh cong cac so tu 27 den 50 chia het cho " + so + " la: " + trungbinh);
        } else {
            System.out.println("Khong co so nao 27 đến 50 chia het cho " + so + ".");
        }
    }
}