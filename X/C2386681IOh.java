package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.1IOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386681IOh {
    public final C1IOS LIZ;
    public final int[] LIZIZ;
    public final int LIZJ;
    public final Object[] LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final int LJFF() {
        int i = this.LJI;
        if (i < this.LJII) {
            return this.LIZIZ[i * 5];
        }
        return 0;
    }

    public final Object LJ() {
        int i = this.LJI;
        if (i < this.LJII) {
            return LIZIZ(i, this.LIZIZ);
        }
        return 0;
    }

    public final Object LJIIIZ() {
        int i;
        if (this.LJIIIZ <= 0 && (i = this.LJIIJ) < this.LJIIJJI) {
            Object[] objArr = this.LIZLLL;
            this.LJIIJ = i + 1;
            return objArr[i];
        }
        C0F5S.LIZ.getClass();
        return C0F5X.LIZIZ;
    }

    public final void LJIILLIIL() {
        if (this.LJIIIZ == 0) {
            this.LJI = this.LJII;
        } else {
            "Cannot skip the enclosing group while in an empty region".toString();
            C2386691IOi.LIZIZ("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
    }

    public final void LIZJ() {
        this.LJFF = true;
        C1IOS c1ios = this.LIZ;
        c1ios.getClass();
        if (this.LIZ == c1ios && c1ios.e > 0) {
            c1ios.e--;
        } else {
            "Unexpected reader close()".toString();
            C2386691IOi.LIZIZ("Unexpected reader close()");
            throw null;
        }
    }

    public final void LIZLLL() {
        int iLIZJ;
        if (this.LJIIIZ == 0) {
            if (this.LJI == this.LJII) {
                int[] iArr = this.LIZIZ;
                int i = iArr[(this.LJIIIIZZ * 5) + 2];
                this.LJIIIIZZ = i;
                if (i < 0) {
                    iLIZJ = this.LIZJ;
                } else {
                    iLIZJ = C2386821IOv.LIZJ(i, iArr) + i;
                }
                this.LJII = iLIZJ;
                return;
            }
            "endGroup() not called at the end of a group".toString();
            C2386691IOi.LIZIZ("endGroup() not called at the end of a group");
            throw null;
        }
    }

    public final int LJIILL() {
        int iLJFF = 1;
        if (this.LJIIIZ == 0) {
            if (!C2386821IOv.LIZLLL(this.LJI, this.LIZIZ)) {
                iLJFF = C2386821IOv.LJFF(this.LJI, this.LIZIZ);
            }
            int i = this.LJI;
            this.LJI = i + C2386821IOv.LIZJ(i, this.LIZIZ);
            return iLJFF;
        }
        "Cannot skip while in an empty region".toString();
        C2386691IOi.LIZIZ("Cannot skip while in an empty region");
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotReader(current=");
        sb.append(this.LJI);
        sb.append(", key=");
        sb.append(LJFF());
        sb.append(", parent=");
        sb.append(this.LJIIIIZZ);
        sb.append(", end=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIZILJ() {
        int i;
        if (this.LJIIIZ <= 0) {
            int i2 = this.LJIIIIZZ;
            int i3 = this.LJI;
            int[] iArr = this.LIZIZ;
            if (iArr[(i3 * 5) + 2] == i2) {
                this.LJIIIIZZ = i3;
                this.LJII = C2386821IOv.LIZJ(i3, iArr) + i3;
                int i4 = i3 + 1;
                this.LJI = i4;
                this.LJIIJ = C2386821IOv.LJII(i3, this.LIZIZ);
                if (i3 >= this.LIZJ - 1) {
                    i = this.LJ;
                } else {
                    i = this.LIZIZ[(i4 * 5) + 4];
                }
                this.LJIIJJI = i;
                return;
            }
            "Invalid slot table detected".toString();
            throw new IllegalArgumentException("Invalid slot table detected");
        }
    }

    public final int LJII(int i) {
        return C2386821IOv.LIZJ(i, this.LIZIZ);
    }

    public final boolean LJIIIIZZ(int i) {
        return C2386821IOv.LIZLLL(i, this.LIZIZ);
    }

    public final int LJIIJJI(int i) {
        return C2386821IOv.LJFF(i, this.LIZIZ);
    }

    public final int LJIILIIL(int i) {
        return this.LIZIZ[(i * 5) + 2];
    }

    public C2386681IOh(C1IOS c1ios) {
        this.LIZ = c1ios;
        this.LIZIZ = c1ios.a;
        int i = c1ios.b;
        this.LIZJ = i;
        this.LIZLLL = c1ios.c;
        this.LJ = c1ios.d;
        this.LJII = i;
        this.LJIIIIZZ = -1;
    }

    public final C1GOJ LIZ(int i) {
        ArrayList<C1GOJ> arrayList = this.LIZ.h;
        int iLJI = C2386821IOv.LJI(arrayList, i, this.LIZJ);
        if (iLJI < 0) {
            C1GOJ c1goj = new C1GOJ(i);
            arrayList.add(-(iLJI + 1), c1goj);
            return c1goj;
        }
        return arrayList.get(iLJI);
    }

    public final Object LJIIJ(int i) {
        if (C2386821IOv.LIZLLL(i, this.LIZIZ)) {
            int[] iArr = this.LIZIZ;
            if (C2386821IOv.LIZLLL(i, iArr)) {
                return this.LIZLLL[iArr[(i * 5) + 4]];
            }
            C0F5S.LIZ.getClass();
            return C0F5X.LIZIZ;
        }
        return null;
    }

    public final void LJIILJJIL(int i) {
        int i2;
        if (this.LJIIIZ == 0) {
            this.LJI = i;
            int i3 = this.LIZJ;
            if (i < i3) {
                i2 = this.LIZIZ[(i * 5) + 2];
            } else {
                i2 = -1;
            }
            this.LJIIIIZZ = i2;
            if (i2 < 0) {
                this.LJII = i3;
            } else {
                this.LJII = i2 + C2386821IOv.LIZJ(i2, this.LIZIZ);
            }
            this.LJIIJ = 0;
            this.LJIIJJI = 0;
            return;
        }
        "Cannot reposition while in an empty region".toString();
        C2386691IOi.LIZIZ("Cannot reposition while in an empty region");
        throw null;
    }

    public final Object LJIIL(int i, int[] iArr) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) != 0) {
            return this.LIZLLL[iArr[i2 + 4] + C2386821IOv.LIZIZ(i3 >> 30)];
        }
        return null;
    }

    public final Object LIZIZ(int i, int[] iArr) {
        int iLIZIZ;
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((268435456 & i3) != 0) {
            Object[] objArr = this.LIZLLL;
            if (i2 >= iArr.length) {
                iLIZIZ = iArr.length;
            } else {
                iLIZIZ = iArr[i2 + 4] + C2386821IOv.LIZIZ(i3 >> 29);
            }
            return objArr[iLIZIZ];
        }
        C0F5S.LIZ.getClass();
        return C0F5X.LIZIZ;
    }

    public final Object LJI(int i, int i2) {
        int i3;
        int iLJII = C2386821IOv.LJII(i, this.LIZIZ);
        int i4 = i + 1;
        if (i4 < this.LIZJ) {
            i3 = this.LIZIZ[(i4 * 5) + 4];
        } else {
            i3 = this.LJ;
        }
        int i5 = iLJII + i2;
        if (i5 < i3) {
            return this.LIZLLL[i5];
        }
        C0F5S.LIZ.getClass();
        return C0F5X.LIZIZ;
    }
}
