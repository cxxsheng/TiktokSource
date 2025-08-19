package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0wJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780070wJW {
    public final C1780050wJU LIZ;
    public final int[] LIZIZ;

    public final boolean LIZLLL() {
        if (this.LIZIZ[0] != 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        if (LIZLLL()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder((this.LIZIZ.length - 1) * 8);
        int length = this.LIZIZ.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            int iLIZJ = LIZJ(length);
            if (iLIZJ != 0) {
                if (iLIZJ < 0) {
                    if (length == this.LIZIZ.length - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    } else {
                        sb.append(" - ");
                    }
                    iLIZJ = -iLIZJ;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (length == 0 || iLIZJ != 1) {
                    C1780050wJU c1780050wJU = this.LIZ;
                    if (iLIZJ != 0) {
                        int i = c1780050wJU.LIZIZ[iLIZJ];
                        if (i == 0) {
                            sb.append('1');
                        } else if (i == 1) {
                            sb.append('a');
                        } else {
                            sb.append("a^");
                            sb.append(i);
                        }
                        if (length == 0) {
                            break;
                        }
                    } else {
                        c1780050wJU.getClass();
                        throw new IllegalArgumentException();
                    }
                }
                if (length == 1) {
                    sb.append('x');
                } else {
                    sb.append("x^");
                    sb.append(length);
                }
            }
        }
        return sb.toString();
    }

    public final int LIZJ(int i) {
        return this.LIZIZ[(r1.length - 1) - i];
    }

    public final int LIZIZ(int i) {
        if (i == 0) {
            return LIZJ(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.LIZIZ) {
                i2 ^= i3;
            }
            return i2;
        }
        int[] iArr = this.LIZIZ;
        int iLIZJ = iArr[0];
        int length = iArr.length;
        for (int i4 = 1; i4 < length; i4++) {
            iLIZJ = this.LIZ.LIZJ(i, iLIZJ) ^ this.LIZIZ[i4];
        }
        return iLIZJ;
    }

    public final C1780070wJW LJ(int i) {
        if (i == 0) {
            return this.LIZ.LIZJ;
        }
        if (i == 1) {
            return this;
        }
        int length = this.LIZIZ.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.LIZ.LIZJ(this.LIZIZ[i2], i);
        }
        return new C1780070wJW(this.LIZ, iArr);
    }

    public final C1780070wJW LIZ(C1780070wJW c1780070wJW) {
        if (this.LIZ.equals(c1780070wJW.LIZ)) {
            if (LIZLLL()) {
                return c1780070wJW;
            }
            if (c1780070wJW.LIZLLL()) {
                return this;
            }
            int[] iArr = this.LIZIZ;
            int[] iArr2 = c1780070wJW.LIZIZ;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = iArr2[i - length] ^ iArr[i];
            }
            return new C1780070wJW(this.LIZ, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public final C1780070wJW LJFF(C1780070wJW c1780070wJW) {
        if (this.LIZ.equals(c1780070wJW.LIZ)) {
            if (!LIZLLL() && !c1780070wJW.LIZLLL()) {
                int[] iArr = this.LIZIZ;
                int length = iArr.length;
                int[] iArr2 = c1780070wJW.LIZIZ;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = iArr3[i4] ^ this.LIZ.LIZJ(i2, iArr2[i3]);
                    }
                }
                return new C1780070wJW(this.LIZ, iArr3);
            }
            return this.LIZ.LIZJ;
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public C1780070wJW(C1780050wJU c1780050wJU, int[] iArr) {
        if (iArr.length != 0) {
            this.LIZ = c1780050wJU;
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i = 1;
                while (iArr[i] == 0 && (i = i + 1) < length) {
                }
                if (i == length) {
                    this.LIZIZ = new int[]{0};
                    return;
                }
                int i2 = length - i;
                int[] iArr2 = new int[i2];
                this.LIZIZ = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, i2);
                return;
            }
            this.LIZIZ = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final C1780070wJW LJI(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.LIZ.LIZJ;
            }
            int length = this.LIZIZ.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.LIZ.LIZJ(this.LIZIZ[i3], i2);
            }
            return new C1780070wJW(this.LIZ, iArr);
        }
        throw new IllegalArgumentException();
    }
}
