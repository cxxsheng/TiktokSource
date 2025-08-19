package X;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F13, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F13 implements InterfaceC387760F2d {
    public final int LIZ;
    public final Object LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final LayoutDirection LJFF;
    public final int LJI;
    public final int LJII;
    public final List<C0FCX> LJIIIIZZ;
    public final long LJIIIZ;
    public final Object LJIIJ;
    public final C0F18 LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public long LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public boolean LJIJJ;

    public C0F13() {
        throw null;
    }

    @Override // X.InterfaceC387760F2d
    public final int LIZ() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC387760F2d
    public final int getIndex() {
        return this.LIZ;
    }

    @Override // X.InterfaceC387760F2d
    public final int getRow() {
        return this.LJIJ;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ.size();
    }

    public final int LIZIZ(long j) {
        if (this.LIZJ) {
            return C387380F0r.LIZJ(j);
        }
        return (int) (j >> 32);
    }

    public final void LIZLLL(int i, int i2, int i3, int i4, int i5, int i6) {
        long jLIZ;
        boolean z = this.LIZJ;
        if (!z) {
            i4 = i3;
        }
        this.LJIILJJIL = i4;
        if (z) {
            if (this.LJFF == LayoutDirection.Rtl) {
                i2 = (i3 - i2) - this.LIZLLL;
            }
            jLIZ = C371070EZy.LIZ(i2, i);
        } else {
            jLIZ = C371070EZy.LIZ(i, i2);
        }
        this.LJIIZILJ = jLIZ;
        this.LJIJ = i5;
        this.LJIJI = i6;
        this.LJIILL = -this.LJI;
        this.LJIILLIIL = this.LJIILJJIL + this.LJII;
    }

    public C0F13(int i, Object obj, boolean z, int i2, int i3, boolean z2, LayoutDirection layoutDirection, int i4, int i5, List list, long j, Object obj2, C0F18 c0f18) {
        int i6;
        this.LIZ = i;
        this.LIZIZ = obj;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = layoutDirection;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = list;
        this.LJIIIZ = j;
        this.LJIIJ = obj2;
        this.LJIIJJI = c0f18;
        this.LJIILJJIL = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            C0FCX c0fcx = (C0FCX) list.get(i7);
            if (this.LIZJ) {
                i6 = c0fcx.b;
            } else {
                i6 = c0fcx.a;
            }
            iMax = Math.max(iMax, i6);
        }
        this.LJIIL = iMax;
        this.LJIILIIL = RangesKt___RangesKt.coerceAtLeast(i3 + iMax, 0);
        if (this.LIZJ) {
            C386400Eyh.LIZ(this.LIZLLL, iMax);
        } else {
            C386400Eyh.LIZ(iMax, this.LIZLLL);
        }
        this.LJIIZILJ = C387380F0r.LIZIZ;
        this.LJIJ = -1;
        this.LJIJI = -1;
    }
}
