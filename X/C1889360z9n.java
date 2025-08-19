package X;

import java.io.UnsupportedEncodingException;

/* renamed from: X.0z9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889360z9n {
    public static InterfaceC1888910z94 LIZ;
    public static boolean LIZIZ;
    public static final byte[] LIZJ = LIZ("RIFF");
    public static final byte[] LIZLLL = LIZ("WEBP");
    public static final byte[] LJ = LIZ("VP8 ");
    public static final byte[] LJFF = LIZ("VP8L");
    public static final byte[] LJI = LIZ("VP8X");

    public static byte[] LIZ(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }

    public static boolean LIZIZ(byte[] bArr) {
        boolean z;
        boolean zLIZLLL = LIZLLL(12, bArr, LJI);
        if ((bArr[20] & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZLLL && z) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(int i, byte[] bArr) {
        if (i < 20 || !LIZLLL(0, bArr, LIZJ) || !LIZLLL(8, bArr, LIZLLL)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(int i, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
