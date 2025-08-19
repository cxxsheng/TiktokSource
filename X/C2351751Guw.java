package X;

import android.util.Printer;
import android.view.View;
import androidx.gridlayout.widget.GridLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Guw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351751Guw {
    public final boolean LIZ;
    public C1GHV<GridLayout.Spec, C2351761Gux> LIZLLL;
    public boolean LJ;
    public C1GHV<C2351781Guz, C2351841Gv5> LJFF;
    public boolean LJI;
    public C1GHV<C2351781Guz, C2351841Gv5> LJII;
    public boolean LJIIIIZZ;
    public int[] LJIIIZ;
    public boolean LJIIJ;
    public int[] LJIIJJI;
    public boolean LJIIL;
    public C2351791Gv0[] LJIILIIL;
    public boolean LJIILJJIL;
    public int[] LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public int[] LJIJI;
    public final /* synthetic */ GridLayout LJJ;
    public int LIZIZ = Integer.MIN_VALUE;
    public int LIZJ = Integer.MIN_VALUE;
    public boolean LJIJJ = true;
    public final C2351841Gv5 LJIJJLI = new C2351841Gv5(0);
    public final C2351841Gv5 LJIL = new C2351841Gv5(-100000);

    public final int LJFF() {
        return Math.max(this.LIZIZ, LJIIIIZZ());
    }

    public final void LJIIL() {
        this.LJ = false;
        this.LJI = false;
        this.LJIIIIZZ = false;
        this.LJIIJ = false;
        this.LJIIL = false;
        this.LJIILJJIL = false;
        this.LJIILLIIL = false;
    }

    public final void LJIIJJI() {
        this.LIZJ = Integer.MIN_VALUE;
        this.LIZLLL = null;
        this.LJFF = null;
        this.LJII = null;
        this.LJIIIZ = null;
        this.LJIIJJI = null;
        this.LJIILIIL = null;
        this.LJIILL = null;
        this.LJIJI = null;
        this.LJIJ = false;
        LJIIL();
    }

    public final int LJIIIIZZ() {
        GridLayout.Spec spec;
        int i = Integer.MIN_VALUE;
        if (this.LIZJ == Integer.MIN_VALUE) {
            int childCount = this.LJJ.getChildCount();
            int iMax = -1;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.LJJ.getChildAt(i2);
                this.LJJ.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                if (this.LIZ) {
                    spec = layoutParams.columnSpec;
                } else {
                    spec = layoutParams.LIZ;
                }
                C2351781Guz c2351781Guz = spec.span;
                iMax = Math.max(Math.max(Math.max(iMax, c2351781Guz.LIZ), c2351781Guz.LIZIZ), c2351781Guz.LIZIZ - c2351781Guz.LIZ);
            }
            if (iMax != -1) {
                i = iMax;
            }
            this.LIZJ = Math.max(0, i);
        }
        return this.LIZJ;
    }

    public final C2351791Gv0[] LJ() {
        if (this.LJIILIIL == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.LJFF == null) {
                this.LJFF = LIZLLL(true);
            }
            if (!this.LJI) {
                LIZIZ(this.LJFF, true);
                this.LJI = true;
            }
            C1GHV<C2351781Guz, C2351841Gv5> c1ghv = this.LJFF;
            int i = 0;
            while (true) {
                C2351781Guz[] c2351781GuzArr = c1ghv.LIZIZ;
                if (i >= c2351781GuzArr.length) {
                    break;
                }
                LJIIJ(arrayList, c2351781GuzArr[i], c1ghv.LIZJ[i], false);
                i++;
            }
            if (this.LJII == null) {
                this.LJII = LIZLLL(false);
            }
            if (!this.LJIIIIZZ) {
                LIZIZ(this.LJII, false);
                this.LJIIIIZZ = true;
            }
            C1GHV<C2351781Guz, C2351841Gv5> c1ghv2 = this.LJII;
            int i2 = 0;
            while (true) {
                C2351781Guz[] c2351781GuzArr2 = c1ghv2.LIZIZ;
                if (i2 >= c2351781GuzArr2.length) {
                    break;
                }
                LJIIJ(arrayList2, c2351781GuzArr2[i2], c1ghv2.LIZJ[i2], false);
                i2++;
            }
            if (this.LJIJJ) {
                int i3 = 0;
                while (i3 < LJFF()) {
                    int i4 = i3 + 1;
                    LJIIJ(arrayList, new C2351781Guz(i3, i4), new C2351841Gv5(0), true);
                    i3 = i4;
                }
            }
            int iLJFF = LJFF();
            LJIIJ(arrayList, new C2351781Guz(0, iLJFF), this.LJIJJLI, false);
            LJIIJ(arrayList2, new C2351781Guz(iLJFF, 0), this.LJIL, false);
            C2351791Gv0[] c2351791Gv0ArrLJIILLIIL = LJIILLIIL(arrayList);
            C2351791Gv0[] c2351791Gv0ArrLJIILLIIL2 = LJIILLIIL(arrayList2);
            Printer printer = GridLayout.i;
            Object[] objArr = (Object[]) Array.newInstance(c2351791Gv0ArrLJIILLIIL.getClass().getComponentType(), c2351791Gv0ArrLJIILLIIL.length + c2351791Gv0ArrLJIILLIIL2.length);
            System.arraycopy(c2351791Gv0ArrLJIILLIIL, 0, objArr, 0, c2351791Gv0ArrLJIILLIIL.length);
            System.arraycopy(c2351791Gv0ArrLJIILLIIL2, 0, objArr, c2351791Gv0ArrLJIILLIIL.length, c2351791Gv0ArrLJIILLIIL2.length);
            this.LJIILIIL = (C2351791Gv0[]) objArr;
        }
        if (!this.LJIILJJIL) {
            if (this.LJFF == null) {
                this.LJFF = LIZLLL(true);
            }
            if (!this.LJI) {
                LIZIZ(this.LJFF, true);
                this.LJI = true;
            }
            if (this.LJII == null) {
                this.LJII = LIZLLL(false);
            }
            if (!this.LJIIIIZZ) {
                LIZIZ(this.LJII, false);
                this.LJIIIIZZ = true;
            }
            this.LJIILJJIL = true;
        }
        return this.LJIILIIL;
    }

    public final C1GHV<GridLayout.Spec, C2351761Gux> LJI() {
        GridLayout.Spec spec;
        int measuredHeight;
        int iLJ;
        int i;
        GridLayout.Spec spec2;
        if (this.LIZLLL == null) {
            GridLayout.Assoc assocOf = GridLayout.Assoc.of(GridLayout.Spec.class, C2351761Gux.class);
            int childCount = this.LJJ.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.LJJ.getChildAt(i2);
                this.LJJ.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                boolean z = this.LIZ;
                if (z) {
                    spec2 = layoutParams.columnSpec;
                } else {
                    spec2 = layoutParams.LIZ;
                }
                assocOf.put(spec2, spec2.getAbsoluteAlignment(z).LIZIZ());
            }
            this.LIZLLL = assocOf.pack();
        }
        if (!this.LJ) {
            for (C2351761Gux c2351761Gux : this.LIZLLL.LIZJ) {
                c2351761Gux.LIZJ();
            }
            int childCount2 = this.LJJ.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = this.LJJ.getChildAt(i3);
                this.LJJ.getClass();
                GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) childAt2.getLayoutParams();
                boolean z2 = this.LIZ;
                if (z2) {
                    spec = layoutParams2.columnSpec;
                } else {
                    spec = layoutParams2.LIZ;
                }
                GridLayout gridLayout = this.LJJ;
                gridLayout.getClass();
                if (childAt2.getVisibility() == 8) {
                    iLJ = 0;
                } else {
                    if (z2) {
                        measuredHeight = childAt2.getMeasuredWidth();
                    } else {
                        measuredHeight = childAt2.getMeasuredHeight();
                    }
                    iLJ = measuredHeight + gridLayout.LJ(childAt2, z2, true) + gridLayout.LJ(childAt2, z2, false);
                }
                if (spec.weight == 0.0f) {
                    i = 0;
                } else {
                    if (this.LJIJI == null) {
                        this.LJIJI = new int[this.LJJ.getChildCount()];
                    }
                    i = this.LJIJI[i3];
                }
                int i4 = iLJ + i;
                C1GHV<GridLayout.Spec, C2351761Gux> c1ghv = this.LIZLLL;
                C2351761Gux c2351761Gux2 = c1ghv.LIZJ[c1ghv.LIZ[i3]];
                GridLayout gridLayout2 = this.LJJ;
                c2351761Gux2.LIZJ &= spec.getFlexibility();
                int iLIZ = spec.getAbsoluteAlignment(this.LIZ).LIZ(i4, C1EVD.LIZ(gridLayout2), childAt2);
                c2351761Gux2.LIZIZ(iLIZ, i4 - iLIZ);
            }
            this.LJ = true;
        }
        return this.LIZLLL;
    }

    public final int[] LJII() {
        boolean zLJIILL;
        GridLayout.Spec spec;
        boolean z;
        GridLayout.Spec spec2;
        if (this.LJIILL == null) {
            this.LJIILL = new int[LJFF() + 1];
        }
        if (!this.LJIILLIIL) {
            int[] iArr = this.LJIILL;
            float f = 0.0f;
            if (!this.LJIJ) {
                int childCount = this.LJJ.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        View childAt = this.LJJ.getChildAt(i);
                        if (childAt.getVisibility() != 8) {
                            this.LJJ.getClass();
                            GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                            if (this.LIZ) {
                                spec2 = layoutParams.columnSpec;
                            } else {
                                spec2 = layoutParams.LIZ;
                            }
                            if (spec2.weight != 0.0f) {
                                z = true;
                                break;
                            }
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                this.LJIIZILJ = z;
                this.LJIJ = true;
            }
            if (!this.LJIIZILJ) {
                LJIILL(LJ(), iArr, true);
            } else {
                if (this.LJIJI == null) {
                    this.LJIJI = new int[this.LJJ.getChildCount()];
                }
                Arrays.fill(this.LJIJI, 0);
                LJIILL(LJ(), iArr, true);
                int childCount2 = (this.LJIJJLI.LIZ * this.LJJ.getChildCount()) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = this.LJJ.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        View childAt2 = this.LJJ.getChildAt(i2);
                        if (childAt2.getVisibility() != 8) {
                            this.LJJ.getClass();
                            GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) childAt2.getLayoutParams();
                            if (this.LIZ) {
                                spec = layoutParams2.columnSpec;
                            } else {
                                spec = layoutParams2.LIZ;
                            }
                            f += spec.weight;
                        }
                    }
                    int i3 = -1;
                    int i4 = 0;
                    do {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        LJIIL();
                        LJIILJJIL(f, i5);
                        zLJIILL = LJIILL(LJ(), iArr, false);
                        if (zLJIILL) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                    } while (i4 < childCount2);
                    if (i3 > 0 && !zLJIILL) {
                        LJIIL();
                        LJIILJJIL(f, i3);
                        LJIILL(LJ(), iArr, true);
                    }
                }
            }
            if (!this.LJIJJ) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.LJIILLIIL = true;
        }
        return this.LJIILL;
    }

    public final C1GHV<C2351781Guz, C2351841Gv5> LIZLLL(boolean z) {
        C2351781Guz c2351781Guz;
        GridLayout.Assoc assocOf = GridLayout.Assoc.of(C2351781Guz.class, C2351841Gv5.class);
        GridLayout.Spec[] specArr = LJI().LIZIZ;
        int length = specArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                c2351781Guz = specArr[i].span;
            } else {
                C2351781Guz c2351781Guz2 = specArr[i].span;
                c2351781Guz2.getClass();
                c2351781Guz = new C2351781Guz(c2351781Guz2.LIZIZ, c2351781Guz2.LIZ);
            }
            assocOf.put(c2351781Guz, new C2351841Gv5());
        }
        return assocOf.pack();
    }

    public final void LJIILIIL(int i) {
        String str;
        if (i != Integer.MIN_VALUE && i < LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            if (this.LIZ) {
                str = "column";
            } else {
                str = "row";
            }
            sb.append(str);
            sb.append("Count must be greater than or equal to the maximum of all grid indices ");
            sb.append("(and spans) defined in the LayoutParams of each child");
            GridLayout.LJI(StringBuilderCache.release(sb));
            throw null;
        }
        this.LIZIZ = i;
    }

    public final C2351791Gv0[] LJIILLIIL(List<C2351791Gv0> list) {
        ArrayList arrayList = (ArrayList) list;
        C2351771Guy c2351771Guy = new C2351771Guy(this, (C2351791Gv0[]) arrayList.toArray(new C2351791Gv0[arrayList.size()]));
        int length = c2351771Guy.LIZJ.length;
        for (int i = 0; i < length; i++) {
            c2351771Guy.LIZ(i);
        }
        return c2351771Guy.LIZ;
    }

    public final String LIZ(List<C2351791Gv0> list) {
        String str;
        if (this.LIZ) {
            str = "x";
        } else {
            str = "y";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        boolean z = true;
        while (it.hasNext()) {
            C2351791Gv0 c2351791Gv0 = (C2351791Gv0) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            C2351781Guz c2351781Guz = c2351791Gv0.LIZ;
            int i = c2351781Guz.LIZ;
            int i2 = c2351781Guz.LIZIZ;
            int i3 = c2351791Gv0.LIZIZ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            if (i < i2) {
                sb2.append(i2);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(str);
                sb2.append(i);
                sb2.append(">=");
            } else {
                sb2.append(i);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(str);
                sb2.append(i2);
                sb2.append("<=");
                i3 = -i3;
            }
            sb2.append(i3);
            sb.append(StringBuilderCache.release(sb2));
        }
        return sb.toString();
    }

    public final void LIZJ(boolean z) {
        int[] iArr;
        GridLayout.Spec spec;
        int i;
        if (z) {
            iArr = this.LJIIIZ;
        } else {
            iArr = this.LJIIJJI;
        }
        int childCount = this.LJJ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.LJJ.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                this.LJJ.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                boolean z2 = this.LIZ;
                if (z2) {
                    spec = layoutParams.columnSpec;
                } else {
                    spec = layoutParams.LIZ;
                }
                C2351781Guz c2351781Guz = spec.span;
                if (z) {
                    i = c2351781Guz.LIZ;
                } else {
                    i = c2351781Guz.LIZIZ;
                }
                iArr[i] = Math.max(iArr[i], this.LJJ.LJFF(childAt, z2, z));
            }
        }
    }

    public final int LJIIIZ(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                this.LJIJJLI.LIZ = size;
                this.LJIL.LIZ = -size;
                this.LJIILLIIL = false;
                return LJII()[LJFF()];
            }
            this.LJIJJLI.LIZ = 0;
            this.LJIL.LIZ = -100000;
            this.LJIILLIIL = false;
            return LJII()[LJFF()];
        }
        this.LJIJJLI.LIZ = 0;
        this.LJIL.LIZ = -size;
        this.LJIILLIIL = false;
        return LJII()[LJFF()];
    }

    public C2351751Guw(GridLayout gridLayout, boolean z) {
        this.LJJ = gridLayout;
        this.LIZ = z;
    }

    public final void LIZIZ(C1GHV<C2351781Guz, C2351841Gv5> c1ghv, boolean z) {
        for (C2351841Gv5 c2351841Gv5 : c1ghv.LIZJ) {
            c2351841Gv5.LIZ = Integer.MIN_VALUE;
        }
        C2351761Gux[] c2351761GuxArr = LJI().LIZJ;
        for (int i = 0; i < c2351761GuxArr.length; i++) {
            int iLIZLLL = c2351761GuxArr[i].LIZLLL(z);
            C2351841Gv5 c2351841Gv52 = c1ghv.LIZJ[c1ghv.LIZ[i]];
            int i2 = c2351841Gv52.LIZ;
            if (!z) {
                iLIZLLL = -iLIZLLL;
            }
            c2351841Gv52.LIZ = Math.max(i2, iLIZLLL);
        }
    }

    public final void LJIILJJIL(float f, int i) {
        GridLayout.Spec spec;
        Arrays.fill(this.LJIJI, 0);
        int childCount = this.LJJ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.LJJ.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                this.LJJ.getClass();
                GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) childAt.getLayoutParams();
                if (this.LIZ) {
                    spec = layoutParams.columnSpec;
                } else {
                    spec = layoutParams.LIZ;
                }
                float f2 = spec.weight;
                if (f2 != 0.0f) {
                    int iRound = Math.round((i * f2) / f);
                    this.LJIJI[i2] = iRound;
                    i -= iRound;
                    f -= f2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(X.C2351791Gv0[] r18, int[] r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2351751Guw.LJIILL(X.1Gv0[], int[], boolean):boolean");
    }

    public static void LJIIJ(List list, C2351781Guz c2351781Guz, C2351841Gv5 c2351841Gv5, boolean z) {
        if (c2351781Guz.LIZIZ - c2351781Guz.LIZ == 0) {
            return;
        }
        if (z) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C2351791Gv0) it.next()).LIZ.equals(c2351781Guz)) {
                    return;
                }
            }
        }
        ((ArrayList) list).add(new C2351791Gv0(c2351781Guz, c2351841Gv5));
    }
}
