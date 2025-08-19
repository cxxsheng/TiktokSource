package X;

import java.util.Arrays;

/* renamed from: X.1Bf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214501Bf3 {
    public static final char[] LIZ;
    public static final boolean[] LIZIZ;

    static {
        char[] cArr = new char[512];
        for (int i = 0; i < 256; i++) {
            cArr[i] = "0123456789abcdef".charAt(i >>> 4);
            cArr[i | 256] = "0123456789abcdef".charAt(i & 15);
        }
        LIZ = cArr;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i2 = 0;
        do {
            bArr["0123456789abcdef".charAt(i2)] = (byte) i2;
            i2++;
        } while (i2 < 16);
        boolean[] zArr = new boolean[65535];
        int i3 = 0;
        while (true) {
            boolean z = false;
            while (true) {
                zArr[i3] = z;
                i3++;
                if (i3 < 65535) {
                    if (48 > i3 || (i3 > 57 && (97 > i3 || i3 > 102))) {
                        break;
                    } else {
                        z = true;
                    }
                } else {
                    LIZIZ = zArr;
                    return;
                }
            }
        }
    }

    public static void LIZ(byte b, int i, char[] cArr) {
        int i2 = b & 255;
        char[] cArr2 = LIZ;
        cArr[i] = cArr2[i2];
        cArr[i + 1] = cArr2[i2 | 256];
    }

    public static void LIZIZ(long j, char[] cArr, int i) {
        LIZ((byte) ((j >> 56) & 255), i, cArr);
        LIZ((byte) ((j >> 48) & 255), i + 2, cArr);
        LIZ((byte) ((j >> 40) & 255), i + 4, cArr);
        LIZ((byte) ((j >> 32) & 255), i + 6, cArr);
        LIZ((byte) ((j >> 24) & 255), i + 8, cArr);
        LIZ((byte) ((j >> 16) & 255), i + 10, cArr);
        LIZ((byte) ((j >> 8) & 255), i + 12, cArr);
        LIZ((byte) (j & 255), i + 14, cArr);
    }
}
