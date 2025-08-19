package X;

/* renamed from: X.0wIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779630wIo {
    public static int LIZ(int i, int i2) {
        int i3 = i - i2;
        if (i3 <= i2) {
            i3 = i2;
            i2 = i3;
        }
        int i4 = 1;
        int i5 = 1;
        while (i > i3) {
            i4 *= i;
            if (i5 <= i2) {
                i4 /= i5;
                i5++;
            }
            i--;
        }
        while (i5 <= i2) {
            i4 /= i5;
            i5++;
        }
        return i4;
    }

    public static int LIZIZ(boolean z, int i, int[] iArr) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = length - 1;
            if (i4 < i7) {
                int i8 = 1 << i4;
                i6 |= i8;
                int i9 = 1;
                while (i9 < iArr[i4]) {
                    int i10 = i2 - i9;
                    int i11 = length - i4;
                    int i12 = i11 - 2;
                    int iLIZ = LIZ(i10 - 1, i12);
                    if (z && i6 == 0) {
                        int i13 = i11 - 1;
                        if (i10 - i13 >= i13) {
                            iLIZ -= LIZ(i10 - i11, i12);
                        }
                    }
                    if (i11 - 1 > 1) {
                        int iLIZ2 = 0;
                        for (int i14 = i10 - i12; i14 > i; i14--) {
                            iLIZ2 += LIZ((i10 - i14) - 1, i11 - 3);
                        }
                        iLIZ -= iLIZ2 * (i7 - i4);
                    } else if (i10 > i) {
                        iLIZ--;
                    }
                    i5 += iLIZ;
                    i9++;
                    i6 &= ~i8;
                }
                i2 -= i9;
                i4++;
            } else {
                return i5;
            }
        }
    }
}
