package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes41.dex */
public final class ce {
    public static byte[] a;
    public static String[] b = {"kp6SsA", "cHE4dQ", "JKekrA", "XBxOHQ", "CSnpKw", "VwcThw", "wkp6Sg", "1cHE4Q"};
    public static int[] c;

    public static int a(int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 >> 1) | Integer.MIN_VALUE;
        }
        return (i << i2) | ((i3 & i) >>> (32 - i2));
    }

    public static int b(int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < 15; i3++) {
            i2 = (i2 << 2) | 1;
        }
        return ((i & i2) << 1) | (((i2 << 1) & i) >>> 1);
    }

    public static String a() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(bw.c("EQUVT"));
            keyGenerator.init(128, secureRandom);
            return bz.a(keyGenerator.generateKey().getEncoded());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int[] b() {
        int[] iArr = c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[8];
        int i = 0;
        while (true) {
            String[] strArr = b;
            if (i < strArr.length) {
                byte[] bArrB = bp.b(strArr[i]);
                iArr2[i] = ((bArrB[0] & 255) << 24) | (bArrB[3] & 255) | ((bArrB[2] & 255) << 8) | ((bArrB[1] & 255) << 16);
                i++;
            } else {
                return iArr2;
            }
        }
    }

    public static String a(String str) {
        return bs.a(str);
    }

    public static String b(String str) {
        try {
            return bz.a(a(str.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            if (a == null) {
                a = bw.c("YAAAAAAAAAAAAAAAAAAAAAA").getBytes();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(a);
            SecretKeySpec secretKeySpec = new SecretKeySpec(a(b()).getBytes("UTF-8"), bw.c("EQUVT"));
            Cipher cipher = Cipher.getInstance(bw.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                sb.append(a(a(b(iArr[i]), i)));
            }
        }
        return sb.toString();
    }

    public static String a(int i) {
        char[] cArr = new char[4];
        int i2 = 0;
        do {
            char c2 = (char) ((i >>> (i2 * 8)) & 255);
            cArr[(4 - i2) - 1] = c2;
            String strRelease = " ";
            int i3 = 0;
            do {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(((Integer.MIN_VALUE >>> i3) & c2) >>> (31 - i3));
                strRelease = StringBuilderCache.release(sb);
                i3++;
            } while (i3 < 32);
            i2++;
        } while (i2 < 4);
        return new String(cArr);
    }
}
