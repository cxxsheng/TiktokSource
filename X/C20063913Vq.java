package X;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.13Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20063913Vq {
    public static final MessageDigest LIZ;
    public static final char[] LIZIZ;

    static {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        LIZ = messageDigest;
        LIZIZ = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String LIZ(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = LIZ;
        if (messageDigest == null) {
            return "";
        }
        byte[] bytes = str.getBytes(C20146313lS.LIZIZ);
        synchronized (C20063913Vq.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        if (bArrDigest != null && bArrDigest.length != 0) {
            char[] cArr = new char[bArrDigest.length << 1];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                char[] cArr2 = LIZIZ;
                cArr[i] = cArr2[(b & 240) >> 4];
                i = i2 + 1;
                cArr[i2] = cArr2[b & 15];
            }
            return new String(cArr);
        }
        return null;
    }
}
