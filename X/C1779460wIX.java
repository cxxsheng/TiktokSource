package X;

/* renamed from: X.0wIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779460wIX {
    public final C1779510wIc LIZ;
    public final int[] LIZIZ;

    public final boolean LIZLLL() {
        if (this.LIZIZ[0] != 0) {
            return false;
        }
        return true;
    }

    public final C1779460wIX LJI() {
        int length = this.LIZIZ.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            C1779510wIc c1779510wIc = this.LIZ;
            int i2 = this.LIZIZ[i];
            c1779510wIc.getClass();
            iArr[i] = (929 - i2) % 929;
        }
        return new C1779460wIX(this.LIZ, iArr);
    }

    public final String toString() {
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
                    sb.append(" - ");
                    iLIZJ = -iLIZJ;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (length == 0 || iLIZJ != 1) {
                    sb.append(iLIZJ);
                    if (length == 0) {
                        break;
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
                this.LIZ.getClass();
                i2 = (i2 + i3) % 929;
            }
            return i2;
        }
        int[] iArr = this.LIZIZ;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            C1779510wIc c1779510wIc = this.LIZ;
            int iLIZIZ = c1779510wIc.LIZIZ(i, i4) + this.LIZIZ[i5];
            c1779510wIc.getClass();
            i4 = iLIZIZ % 929;
        }
        return i4;
    }

    public final C1779460wIX LJ(int i) {
        if (i == 0) {
            return this.LIZ.LIZJ;
        }
        if (i == 1) {
            return this;
        }
        int length = this.LIZIZ.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.LIZ.LIZIZ(this.LIZIZ[i2], i);
        }
        return new C1779460wIX(this.LIZ, iArr);
    }

    public final C1779460wIX LJII(C1779460wIX c1779460wIX) {
        if (this.LIZ.equals(c1779460wIX.LIZ)) {
            if (c1779460wIX.LIZLLL()) {
                return this;
            }
            return LIZ(c1779460wIX.LJI());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public final C1779460wIX LIZ(C1779460wIX c1779460wIX) {
        if (this.LIZ.equals(c1779460wIX.LIZ)) {
            if (LIZLLL()) {
                return c1779460wIX;
            }
            if (c1779460wIX.LIZLLL()) {
                return this;
            }
            int[] iArr = this.LIZIZ;
            int[] iArr2 = c1779460wIX.LIZIZ;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                C1779510wIc c1779510wIc = this.LIZ;
                int i2 = iArr2[i - length] + iArr[i];
                c1779510wIc.getClass();
                iArr3[i] = i2 % 929;
            }
            return new C1779460wIX(this.LIZ, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public final C1779460wIX LJFF(C1779460wIX c1779460wIX) {
        if (this.LIZ.equals(c1779460wIX.LIZ)) {
            if (!LIZLLL() && !c1779460wIX.LIZLLL()) {
                int[] iArr = this.LIZIZ;
                int length = iArr.length;
                int[] iArr2 = c1779460wIX.LIZIZ;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = (iArr3[i4] + this.LIZ.LIZIZ(i2, iArr2[i3])) % 929;
                    }
                }
                return new C1779460wIX(this.LIZ, iArr3);
            }
            return this.LIZ.LIZJ;
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public C1779460wIX(C1779510wIc c1779510wIc, int[] iArr) {
        if (iArr.length != 0) {
            this.LIZ = c1779510wIc;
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
}
