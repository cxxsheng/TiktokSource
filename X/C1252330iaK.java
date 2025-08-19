package X;

import java.text.SimpleDateFormat;

/* renamed from: X.0iaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252330iaK {
    public static final Object LIZ;
    public static char[] LIZIZ;
    public static final char[] LIZJ;

    static {
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        LIZ = new Object();
        LIZIZ = new char[29];
        LIZJ = new char[29];
    }

    public static String LIZ(long j) {
        String str;
        synchronized (LIZ) {
            str = new String(LIZIZ, 0, LIZIZ(j));
        }
        return str;
    }

    public static int LIZIZ(long j) {
        char c;
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        long j2 = j;
        char[] cArr = LIZIZ;
        char[] cArr2 = LIZIZ;
        if (j2 == 0) {
            cArr2[0] = '0';
            return 1;
        }
        if (j2 > 0) {
            c = '+';
        } else {
            j2 = -j2;
            c = '-';
        }
        int i4 = (int) (j2 % 1000);
        int iFloor = (int) Math.floor(j2 / 1000);
        if (iFloor >= 86400) {
            i = iFloor / 86400;
            iFloor -= 86400 * i;
        } else {
            i = 0;
        }
        if (iFloor >= 3600) {
            i2 = iFloor / 3600;
            iFloor -= i2 * 3600;
        } else {
            i2 = 0;
        }
        if (iFloor >= 60) {
            i3 = iFloor / 60;
            iFloor -= i3 * 60;
        } else {
            i3 = 0;
        }
        cArr2[0] = c;
        boolean z3 = false;
        int iLIZJ = LIZJ(cArr2, i, 'd', 1, false, 0);
        if (iLIZJ != 1) {
            z3 = true;
        }
        int iLIZJ2 = LIZJ(cArr2, i2, 'h', iLIZJ, z3, 0);
        if (iLIZJ2 != 1) {
            z = true;
        } else {
            z = false;
        }
        int iLIZJ3 = LIZJ(cArr2, i3, 'm', iLIZJ2, z, 0);
        if (iLIZJ3 != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int iLIZJ4 = LIZJ(cArr2, i4, 'm', LIZJ(cArr2, iFloor, 's', iLIZJ3, z2, 0), true, 0);
        cArr2[iLIZJ4] = 's';
        return iLIZJ4 + 1;
    }

    public static int LIZJ(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (z || i > 0) {
            if (i > 999) {
                int i5 = 0;
                do {
                    char[] cArr2 = LIZJ;
                    if (i5 >= cArr2.length) {
                        break;
                    }
                    cArr2[i5] = (char) ((i % 10) + 48);
                    i5++;
                    i /= 10;
                } while (i != 0);
                while (true) {
                    i5--;
                    if (i5 < 0) {
                        break;
                    }
                    cArr[i2] = LIZJ[i5];
                    i2++;
                }
            } else {
                if ((!z || i3 < 3) && i <= 99) {
                    i4 = i2;
                } else {
                    int i6 = i / 100;
                    cArr[i2] = (char) (i6 + 48);
                    i4 = i2 + 1;
                    i -= i6 * 100;
                }
                if ((z && i3 >= 2) || i > 9 || i2 != i4) {
                    int i7 = i / 10;
                    cArr[i4] = (char) (i7 + 48);
                    i4++;
                    i -= i7 * 10;
                }
                cArr[i4] = (char) (i + 48);
                i2 = i4 + 1;
            }
            cArr[i2] = c;
            return i2 + 1;
        }
        return i2;
    }
}
