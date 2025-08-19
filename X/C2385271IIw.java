package X;

/* renamed from: X.1IIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385271IIw {
    public static int LIZIZ(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return LIZ(i, C2385281IIx.LIZ, C2385281IIx.LIZIZ);
        }
        if (7000 <= i && i < 14000) {
            return LIZ(i - 7000, C2385291IIy.LIZ, C2385291IIy.LIZIZ);
        }
        return LIZ(i - 14000, C2385301IIz.LIZ, C2385301IIz.LIZIZ);
    }

    public static String LIZJ(char c) {
        if (19968 <= c) {
            if (c <= 40869 && LIZIZ(c) > 0) {
                return C2385261IIv.LIZIZ[LIZIZ(c)];
            }
        } else if (12295 == c) {
            return "LING";
        }
        return String.valueOf(c);
    }

    public static short LIZ(int i, byte[] bArr, byte[] bArr2) {
        short s = (short) (bArr2[i] & 255);
        if ((bArr[i / 8] & C2385261IIv.LIZ[i % 8]) != 0) {
            return (short) (s | 256);
        }
        return s;
    }
}
