package X;

/* renamed from: X.1FiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318471FiM {
    public static final boolean LIZ = !"little".equals(System.getProperty("sun.cpu.endian"));
    public static final C2318471FiM LIZIZ = new C2318471FiM();

    public static long LIZLLL(int i, long j) {
        if (i == 0) {
            return j;
        }
        return (j << (64 - i)) | (j >>> i);
    }

    public static long LIZJ(long j, long j2) {
        C2318491FiO c2318491FiO = new C2318491FiO(j, j2);
        long j3 = c2318491FiO.LIZ;
        long j4 = c2318491FiO.LIZIZ;
        long j5 = (j3 ^ j4) * (-7070675565921424023L);
        long j6 = ((j5 ^ (j5 >>> 47)) ^ j4) * (-7070675565921424023L);
        return (j6 ^ (j6 >>> 47)) * (-7070675565921424023L);
    }

    public static int LIZ(int i, byte[] bArr) {
        C2318481FiN c2318481FiN = new C2318481FiN(4, LIZ);
        int i2 = 0;
        while (true) {
            int i3 = c2318481FiN.LIZJ;
            int i4 = c2318481FiN.LIZ;
            if (i3 < i4) {
                if (!c2318481FiN.LIZIZ) {
                    c2318481FiN.LIZJ = i3 + 1;
                } else {
                    c2318481FiN.LIZJ = i3 + 1;
                    i3 = (i4 - 1) - i3;
                }
                i2 |= (bArr[i3 + i] & 255) << (i3 * 8);
            } else {
                return i2;
            }
        }
    }

    public static long LIZIZ(int i, byte[] bArr) {
        C2318481FiN c2318481FiN = new C2318481FiN(8, LIZ);
        long j = 0;
        while (true) {
            int i2 = c2318481FiN.LIZJ;
            int i3 = c2318481FiN.LIZ;
            if (i2 < i3) {
                if (!c2318481FiN.LIZIZ) {
                    c2318481FiN.LIZJ = i2 + 1;
                } else {
                    c2318481FiN.LIZJ = i2 + 1;
                    i2 = (i3 - 1) - i2;
                }
                j |= (bArr[i2 + i] & 255) << (i2 * 8);
            } else {
                return j;
            }
        }
    }

    public static C2318491FiO LJ(int i, long j, long j2, byte[] bArr) {
        long jLIZIZ = LIZIZ(i, bArr);
        long jLIZIZ2 = LIZIZ(i + 8, bArr);
        long jLIZIZ3 = LIZIZ(i + 16, bArr);
        long jLIZIZ4 = LIZIZ(i + 24, bArr);
        long j3 = j + jLIZIZ;
        long j4 = jLIZIZ2 + j3 + jLIZIZ3;
        return new C2318491FiO(j4 + jLIZIZ4, LIZLLL(21, j2 + j3 + jLIZIZ4) + LIZLLL(44, j4) + j3);
    }
}
