package X;

import android.view.View;
import androidx.recyclerview.widget.FixStaggeredIndexOutOfBoundsSetting;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* renamed from: X.1EcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289181EcD {
    public final ArrayList<View> LIZ = new ArrayList<>();
    public int LIZIZ = Integer.MIN_VALUE;
    public int LIZJ = Integer.MIN_VALUE;
    public int LIZLLL = 0;
    public final int LJ;
    public final /* synthetic */ StaggeredGridLayoutManager LJFF;

    public final void LIZLLL() {
        this.LIZ.clear();
        this.LIZIZ = Integer.MIN_VALUE;
        this.LIZJ = Integer.MIN_VALUE;
        this.LIZLLL = 0;
    }

    public final void LIZIZ() {
        StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem fullSpanItem;
        ArrayList<View> arrayList = this.LIZ;
        View view = arrayList.get(arrayList.size() - 1);
        StaggeredGridLayoutManager.LayoutParams layoutParamsLJIIJ = LJIIJ(view);
        this.LIZJ = this.LJFF.mPrimaryOrientation.getDecoratedEnd(view);
        if (layoutParamsLJIIJ.mFullSpan && (fullSpanItem = this.LJFF.mLazySpanLookup.getFullSpanItem(layoutParamsLJIIJ.getViewLayoutPosition())) != null && fullSpanItem.mGapDir == 1) {
            this.LIZJ += fullSpanItem.getGapForSpan(this.LJ);
        }
    }

    public final void LIZJ() {
        StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem fullSpanItem;
        View view = this.LIZ.get(0);
        StaggeredGridLayoutManager.LayoutParams layoutParamsLJIIJ = LJIIJ(view);
        this.LIZIZ = this.LJFF.mPrimaryOrientation.getDecoratedStart(view);
        if (layoutParamsLJIIJ.mFullSpan && (fullSpanItem = this.LJFF.mLazySpanLookup.getFullSpanItem(layoutParamsLJIIJ.getViewLayoutPosition())) != null && fullSpanItem.mGapDir == -1) {
            this.LIZIZ -= fullSpanItem.getGapForSpan(this.LJ);
        }
    }

    public final int LJ() {
        if (this.LJFF.mReverseLayout) {
            return LJI(this.LIZ.size() - 1, -1, false, false, true);
        }
        return LJI(0, this.LIZ.size(), false, false, true);
    }

    public final int LJFF() {
        if (this.LJFF.mReverseLayout) {
            return LJI(0, this.LIZ.size(), false, false, true);
        }
        return LJI(this.LIZ.size() - 1, -1, false, false, true);
    }

    public final void LJIIL() {
        int size = this.LIZ.size();
        View viewRemove = this.LIZ.remove(size - 1);
        StaggeredGridLayoutManager.LayoutParams layoutParamsLJIIJ = LJIIJ(viewRemove);
        layoutParamsLJIIJ.mSpan = null;
        if (layoutParamsLJIIJ.isItemRemoved() || layoutParamsLJIIJ.isItemChanged()) {
            this.LIZLLL -= this.LJFF.mPrimaryOrientation.getDecoratedMeasurement(viewRemove);
        }
        if (size == 1) {
            this.LIZIZ = Integer.MIN_VALUE;
        }
        this.LIZJ = Integer.MIN_VALUE;
    }

    public final void LJIILIIL() {
        View viewRemove = this.LIZ.remove(0);
        StaggeredGridLayoutManager.LayoutParams layoutParamsLJIIJ = LJIIJ(viewRemove);
        layoutParamsLJIIJ.mSpan = null;
        if (this.LIZ.size() == 0) {
            this.LIZJ = Integer.MIN_VALUE;
        }
        if (layoutParamsLJIIJ.isItemRemoved() || layoutParamsLJIIJ.isItemChanged()) {
            this.LIZLLL -= this.LJFF.mPrimaryOrientation.getDecoratedMeasurement(viewRemove);
        }
        this.LIZIZ = Integer.MIN_VALUE;
    }

    public static StaggeredGridLayoutManager.LayoutParams LJIIJ(View view) {
        return (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
    }

    public final int LJIIIIZZ(int i) {
        int i2 = this.LIZJ;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.LIZ.size() == 0) {
            return i;
        }
        LIZIZ();
        return this.LIZJ;
    }

    public final void LIZ(View view) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        layoutParams.mSpan = this;
        this.LIZ.add(view);
        this.LIZJ = Integer.MIN_VALUE;
        if (this.LIZ.size() == 1) {
            this.LIZIZ = Integer.MIN_VALUE;
        }
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.LIZLLL += this.LJFF.mPrimaryOrientation.getDecoratedMeasurement(view);
        }
    }

    public final int LJIIJJI(int i) {
        int i2;
        if (!((Boolean) FixStaggeredIndexOutOfBoundsSetting.LIZ.getValue()).booleanValue()) {
            i2 = this.LIZIZ;
            if (i2 == Integer.MIN_VALUE) {
                if (this.LIZ.size() != 0) {
                    LIZJ();
                    return this.LIZIZ;
                }
                return i;
            }
        } else {
            try {
                i2 = this.LIZIZ;
                if (i2 == Integer.MIN_VALUE) {
                    if (this.LIZ.size() == 0) {
                        return i;
                    }
                    LIZJ();
                    i = this.LIZIZ;
                    return i;
                }
            } catch (IndexOutOfBoundsException unused) {
                return i;
            }
        }
        return i2;
    }

    public final void LJIILJJIL(View view) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        layoutParams.mSpan = this;
        this.LIZ.add(0, view);
        this.LIZIZ = Integer.MIN_VALUE;
        if (this.LIZ.size() == 1) {
            this.LIZJ = Integer.MIN_VALUE;
        }
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.LIZLLL += this.LJFF.mPrimaryOrientation.getDecoratedMeasurement(view);
        }
    }

    public C2289181EcD(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.LJFF = staggeredGridLayoutManager;
        this.LJ = i;
    }

    public final View LJIIIZ(int i, int i2) {
        View view = null;
        if (i2 == -1) {
            int size = this.LIZ.size();
            int i3 = 0;
            while (i3 < size) {
                View view2 = this.LIZ.get(i3);
                StaggeredGridLayoutManager staggeredGridLayoutManager = this.LJFF;
                if (staggeredGridLayoutManager.mReverseLayout && staggeredGridLayoutManager.getPosition(view2) <= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager2 = this.LJFF;
                if ((!staggeredGridLayoutManager2.mReverseLayout && staggeredGridLayoutManager2.getPosition(view2) >= i) || !view2.hasFocusable()) {
                    break;
                }
                i3++;
                view = view2;
            }
        } else {
            int size2 = this.LIZ.size() - 1;
            while (size2 >= 0) {
                View view3 = this.LIZ.get(size2);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = this.LJFF;
                if (staggeredGridLayoutManager3.mReverseLayout && staggeredGridLayoutManager3.getPosition(view3) >= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = this.LJFF;
                if (!staggeredGridLayoutManager4.mReverseLayout && staggeredGridLayoutManager4.getPosition(view3) <= i) {
                    return view;
                }
                if (!view3.hasFocusable()) {
                    break;
                }
                size2--;
                view = view3;
            }
        }
        return view;
    }

    public final int LJII(int i, int i2, boolean z) {
        return LJI(i, i2, z, true, false);
    }

    public final int LJI(int i, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        boolean z4;
        int startAfterPadding = this.LJFF.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.LJFF.mPrimaryOrientation.getEndAfterPadding();
        if (i2 > i) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        while (i != i2) {
            View view = this.LIZ.get(i);
            int decoratedStart = this.LJFF.mPrimaryOrientation.getDecoratedStart(view);
            int decoratedEnd = this.LJFF.mPrimaryOrientation.getDecoratedEnd(view);
            boolean z5 = false;
            if (!z3 ? decoratedStart < endAfterPadding : decoratedStart <= endAfterPadding) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z3 ? decoratedEnd > startAfterPadding : decoratedEnd >= startAfterPadding) {
                z5 = true;
            }
            if (z4 && z5) {
                if (z) {
                    if (z2) {
                        if (decoratedStart >= startAfterPadding && decoratedEnd <= endAfterPadding) {
                            return this.LJFF.getPosition(view);
                        }
                    }
                } else if (z2) {
                    return this.LJFF.getPosition(view);
                }
                if (decoratedStart < startAfterPadding || decoratedEnd > endAfterPadding) {
                    return this.LJFF.getPosition(view);
                }
            }
            i += i3;
        }
        return -1;
    }
}
