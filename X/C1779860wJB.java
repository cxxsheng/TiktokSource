package X;

import com.google.zxing.FormatException;
import java.io.UnsupportedEncodingException;

/* renamed from: X.0wJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779860wJB {
    public static final char[] LIZ = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static char LJFF(int i) throws FormatException {
        char[] cArr = LIZ;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }

    public static void LIZJ(C1779900wJF c1779900wJF, StringBuilder sb, int i) throws FormatException {
        int i2;
        if (i * 13 <= c1779900wJF.LIZ()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int iLIZIZ = c1779900wJF.LIZIZ(13);
                int i4 = (iLIZIZ % 96) | ((iLIZIZ / 96) << 8);
                if (i4 < 2560) {
                    i2 = 41377;
                } else {
                    i2 = 42657;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) (i5 >> 8);
                bArr[i3 + 1] = (byte) i5;
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void LIZLLL(C1779900wJF c1779900wJF, StringBuilder sb, int i) throws FormatException {
        int i2;
        if (i * 13 <= c1779900wJF.LIZ()) {
            byte[] bArr = new byte[i * 2];
            int i3 = 0;
            while (i > 0) {
                int iLIZIZ = c1779900wJF.LIZIZ(13);
                int i4 = (iLIZIZ % 192) | ((iLIZIZ / 192) << 8);
                if (i4 < 7936) {
                    i2 = 33088;
                } else {
                    i2 = 49472;
                }
                int i5 = i4 + i2;
                bArr[i3] = (byte) (i5 >> 8);
                bArr[i3 + 1] = (byte) i5;
                i3 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static void LJ(C1779900wJF c1779900wJF, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (c1779900wJF.LIZ() >= 10) {
                int iLIZIZ = c1779900wJF.LIZIZ(10);
                if (iLIZIZ < 1000) {
                    sb.append(LJFF(iLIZIZ / 100));
                    sb.append(LJFF((iLIZIZ / 10) % 10));
                    sb.append(LJFF(iLIZIZ % 10));
                    i -= 3;
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        if (i == 2) {
            if (c1779900wJF.LIZ() >= 7) {
                int iLIZIZ2 = c1779900wJF.LIZIZ(7);
                if (iLIZIZ2 < 100) {
                    sb.append(LJFF(iLIZIZ2 / 10));
                    sb.append(LJFF(iLIZIZ2 % 10));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        if (i == 1) {
            if (c1779900wJF.LIZ() >= 4) {
                int iLIZIZ3 = c1779900wJF.LIZIZ(4);
                if (iLIZIZ3 < 10) {
                    sb.append(LJFF(iLIZIZ3));
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1779900wJF r5, java.lang.StringBuilder r6, int r7, boolean r8) throws com.google.zxing.FormatException {
        /*
            int r4 = r6.length()
        L4:
            r3 = 1
            if (r7 <= r3) goto L2d
            int r1 = r5.LIZ()
            r0 = 11
            if (r1 < r0) goto L28
            int r1 = r5.LIZIZ(r0)
            int r0 = r1 / 45
            char r0 = LJFF(r0)
            r6.append(r0)
            int r0 = r1 % 45
            char r0 = LJFF(r0)
            r6.append(r0)
            int r7 = r7 + (-2)
            goto L4
        L28:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        L2d:
            if (r7 != r3) goto L41
            int r1 = r5.LIZ()
            r0 = 6
            if (r1 < r0) goto L6d
            int r0 = r5.LIZIZ(r0)
            char r0 = LJFF(r0)
            r6.append(r0)
        L41:
            if (r8 == 0) goto L6c
        L43:
            int r0 = r6.length()
            if (r4 >= r0) goto L6c
            char r0 = r6.charAt(r4)
            r2 = 37
            if (r0 != r2) goto L63
            int r0 = r6.length()
            int r0 = r0 - r3
            if (r4 >= r0) goto L66
            int r1 = r4 + 1
            char r0 = r6.charAt(r1)
            if (r0 != r2) goto L66
            r6.deleteCharAt(r1)
        L63:
            int r4 = r4 + 1
            goto L43
        L66:
            r0 = 29
            r6.setCharAt(r4, r0)
            goto L63
        L6c:
            return
        L6d:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779860wJB.LIZ(X.0wJF, java.lang.StringBuilder, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb A[PHI: r18
      0x00fb: PHI (r18v6 int) = (r18v1 int), (r18v5 int), (r18v1 int) binds: [B:81:0x00de, B:89:0x00f6, B:31:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1779900wJF r20, java.lang.StringBuilder r21, int r22, com.google.zxing.common.CharacterSetECI r23, java.util.Collection<byte[]> r24, java.util.Map<com.google.zxing.DecodeHintType, ?> r25) throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779860wJB.LIZIZ(X.0wJF, java.lang.StringBuilder, int, com.google.zxing.common.CharacterSetECI, java.util.Collection, java.util.Map):void");
    }
}
