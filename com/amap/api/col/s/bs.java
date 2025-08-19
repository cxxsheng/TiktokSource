package com.amap.api.col.s;

import com.GlobalProxyLancet;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes41.dex */
public final class bs {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return bw.e(c(str));
    }

    public static String b(String str) {
        return bw.f(d(str));
    }

    public static byte[] d(String str) {
        try {
            return e(str);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new byte[0];
        }
    }

    public static String a(byte[] bArr) {
        return bw.e(a(bArr, bw.c("ETUQ1")));
    }

    public static byte[] c(String str) {
        try {
            return e(str);
        } catch (Throwable th) {
            ci.a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    public static byte[] e(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(bw.c("ETUQ1"));
        messageDigest.update(bw.a(str));
        return messageDigest.digest();
    }

    public static byte[] a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            ci.a(th, "MD5", "gmb");
            return null;
        }
    }
}
