package X;

/* renamed from: X.1FiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318521FiR {
    public static final boolean LIZ = !"little".equals(System.getProperty("sun.cpu.endian"));
    public static final C2318521FiR LIZIZ = new C2318521FiR();

    public static long LIZLLL(int i, long j) {
        if (i == 0) {
            return j;
        }
        return (j << (64 - i)) | (j >>> i);
    }

    public static long LIZJ(long j, long j2) {
        C2318541FiT c2318541FiT = new C2318541FiT(j, j2);
        long j3 = c2318541FiT.LIZ;
        long j4 = c2318541FiT.LIZIZ;
        long j5 = (j3 ^ j4) * (-7070675565921424023L);
        long j6 = ((j5 ^ (j5 >>> 47)) ^ j4) * (-7070675565921424023L);
        return (j6 ^ (j6 >>> 47)) * (-7070675565921424023L);
    }

    public static int LIZ(int i, byte[] bArr) {
        C2318531FiS c2318531FiS = new C2318531FiS(4, LIZ);
        int i2 = 0;
        while (true) {
            int i3 = c2318531FiS.LIZJ;
            int i4 = c2318531FiS.LIZ;
            if (i3 < i4) {
                if (!c2318531FiS.LIZIZ) {
                    c2318531FiS.LIZJ = i3 + 1;
                } else {
                    c2318531FiS.LIZJ = i3 + 1;
                    i3 = (i4 - 1) - i3;
                }
                i2 |= (bArr[i3 + i] & 255) << (i3 * 8);
            } else {
                return i2;
            }
        }
    }

    public static long LIZIZ(int i, byte[] bArr) {
        C2318531FiS c2318531FiS = new C2318531FiS(8, LIZ);
        long j = 0;
        while (true) {
            int i2 = c2318531FiS.LIZJ;
            int i3 = c2318531FiS.LIZ;
            if (i2 < i3) {
                if (!c2318531FiS.LIZIZ) {
                    c2318531FiS.LIZJ = i2 + 1;
                } else {
                    c2318531FiS.LIZJ = i2 + 1;
                    i2 = (i3 - 1) - i2;
                }
                j |= (bArr[i2 + i] & 255) << (i2 * 8);
            } else {
                return j;
            }
        }
    }

    public static C2318541FiT LJ(int i, long j, long j2, byte[] bArr) {
        long jLIZIZ = LIZIZ(i, bArr);
        long jLIZIZ2 = LIZIZ(i + 8, bArr);
        long jLIZIZ3 = LIZIZ(i + 16, bArr);
        long jLIZIZ4 = LIZIZ(i + 24, bArr);
        long j3 = j + jLIZIZ;
        long j4 = jLIZIZ2 + j3 + jLIZIZ3;
        return new C2318541FiT(j4 + jLIZIZ4, LIZLLL(21, j2 + j3 + jLIZIZ4) + LIZLLL(44, j4) + j3);
    }
}
