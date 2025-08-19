package X;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* renamed from: X.0wJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780080wJX {
    public final C1780050wJU LIZ;

    public C1780080wJX(C1780050wJU c1780050wJU) {
        this.LIZ = c1780050wJU;
    }

    public final void LIZ(int[] iArr, int i) throws ReedSolomonException {
        int[] iArr2;
        int i2;
        C1780070wJW c1780070wJW = new C1780070wJW(this.LIZ, iArr);
        int[] iArr3 = new int[i];
        boolean z = true;
        for (int i3 = 0; i3 < i; i3++) {
            C1780050wJU c1780050wJU = this.LIZ;
            int iLIZIZ = c1780070wJW.LIZIZ(c1780050wJU.LIZ[c1780050wJU.LJI + i3]);
            iArr3[(i - 1) - i3] = iLIZIZ;
            if (iLIZIZ != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        C1780070wJW c1780070wJW2 = new C1780070wJW(this.LIZ, iArr3);
        C1780070wJW c1780070wJWLIZ = this.LIZ.LIZ(i, 1);
        if (c1780070wJWLIZ.LIZIZ.length - 1 < c1780070wJW2.LIZIZ.length - 1) {
            c1780070wJWLIZ = c1780070wJW2;
            c1780070wJW2 = c1780070wJWLIZ;
        }
        C1780050wJU c1780050wJU2 = this.LIZ;
        C1780070wJW c1780070wJW3 = c1780050wJU2.LIZJ;
        C1780070wJW c1780070wJW4 = c1780050wJU2.LIZLLL;
        while (c1780070wJW2.LIZIZ.length - 1 >= i / 2) {
            if (!c1780070wJW2.LIZLLL()) {
                C1780070wJW c1780070wJWLIZ2 = this.LIZ.LIZJ;
                int iLIZIZ2 = this.LIZ.LIZIZ(c1780070wJW2.LIZJ(c1780070wJW2.LIZIZ.length - 1));
                while (c1780070wJWLIZ.LIZIZ.length - 1 >= c1780070wJW2.LIZIZ.length - 1 && !c1780070wJWLIZ.LIZLLL()) {
                    int[] iArr4 = c1780070wJWLIZ.LIZIZ;
                    int length = (iArr4.length - 1) - (c1780070wJW2.LIZIZ.length - 1);
                    int iLIZJ = this.LIZ.LIZJ(c1780070wJWLIZ.LIZJ(iArr4.length - 1), iLIZIZ2);
                    c1780070wJWLIZ2 = c1780070wJWLIZ2.LIZ(this.LIZ.LIZ(length, iLIZJ));
                    c1780070wJWLIZ = c1780070wJWLIZ.LIZ(c1780070wJW2.LJI(length, iLIZJ));
                }
                C1780070wJW c1780070wJWLIZ3 = c1780070wJWLIZ2.LJFF(c1780070wJW4).LIZ(c1780070wJW3);
                if (c1780070wJWLIZ.LIZIZ.length - 1 < c1780070wJW2.LIZIZ.length - 1) {
                    C1780070wJW c1780070wJW5 = c1780070wJWLIZ;
                    c1780070wJWLIZ = c1780070wJW2;
                    c1780070wJW2 = c1780070wJW5;
                    c1780070wJW3 = c1780070wJW4;
                    c1780070wJW4 = c1780070wJWLIZ3;
                } else {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int iLIZJ2 = c1780070wJW4.LIZJ(0);
        if (iLIZJ2 != 0) {
            int iLIZIZ3 = this.LIZ.LIZIZ(iLIZJ2);
            C1780070wJW c1780070wJWLJ = c1780070wJW4.LJ(iLIZIZ3);
            C1780070wJW c1780070wJWLJ2 = c1780070wJW2.LJ(iLIZIZ3);
            int length2 = c1780070wJWLJ.LIZIZ.length - 1;
            if (length2 == 1) {
                iArr2 = new int[]{c1780070wJWLJ.LIZJ(1)};
            } else {
                iArr2 = new int[length2];
                int i4 = 0;
                for (int i5 = 1; i5 < this.LIZ.LJ && i4 < length2; i5++) {
                    if (c1780070wJWLJ.LIZIZ(i5) == 0) {
                        iArr2[i4] = this.LIZ.LIZIZ(i5);
                        i4++;
                    }
                }
                if (i4 != length2) {
                    throw new ReedSolomonException("Error locator degree does not match number of roots");
                }
            }
            int length3 = iArr2.length;
            int[] iArr5 = new int[length3];
            for (int i6 = 0; i6 < length3; i6++) {
                int iLIZIZ4 = this.LIZ.LIZIZ(iArr2[i6]);
                int iLIZJ3 = 1;
                for (int i7 = 0; i7 < length3; i7++) {
                    if (i6 != i7) {
                        int iLIZJ4 = this.LIZ.LIZJ(iArr2[i7], iLIZIZ4);
                        if ((iLIZJ4 & 1) == 0) {
                            i2 = iLIZJ4 | 1;
                        } else {
                            i2 = iLIZJ4 & (-2);
                        }
                        iLIZJ3 = this.LIZ.LIZJ(iLIZJ3, i2);
                    }
                }
                int iLIZJ5 = this.LIZ.LIZJ(c1780070wJWLJ2.LIZIZ(iLIZIZ4), this.LIZ.LIZIZ(iLIZJ3));
                iArr5[i6] = iLIZJ5;
                C1780050wJU c1780050wJU3 = this.LIZ;
                if (c1780050wJU3.LJI != 0) {
                    iArr5[i6] = c1780050wJU3.LIZJ(iLIZJ5, iLIZIZ4);
                }
            }
            for (int i8 = 0; i8 < iArr2.length; i8++) {
                int length4 = iArr.length - 1;
                C1780050wJU c1780050wJU4 = this.LIZ;
                int i9 = iArr2[i8];
                if (i9 != 0) {
                    int i10 = length4 - c1780050wJU4.LIZIZ[i9];
                    if (i10 >= 0) {
                        iArr[i10] = iArr[i10] ^ iArr5[i8];
                    } else {
                        throw new ReedSolomonException("Bad error location");
                    }
                } else {
                    c1780050wJU4.getClass();
                    throw new IllegalArgumentException();
                }
            }
            return;
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }
}
