package X;

/* renamed from: X.0wJ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779780wJ3 {
    public static final C1779780wJ3 LJ = new C1779780wJ3(AbstractC1779820wJ7.LIZIZ, 0, 0, 0);
    public final int LIZ;
    public final AbstractC1779820wJ7 LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", C1779770wJ2.LIZIZ[this.LIZ], Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LIZJ));
    }

    public final C1779780wJ3 LIZIZ(int i) {
        final int i2 = this.LIZJ;
        if (i2 == 0) {
            return this;
        }
        final AbstractC1779820wJ7 abstractC1779820wJ7 = this.LIZIZ;
        final int i3 = i - i2;
        abstractC1779820wJ7.getClass();
        return new C1779780wJ3(new AbstractC1779820wJ7(abstractC1779820wJ7, i3, i2) { // from class: X.0wJ5
            public final short LIZJ;
            public final short LIZLLL;

            public final String toString() {
                StringBuilder sb = new StringBuilder("<");
                sb.append((int) this.LIZJ);
                sb.append("::");
                sb.append((this.LIZJ + this.LIZLLL) - 1);
                sb.append('>');
                return sb.toString();
            }

            @Override // X.AbstractC1779820wJ7
            public final void LIZ(C1779130wI0 c1779130wI0, byte[] bArr) {
                int i4 = 0;
                while (true) {
                    short s = this.LIZLLL;
                    if (i4 < s) {
                        if (i4 == 0 || (i4 == 31 && s <= 62)) {
                            c1779130wI0.LIZIZ(31, 5);
                            short s2 = this.LIZLLL;
                            if (s2 > 62) {
                                c1779130wI0.LIZIZ(s2 - 31, 16);
                            } else if (i4 == 0) {
                                c1779130wI0.LIZIZ(Math.min((int) s2, 31), 5);
                            } else {
                                c1779130wI0.LIZIZ(s2 - 31, 5);
                            }
                        }
                        c1779130wI0.LIZIZ(bArr[this.LIZJ + i4], 8);
                        i4++;
                    } else {
                        return;
                    }
                }
            }

            {
                this.LIZJ = (short) i3;
                this.LIZLLL = (short) i2;
            }
        }, this.LIZ, 0, this.LIZLLL);
    }

    public final C1779780wJ3 LIZ(int i) {
        int i2;
        AbstractC1779820wJ7 c1779810wJ6 = this.LIZIZ;
        int i3 = this.LIZ;
        int i4 = this.LIZLLL;
        if (i3 == 4 || i3 == 2) {
            int i5 = C1779770wJ2.LIZJ[i3][0];
            int i6 = i5 >> 16;
            c1779810wJ6.getClass();
            i4 += i6;
            i3 = 0;
            c1779810wJ6 = new C1779810wJ6(c1779810wJ6, 65535 & i5, i6);
        }
        int i7 = this.LIZJ;
        if (i7 != 0 && i7 != 31) {
            if (i7 == 62) {
                i2 = 9;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 18;
        }
        int i8 = i7 + 1;
        C1779780wJ3 c1779780wJ3 = new C1779780wJ3(c1779810wJ6, i3, i8, i4 + i2);
        if (i8 == 2078) {
            return c1779780wJ3.LIZIZ(i + 1);
        }
        return c1779780wJ3;
    }

    public final boolean LIZJ(C1779780wJ3 c1779780wJ3) {
        int i;
        int i2 = this.LIZLLL + (C1779770wJ2.LIZJ[this.LIZ][c1779780wJ3.LIZ] >> 16);
        int i3 = this.LIZJ;
        int i4 = c1779780wJ3.LIZJ;
        if (i3 < i4) {
            int i5 = 20;
            if (i4 > 62) {
                i = 21;
            } else if (i4 > 31) {
                i = 20;
            } else if (i4 > 0) {
                i = 10;
            } else {
                i = 0;
            }
            if (i3 > 62) {
                i5 = 21;
            } else if (i3 <= 31) {
                if (i3 > 0) {
                    i5 = 10;
                } else {
                    i5 = 0;
                }
            }
            i2 += i - i5;
        } else if (i3 > i4 && i4 > 0) {
            i2 += 10;
        }
        if (i2 > c1779780wJ3.LIZLLL) {
            return false;
        }
        return true;
    }

    public final C1779780wJ3 LIZLLL(int i, int i2) {
        int i3;
        int i4 = this.LIZLLL;
        AbstractC1779820wJ7 c1779810wJ6 = this.LIZIZ;
        int i5 = this.LIZ;
        if (i != i5) {
            int i6 = C1779770wJ2.LIZJ[i5][i];
            int i7 = i6 >> 16;
            c1779810wJ6.getClass();
            i4 += i7;
            c1779810wJ6 = new C1779810wJ6(c1779810wJ6, 65535 & i6, i7);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        c1779810wJ6.getClass();
        return new C1779780wJ3(new C1779810wJ6(c1779810wJ6, i2, i3), i, 0, i4 + i3);
    }

    public final C1779780wJ3 LJ(int i, int i2) {
        int i3;
        AbstractC1779820wJ7 abstractC1779820wJ7 = this.LIZIZ;
        int i4 = this.LIZ;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = C1779770wJ2.LJ[i4][i];
        abstractC1779820wJ7.getClass();
        return new C1779780wJ3(new C1779810wJ6(new C1779810wJ6(abstractC1779820wJ7, i5, i3), i2, 5), this.LIZ, 0, this.LIZLLL + i3 + 5);
    }

    public C1779780wJ3(AbstractC1779820wJ7 abstractC1779820wJ7, int i, int i2, int i3) {
        this.LIZIZ = abstractC1779820wJ7;
        this.LIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
