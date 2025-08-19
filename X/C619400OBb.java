package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.vlayout.LayoutManagerHelper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.0OBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619400OBb extends C0OBZ {
    public int LJIILIIL;
    public C619410OBc[] LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public BitSet LJIJJ;
    public final C589990MyI LJIJJLI;
    public final List<View> LJIL;
    public boolean LJJ;
    public int LJJI;
    public WeakReference<VirtualLayoutManager> LJJIFFI;
    public final C0NDX LJJII;

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIIJ() {
    }

    public C619400OBb() {
        this(1, 0);
    }

    public final void LJJIII() {
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr == null || c619410OBcArr.length != this.LJIILIIL || this.LJIJJ == null) {
            this.LJIJJ = new BitSet(this.LJIILIIL);
            this.LJIILJJIL = new C619410OBc[this.LJIILIIL];
            for (int i = 0; i < this.LJIILIIL; i++) {
                this.LJIILJJIL[i] = new C619410OBc(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII() {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619400OBb.LJJII():void");
    }

    @Override // X.C0OBZ
    public final void LJIL(LayoutManagerHelper layoutManagerHelper) {
        int[] iArr = this.LJIJJLI.LIZ;
        if (iArr != null) {
            Arrays.fill(iArr, Integer.MIN_VALUE);
        }
        this.LJIILJJIL = null;
        this.LJJIFFI = null;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIILJJIL(C619450OBg c619450OBg) {
        C619410OBc[] c619410OBcArr;
        LJJIII();
        if (LJIIIIZZ(c619450OBg.LIZ) && (c619410OBcArr = this.LJIILJJIL) != null) {
            int length = c619410OBcArr.length;
            for (int i = 0; i < length; i++) {
                C619410OBc c619410OBc = this.LJIILJJIL[i];
                c619410OBc.LIZ.clear();
                c619410OBc.LIZIZ = Integer.MIN_VALUE;
                c619410OBc.LIZJ = Integer.MIN_VALUE;
                c619410OBc.LJI = Integer.MIN_VALUE;
                c619410OBc.LJFF = Integer.MIN_VALUE;
                c619410OBc.LIZLLL = 0;
            }
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIIJJI(int i, LayoutManagerHelper layoutManagerHelper) {
        C619410OBc[] c619410OBcArr;
        if (layoutManagerHelper.getOrientation() == 0 && (c619410OBcArr = this.LJIILJJIL) != null) {
            int length = c619410OBcArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.LJIILJJIL[i2].LIZJ(i);
            }
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIIL(int i, LayoutManagerHelper layoutManagerHelper) {
        C619410OBc[] c619410OBcArr;
        if (layoutManagerHelper.getOrientation() == 1 && (c619410OBcArr = this.LJIILJJIL) != null) {
            int length = c619410OBcArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.LJIILJJIL[i2].LIZJ(i);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NDX] */
    public C619400OBb(int i, int i2) {
        this.LJIJJLI = new C589990MyI();
        this.LJIL = new ArrayList();
        this.LJJIFFI = null;
        this.LJJII = new Runnable() { // from class: X.0NDX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJII();
            }
        };
        this.LJIILIIL = i;
        LJJIII();
        this.LJIILL = 0;
        this.LJIILLIIL = 0;
    }

    public final int LJJIIJZLJL(int i, AbstractC619430OBe abstractC619430OBe) {
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr != null && c619410OBcArr.length != 0) {
            int iLIZ = c619410OBcArr[0].LIZ(i, abstractC619430OBe);
            for (int i2 = 1; i2 < this.LJIILIIL; i2++) {
                int iLIZ2 = this.LJIILJJIL[i2].LIZ(i, abstractC619430OBe);
                if (iLIZ2 > iLIZ) {
                    iLIZ = iLIZ2;
                }
            }
            return iLIZ;
        }
        return i;
    }

    public final int LJJIIZ(int i, AbstractC619430OBe abstractC619430OBe) {
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr != null && c619410OBcArr.length != 0) {
            int iLIZIZ = c619410OBcArr[0].LIZIZ(i, abstractC619430OBe);
            for (int i2 = 1; i2 < this.LJIILIIL; i2++) {
                int iLIZIZ2 = this.LJIILJJIL[i2].LIZIZ(i, abstractC619430OBe);
                if (iLIZIZ2 > iLIZIZ) {
                    iLIZIZ = iLIZIZ2;
                }
            }
            return iLIZIZ;
        }
        return i;
    }

    public final int LJJIIZI(int i, AbstractC619430OBe abstractC619430OBe) {
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr != null && c619410OBcArr.length != 0) {
            int iLIZ = c619410OBcArr[0].LIZ(i, abstractC619430OBe);
            for (int i2 = 1; i2 < this.LJIILIIL; i2++) {
                int iLIZ2 = this.LJIILJJIL[i2].LIZ(i, abstractC619430OBe);
                if (iLIZ2 < iLIZ) {
                    iLIZ = iLIZ2;
                }
            }
            return iLIZ;
        }
        return i;
    }

    public final int LJJIJ(int i, AbstractC619430OBe abstractC619430OBe) {
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr != null && c619410OBcArr.length != 0) {
            int iLIZIZ = c619410OBcArr[0].LIZIZ(i, abstractC619430OBe);
            for (int i2 = 1; i2 < this.LJIILIIL; i2++) {
                int iLIZIZ2 = this.LJIILJJIL[i2].LIZIZ(i, abstractC619430OBe);
                if (iLIZIZ2 < iLIZIZ) {
                    iLIZIZ = iLIZIZ2;
                }
            }
            return iLIZIZ;
        }
        return i;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIILL(int i, int i2, int i3) {
        if (i2 <= ((Integer) getRange().LIZIZ).intValue() && i3 >= ((Integer) getRange().LIZ).intValue() && i == 0) {
            LJJII();
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIIIZ(int i, LayoutManagerHelper layoutManagerHelper, boolean z) {
        View viewFindViewByPosition = layoutManagerHelper.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            AbstractC619430OBe mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
            int viewPosition = ((RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).getViewPosition();
            if (layoutManagerHelper.getReverseLayout()) {
                if (z) {
                    C619410OBc c619410OBcLJJIIJ = LJJIIJ(viewPosition, viewFindViewByPosition, true);
                    if (c619410OBcLJJIIJ != null) {
                        c619410OBcLJJIIJ.LIZLLL(mainOrientationHelper);
                        return;
                    }
                    return;
                }
                C619410OBc c619410OBcLJJIIJ2 = LJJIIJ(viewPosition, viewFindViewByPosition, false);
                if (c619410OBcLJJIIJ2 == null) {
                    return;
                }
                c619410OBcLJJIIJ2.LJ(mainOrientationHelper);
                return;
            }
            if (z) {
                C619410OBc c619410OBcLJJIIJ3 = LJJIIJ(viewPosition, viewFindViewByPosition, true);
                if (c619410OBcLJJIIJ3 == null) {
                    return;
                }
                c619410OBcLJJIIJ3.LJ(mainOrientationHelper);
                return;
            }
            C619410OBc c619410OBcLJJIIJ4 = LJJIIJ(viewPosition, viewFindViewByPosition, false);
            if (c619410OBcLJJIIJ4 == null) {
                return;
            }
            c619410OBcLJJIIJ4.LIZLLL(mainOrientationHelper);
        }
    }

    public final C619410OBc LJJIIJ(int i, View view, boolean z) {
        int i2;
        int[] iArr = this.LJIJJLI.LIZ;
        if (iArr != null && i < iArr.length && i >= 0) {
            i2 = iArr[i];
        } else {
            i2 = Integer.MIN_VALUE;
        }
        C619410OBc[] c619410OBcArr = this.LJIILJJIL;
        if (c619410OBcArr == null) {
            return null;
        }
        if (i2 >= 0 && i2 < c619410OBcArr.length) {
            C619410OBc c619410OBc = c619410OBcArr[i2];
            if (z) {
                if (c619410OBc.LIZ.size() > 0 && c619410OBc.LIZ.get(0) == view) {
                    return c619410OBc;
                }
            } else {
                int size = c619410OBc.LIZ.size();
                if (size > 0 && c619410OBc.LIZ.get(size - 1) == view) {
                    return c619410OBc;
                }
            }
        }
        int i3 = 0;
        while (true) {
            C619410OBc[] c619410OBcArr2 = this.LJIILJJIL;
            if (i3 >= c619410OBcArr2.length) {
                return null;
            }
            if (i3 != i2) {
                C619410OBc c619410OBc2 = c619410OBcArr2[i3];
                if (z) {
                    if (c619410OBc2.LIZ.size() > 0 && c619410OBc2.LIZ.get(0) == view) {
                        return c619410OBc2;
                    }
                } else {
                    int size2 = c619410OBc2.LIZ.size();
                    if (size2 > 0 && c619410OBc2.LIZ.get(size2 - 1) == view) {
                        return c619410OBc2;
                    }
                }
            }
            i3++;
        }
    }

    @Override // X.C0OBZ, com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LIZIZ(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        int contentHeight;
        int i;
        int i2;
        int i3;
        super.LIZIZ(recycler, state, layoutManagerHelper);
        if (layoutManagerHelper.getOrientation() == 1) {
            contentHeight = (layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight();
            i = this.LIZLLL;
            i2 = this.LJ;
        } else {
            contentHeight = (layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom();
            i = this.LJFF;
            i2 = this.LJI;
        }
        int i4 = contentHeight - (i + i2);
        int i5 = this.LJIILL;
        int i6 = this.LJIILIIL;
        int i7 = (int) (((i4 - (i5 * (i6 - 1))) / i6) + 0.5d);
        this.LJIIZILJ = i7;
        int i8 = i4 - (i7 * i6);
        if (i6 <= 1) {
            this.LJIJI = 0;
            this.LJIJ = 0;
        } else if (i6 == 2) {
            this.LJIJ = i8;
            this.LJIJI = i8;
        } else {
            if (layoutManagerHelper.getOrientation() == 1) {
                i3 = this.LJIILL;
            } else {
                i3 = this.LJIILLIIL;
            }
            this.LJIJI = i3;
            this.LJIJ = i3;
        }
        WeakReference<VirtualLayoutManager> weakReference = this.LJJIFFI;
        if ((weakReference == null || weakReference.get() == null || this.LJJIFFI.get() != layoutManagerHelper) && (layoutManagerHelper instanceof VirtualLayoutManager)) {
            this.LJJIFFI = new WeakReference<>(layoutManagerHelper);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(androidx.recyclerview.widget.RecyclerView.State r13, X.C619450OBg r14, com.bytedance.android.ec.vlayout.LayoutManagerHelper r15) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619400OBb.LIZJ(androidx.recyclerview.widget.RecyclerView$State, X.0OBg, com.bytedance.android.ec.vlayout.LayoutManagerHelper):void");
    }

    public final void LJJIJIIJI(C619410OBc c619410OBc, int i, int i2, AbstractC619430OBe abstractC619430OBe) {
        int i3 = c619410OBc.LIZLLL;
        if (i == -1) {
            if (c619410OBc.LIZIZ(Integer.MIN_VALUE, abstractC619430OBe) + i3 < i2) {
                this.LJIJJ.set(c619410OBc.LJ, false);
            }
        } else {
            if (c619410OBc.LIZ(Integer.MIN_VALUE, abstractC619430OBe) - i3 <= i2) {
                return;
            }
            this.LJIJJ.set(c619410OBc.LJ, false);
        }
    }

    @Override // X.AbstractC594090NBs, com.bytedance.android.ec.vlayout.LayoutHelper
    public final int LJ(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        boolean z3;
        int iLJJIIZ;
        int iLJ;
        if (layoutManagerHelper.getOrientation() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC619430OBe mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View viewFindViewByPosition = layoutManagerHelper.findViewByPosition(((Integer) getRange().LIZ).intValue() + i);
        if (viewFindViewByPosition == null) {
            return 0;
        }
        LJJIII();
        if (z3) {
            if (z) {
                if (i == this.LJIIJJI - 1) {
                    return 0 + this.LJI + (LJJIIJZLJL(mainOrientationHelper.LIZIZ(viewFindViewByPosition), mainOrientationHelper) - mainOrientationHelper.LIZIZ(viewFindViewByPosition));
                }
                if (!z2) {
                    iLJJIIZ = LJJIIZI(mainOrientationHelper.LJ(viewFindViewByPosition), mainOrientationHelper);
                    iLJ = mainOrientationHelper.LIZIZ(viewFindViewByPosition);
                    return iLJJIIZ - iLJ;
                }
            } else {
                if (i == 0) {
                    return (0 - this.LJFF) - (mainOrientationHelper.LJ(viewFindViewByPosition) - LJJIJ(mainOrientationHelper.LJ(viewFindViewByPosition), mainOrientationHelper));
                }
                if (!z2) {
                    iLJJIIZ = LJJIIZ(mainOrientationHelper.LIZIZ(viewFindViewByPosition), mainOrientationHelper);
                    iLJ = mainOrientationHelper.LJ(viewFindViewByPosition);
                    return iLJJIIZ - iLJ;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03e1  */
    @Override // X.C0OBZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(androidx.recyclerview.widget.RecyclerView.Recycler r33, androidx.recyclerview.widget.RecyclerView.State r34, X.C619560OBr r35, X.C619540OBp r36, com.bytedance.android.ec.vlayout.LayoutManagerHelper r37) {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619400OBb.LJIJJLI(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, X.0OBr, X.0OBp, com.bytedance.android.ec.vlayout.LayoutManagerHelper):void");
    }

    @Override // X.C0OBZ, com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LIZ(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        super.LIZ(recycler, state, i, i2, i3, layoutManagerHelper);
        this.LJJ = false;
        if (i <= ((Integer) getRange().LIZIZ).intValue() && i2 >= ((Integer) getRange().LIZ).intValue() && !state.isPreLayout() && layoutManagerHelper.getChildCount() > 0) {
            ViewCompat.postOnAnimation(layoutManagerHelper.getChildAt(0), this.LJJII);
        }
    }
}
