package com.byted.cast.linkcommon.security;

import android.text.TextUtils;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes40.dex */
public class SecurityUtil {
    public static final Object TAG = "SecurityUtil";

    public static byte[] getKey(String str) {
        if (str != null) {
            return str.getBytes();
        }
        return new byte[24];
    }

    public static String encode(String str) {
        byte[] bArrEncrypt = encrypt(str, "hijdkljdkjafjajd");
        if (bArrEncrypt == null) {
            return "";
        }
        return Base64.encodeToString(bArrEncrypt, 2);
    }

    public static String decode(String str) {
        byte[] bArrDecrypt;
        try {
            bArrDecrypt = decrypt(Base64.decode(str.getBytes(), 2), "hijdkljdkjafjajd");
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            bArrDecrypt = null;
        }
        if (bArrDecrypt == null) {
            return "";
        }
        return new String(bArrDecrypt);
    }

    public static String encode(String str, String str2) {
        return Base64.encodeToString(encrypt(str, "hijdkljdkjafjajd", str2), 2);
    }

    public static String decode(String str, String str2) {
        byte[] bArrDecrypt;
        try {
            bArrDecrypt = decrypt(Base64.decode(str.getBytes(), 2), "hijdkljdkjafjajd", str2);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            bArrDecrypt = null;
        }
        if (bArrDecrypt == null) {
            return "";
        }
        return new String(bArrDecrypt);
    }

    public static byte[] decrypt(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(getKey(str), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] encrypt(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(getKey(str2), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            byte[] bytes = str.getBytes("utf-8");
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bytes);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] decrypt(byte[] bArr, String str, String str2) {
        try {
            if (TextUtils.equals(str2, "AES/ECB/PKCS5Padding")) {
                SecretKeySpec secretKeySpec = new SecretKeySpec(getKey(str), "AES");
                Cipher cipher = Cipher.getInstance(str2);
                cipher.init(2, secretKeySpec);
                return cipher.doFinal(bArr);
            }
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
            Cipher cipher2 = Cipher.getInstance(str2);
            cipher2.init(2, secretKeySpec2, new IvParameterSpec(secretKeySpec2.getEncoded(), 0, 16));
            return cipher2.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] encrypt(String str, String str2, String str3) {
        try {
            if (TextUtils.equals(str3, "AES/ECB/PKCS5Padding")) {
                SecretKeySpec secretKeySpec = new SecretKeySpec(getKey(str2), "AES");
                Cipher cipher = Cipher.getInstance(str3);
                byte[] bytes = str.getBytes("utf-8");
                cipher.init(1, secretKeySpec);
                return cipher.doFinal(bytes);
            }
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(str2.getBytes("UTF-8"), "AES");
            Cipher cipher2 = Cipher.getInstance(str3);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(secretKeySpec2.getEncoded(), 0, 16);
            byte[] bytes2 = str.getBytes("UTF-8");
            cipher2.init(1, secretKeySpec2, ivParameterSpec);
            return cipher2.doFinal(bytes2);
        } catch (Throwable unused) {
            return null;
        }
    }
}
