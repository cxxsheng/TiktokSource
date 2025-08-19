package com.bytedance.android.ec.vlayout;

import X.AbstractC619430OBe;
import X.C619470OBi;
import X.C619490OBk;
import X.C619500OBl;
import X.C619540OBp;
import X.C619550OBq;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public class ExposeLinearLayoutManagerEx extends LinearLayoutManager {
    public static Field o;
    public static Method p;
    public C619500OBl a;
    public AbstractC619430OBe b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public Bundle g;
    public final C619490OBk h;
    public final C619470OBi i;
    public final Method j;
    public final SparseArray<C619550OBq> k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public final Object[] f5330m;
    public final C619540OBp n;

    public void LJIJ(RecyclerView.State state, C619490OBk c619490OBk) {
    }

    public int computeAlignOffset(View view, boolean z, boolean z2) {
        return 0;
    }

    public boolean isEnableMarginOverLap() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() {
        ensureLayoutStateExpose();
        return super.findFirstVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.g == null && this.c == getStackFromEnd()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastVisibleItemPosition() throws Exception {
        ensureLayoutStateExpose();
        try {
            return super.findLastVisibleItemPosition();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "findLastVisibleItemPosition", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public final View getChildClosestToEndExpose() {
        int childCount;
        if (this.d) {
            childCount = 0;
        } else {
            childCount = getChildCount() - 1;
        }
        return getChildAt(childCount);
    }

    public final View getChildClosestToStartExpose() {
        int childCount;
        if (this.d) {
            childCount = getChildCount() - 1;
        } else {
            childCount = 0;
        }
        return getChildAt(childCount);
    }

    public final void myResolveShouldLayoutReverse() {
        if (getOrientation() != 1 && isLayoutRTL()) {
            this.d = !getReverseLayout();
        } else {
            this.d = getReverseLayout();
        }
    }

    public final void ensureLayoutStateExpose() {
        if (this.a == null) {
            this.a = new C619500OBl();
        }
        if (this.b == null) {
            this.b = AbstractC619430OBe.LIZ(this, getOrientation());
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.j, this, this.f5330m);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "ensureLayoutStateExpose", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "ensureLayoutStateExpose", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final int getScrollDy() {
        if (getItemCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        C619550OBq c619550OBq = this.k.get(getPosition(childAt));
        if (c619550OBq == null) {
            return 0;
        }
        int decoratedTop = getDecoratedTop(childAt);
        if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            decoratedTop -= ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
        }
        return decoratedTop - c619550OBq.LIZ;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.g != null) {
            return new Bundle(this.g);
        }
        Bundle bundle = new Bundle();
        if (getChildCount() > 0) {
            boolean z = this.c ^ this.d;
            bundle.putBoolean("AnchorLayoutFromEnd", z);
            if (z) {
                View childClosestToEndExpose = getChildClosestToEndExpose();
                bundle.putInt("AnchorOffset", this.b.LJI() - this.b.LIZIZ(childClosestToEndExpose));
                bundle.putInt("AnchorPosition", getPosition(childClosestToEndExpose));
                return bundle;
            }
            View childClosestToStartExpose = getChildClosestToStartExpose();
            bundle.putInt("AnchorPosition", getPosition(childClosestToStartExpose));
            bundle.putInt("AnchorOffset", this.b.LJ(childClosestToStartExpose) - this.b.LJIIIIZZ());
            return bundle;
        }
        bundle.putInt("AnchorPosition", -1);
        return bundle;
    }

    public final void updateCardLayoutInfo() {
        int i;
        if (getItemCount() != 0 && getChildCount() != 0) {
            View childAt = getChildAt(0);
            if (childAt == null) {
                return;
            }
            int position = getPosition(childAt);
            int decoratedTop = getDecoratedTop(getChildAt(0));
            if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                decoratedTop -= ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            int i2 = position - 1;
            C619550OBq c619550OBq = this.k.get(i2);
            if (position != 0 && (c619550OBq == null || !c619550OBq.LIZLLL)) {
                for (int i3 = 0; i3 < position; i3++) {
                    C619550OBq c619550OBq2 = this.k.get(i3);
                    if (c619550OBq2 == null || !c619550OBq2.LIZLLL) {
                        c619550OBq2 = new C619550OBq();
                        c619550OBq2.LIZLLL = true;
                        this.k.put(i3, c619550OBq2);
                    }
                    int i4 = sparseIntArray.get(c619550OBq2.LIZIZ);
                    int i5 = c619550OBq2.LIZJ - c619550OBq2.LIZ;
                    c619550OBq2.LIZ = i4;
                    int i6 = i5 + i4;
                    c619550OBq2.LIZJ = i6;
                    if (i6 > i4) {
                        sparseIntArray.put(c619550OBq2.LIZIZ, i6);
                    }
                }
            }
            C619550OBq c619550OBq3 = this.k.get(i2);
            if (c619550OBq3 != null) {
                i = c619550OBq3.LIZJ;
            } else {
                i = 0;
            }
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            int position2 = 0;
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt2 = getChildAt(i7);
                if (childAt2 != null) {
                    position2 = getPosition(childAt2);
                    int decoratedTop2 = getDecoratedTop(childAt2);
                    int decoratedLeft = getDecoratedLeft(childAt2);
                    getDecoratedRight(childAt2);
                    int decoratedBottom = getDecoratedBottom(childAt2);
                    if (childAt2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        decoratedTop2 -= ((ViewGroup.MarginLayoutParams) childAt2.getLayoutParams()).topMargin;
                        decoratedBottom += ((ViewGroup.MarginLayoutParams) childAt2.getLayoutParams()).bottomMargin;
                    }
                    C619550OBq c619550OBq4 = this.k.get(position2);
                    if (c619550OBq4 == null) {
                        c619550OBq4 = new C619550OBq();
                        c619550OBq4.LIZLLL = true;
                        this.k.put(position2, c619550OBq4);
                    }
                    int i8 = decoratedBottom - decoratedTop2;
                    int i9 = (decoratedTop2 - decoratedTop) + i;
                    int i10 = i9 + i8;
                    if (c619550OBq4.LIZJ != i10 && sparseIntArray.get(decoratedLeft) < decoratedBottom) {
                        sparseIntArray2.put(decoratedLeft, i10 - c619550OBq4.LIZJ);
                    }
                    if (sparseIntArray.get(decoratedLeft) < decoratedBottom) {
                        sparseIntArray.put(decoratedLeft, decoratedBottom);
                    }
                    c619550OBq4.LIZ = i9;
                    c619550OBq4.LIZJ = i9 + i8;
                    c619550OBq4.LIZIZ = decoratedLeft;
                    c619550OBq4.LIZLLL = true;
                }
            }
            if (sparseIntArray2.size() == 0) {
                return;
            }
            int i11 = position2 + 1;
            C619550OBq c619550OBq5 = this.k.get(i11);
            while (c619550OBq5 != null) {
                int i12 = sparseIntArray2.get(c619550OBq5.LIZIZ, -1);
                if (i12 != -1) {
                    c619550OBq5.LIZ += i12;
                    c619550OBq5.LIZJ += i12;
                }
                i11++;
                c619550OBq5 = this.k.get(i11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeView(View view) {
        super.removeView(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeViewAt(int i) {
        super.removeViewAt(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.g == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.l = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        updateCardLayoutInfo();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i) {
        super.setOrientation(i);
        this.b = null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            this.g = (Bundle) parcelable;
            requestLayout();
        }
    }

    public final View myFindReferenceChildClosestToEnd(RecyclerView.State state) {
        boolean z = this.d;
        int itemCount = state.getItemCount();
        if (z) {
            return findReferenceChildInternal(0, getChildCount(), itemCount);
        }
        return findReferenceChildInternal(getChildCount() - 1, -1, itemCount);
    }

    public final View myFindReferenceChildClosestToStart(RecyclerView.State state) {
        boolean z = this.d;
        int itemCount = state.getItemCount();
        if (z) {
            return findReferenceChildInternal(getChildCount() - 1, -1, itemCount);
        }
        return findReferenceChildInternal(0, getChildCount(), itemCount);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.e = i;
        this.f = Integer.MIN_VALUE;
        Bundle bundle = this.g;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.d) {
            i2 = -1;
        }
        if (getOrientation() == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    public ExposeLinearLayoutManagerEx(Context context) throws NoSuchMethodException, SecurityException {
        super(context, 1, false);
        this.e = -1;
        this.f = Integer.MIN_VALUE;
        this.k = new SparseArray<>(20);
        this.f5330m = new Object[0];
        this.n = new C619540OBp();
        VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) this;
        this.h = new C619490OBk(virtualLayoutManager);
        setOrientation(1);
        setReverseLayout(false);
        this.i = new C619470OBi(virtualLayoutManager, virtualLayoutManager);
        try {
            Method declaredMethod = LinearLayoutManager.class.getDeclaredMethod("ensureLayoutState", new Class[0]);
            this.j = declaredMethod;
            declaredMethod.setAccessible(true);
            try {
                Method declaredMethod2 = RecyclerView.LayoutManager.class.getDeclaredMethod("setItemPrefetchEnabled", Boolean.TYPE);
                if (declaredMethod2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, this, new Object[]{Boolean.FALSE});
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "<i", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            } catch (InvocationTargetException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "<i", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            }
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            throw new RuntimeException(e4);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        this.l = null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        this.e = i;
        this.f = i2;
        Bundle bundle = this.g;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    public final void updateLayoutStateToFillEndExpose(int i, int i2) {
        int i3;
        this.a.LJ = this.b.LJI() - i2;
        C619500OBl c619500OBl = this.a;
        if (this.d) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        c619500OBl.LJI = i3;
        c619500OBl.LJFF = i;
        c619500OBl.LJII = 1;
        c619500OBl.LIZLLL = i2;
        c619500OBl.LJIIIIZZ = Integer.MIN_VALUE;
    }

    public final void updateLayoutStateToFillStartExpose(int i, int i2) {
        int i3;
        this.a.LJ = i2 - this.b.LJIIIIZZ();
        C619500OBl c619500OBl = this.a;
        c619500OBl.LJFF = i;
        if (this.d) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        c619500OBl.LJI = i3;
        c619500OBl.LJII = -1;
        c619500OBl.LIZLLL = i2;
        c619500OBl.LJIIIIZZ = Integer.MIN_VALUE;
    }

    public final void LJIJI(RecyclerView.Recycler recycler, C619500OBl c619500OBl) {
        if (!c619500OBl.LIZJ) {
            return;
        }
        if (c619500OBl.LJII == -1) {
            int i = c619500OBl.LJIIIIZZ;
            int childCount = getChildCount();
            if (i >= 0) {
                int iLJFF = this.b.LJFF() - i;
                if (this.d) {
                    for (int i2 = 0; i2 < childCount; i2++) {
                        if (this.b.LJ(getChildAt(i2)) < iLJFF) {
                            recycleChildren(recycler, 0, i2);
                            return;
                        }
                    }
                    return;
                }
                int i3 = childCount - 1;
                for (int i4 = i3; i4 >= 0; i4--) {
                    if (this.b.LJ(getChildAt(i4)) < iLJFF) {
                        recycleChildren(recycler, i3, i4);
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i5 = c619500OBl.LJIIIIZZ;
        if (i5 < 0) {
            return;
        }
        int childCount2 = getChildCount();
        if (this.d) {
            int i6 = childCount2 - 1;
            for (int i7 = i6; i7 >= 0; i7--) {
                if (this.b.LIZIZ(getChildAt(i7)) > i5) {
                    recycleChildren(recycler, i6, i7);
                    return;
                }
            }
            return;
        }
        for (int i8 = 0; i8 < childCount2; i8++) {
            if (this.b.LIZIZ(getChildAt(i8)) > i5) {
                recycleChildren(recycler, 0, i8);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0337  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r14, androidx.recyclerview.widget.RecyclerView.State r15) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 > i) {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                removeAndRecycleViewAt(i3, recycler);
            }
            return;
        }
        while (i > i2) {
            removeAndRecycleViewAt(i, recycler);
            i--;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollInternalBy = 0;
        try {
            if (getOrientation() != 1) {
                iScrollInternalBy = scrollInternalBy(i, recycler, state);
                return iScrollInternalBy;
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "com_bytedance_android_ec_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
        return iScrollInternalBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollInternalBy = 0;
        try {
            if (getOrientation() != 0) {
                iScrollInternalBy = scrollInternalBy(i, recycler, state);
                return iScrollInternalBy;
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx", "com_bytedance_android_ec_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
        return iScrollInternalBy;
    }

    public int scrollInternalBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.a.LIZJ = true;
        ensureLayoutStateExpose();
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        updateLayoutStateExpose(i2, iAbs, true, state);
        C619500OBl c619500OBl = this.a;
        int i3 = c619500OBl.LJIIIIZZ;
        c619500OBl.LIZIZ = false;
        int iLJIILLIIL = i3 + LJIILLIIL(recycler, c619500OBl, state, false);
        if (iLJIILLIIL < 0) {
            return 0;
        }
        if (iAbs > iLJIILLIIL) {
            i = i2 * iLJIILLIIL;
        }
        this.b.LJIIJ(-i);
        return i;
    }

    public final View findReferenceChildInternal(int i, int i2, int i3) {
        int i4;
        ensureLayoutStateExpose();
        int iLJIIIIZZ = this.b.LJIIIIZZ();
        int iLJI = this.b.LJI();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.b.LJ(childAt) < iLJI && this.b.LIZIZ(childAt) >= iLJIIIIZZ) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    public final int fixLayoutEndGapExpose(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iLJI;
        int iLJI2 = this.b.LJI() - i;
        if (iLJI2 > 0) {
            int i2 = -scrollInternalBy(-iLJI2, recycler, state);
            int i3 = i + i2;
            if (z && (iLJI = this.b.LJI() - i3) > 0) {
                this.b.LJIIJ(iLJI);
                return iLJI + i2;
            }
            return i2;
        }
        return 0;
    }

    public final int fixLayoutStartGapExpose(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iLJIIIIZZ;
        int iLJIIIIZZ2 = i - this.b.LJIIIIZZ();
        if (iLJIIIIZZ2 > 0) {
            int i2 = -scrollInternalBy(iLJIIIIZZ2, recycler, state);
            int i3 = i + i2;
            if (z && (iLJIIIIZZ = i3 - this.b.LJIIIIZZ()) > 0) {
                this.b.LJIIJ(-iLJIIIIZZ);
                return i2 - iLJIIIIZZ;
            }
            return i2;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        if (r1 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        if (r1 == 0) goto L26;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r9, int r10, androidx.recyclerview.widget.RecyclerView.Recycler r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            r8 = this;
            r8.myResolveShouldLayoutReverse()
            int r0 = r8.getChildCount()
            r7 = 0
            if (r0 != 0) goto Lb
            return r7
        Lb:
            int r1 = r8.getOrientation()
            r6 = 1
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = -1
            if (r10 == r6) goto L3a
            r0 = 2
            if (r10 == r0) goto L2a
            r0 = 17
            if (r10 == r0) goto L38
            r0 = 33
            if (r10 == r0) goto L35
            r0 = 66
            if (r10 == r0) goto L32
            r0 = 130(0x82, float:1.82E-43)
            if (r10 != r0) goto L73
            if (r1 != r6) goto L73
        L2a:
            r3 = 1
            android.view.View r2 = r8.myFindReferenceChildClosestToEnd(r12)
        L2f:
            if (r2 != 0) goto L40
            return r7
        L32:
            if (r1 != 0) goto L73
            goto L2a
        L35:
            if (r1 != r6) goto L73
            goto L3a
        L38:
            if (r1 != 0) goto L73
        L3a:
            r3 = -1
            android.view.View r2 = r8.myFindReferenceChildClosestToStart(r12)
            goto L2f
        L40:
            r8.ensureLayoutStateExpose()
            X.0OBe r0 = r8.b
            int r0 = r0.LJIIIZ()
            float r1 = (float) r0
            r0 = 1051260355(0x3ea8f5c3, float:0.33)
            float r1 = r1 * r0
            int r0 = (int) r1
            r1 = 0
            r8.updateLayoutStateExpose(r3, r0, r1, r12)
            X.0OBl r0 = r8.a
            r0.LJIIIIZZ = r5
            r0.LIZJ = r1
            r0.LIZIZ = r1
            r8.LJIILLIIL(r11, r0, r12, r6)
            if (r3 != r4) goto L6d
            android.view.View r1 = r8.getChildClosestToStartExpose()
        L64:
            if (r1 == r2) goto L72
            boolean r0 = r1.isFocusable()
            if (r0 == 0) goto L72
            return r1
        L6d:
            android.view.View r1 = r8.getChildClosestToEndExpose()
            goto L64
        L72:
            return r7
        L73:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    public final int LJIILLIIL(RecyclerView.Recycler recycler, C619500OBl c619500OBl, RecyclerView.State state, boolean z) {
        int i = c619500OBl.LJ;
        int i2 = c619500OBl.LJIIIIZZ;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                c619500OBl.LJIIIIZZ = i2 + i;
            }
            LJIJI(recycler, c619500OBl);
        }
        int i3 = c619500OBl.LJ + c619500OBl.LJIIIZ;
        boolean z2 = false;
        while (i3 > 0) {
            int i4 = c619500OBl.LJFF;
            if (i4 >= 0 && i4 < state.getItemCount()) {
                C619540OBp c619540OBp = this.n;
                c619540OBp.LIZ = 0;
                c619540OBp.LIZIZ = false;
                c619540OBp.LIZJ = false;
                c619540OBp.LIZLLL = false;
                LJIIZILJ(recycler, state, c619500OBl, c619540OBp);
                C619540OBp c619540OBp2 = this.n;
                if (!c619540OBp2.LIZIZ) {
                    c619500OBl.LIZLLL += c619540OBp2.LIZ * c619500OBl.LJII;
                    if (!c619540OBp2.LIZJ || this.a.LJIIJJI != null || !state.isPreLayout()) {
                        int i5 = c619500OBl.LJ;
                        int i6 = this.n.LIZ;
                        c619500OBl.LJ = i5 - i6;
                        i3 -= i6;
                    }
                    int i7 = c619500OBl.LJIIIIZZ;
                    if (i7 != Integer.MIN_VALUE) {
                        int i8 = i7 + this.n.LIZ;
                        c619500OBl.LJIIIIZZ = i8;
                        int i9 = c619500OBl.LJ;
                        if (i9 < 0) {
                            c619500OBl.LJIIIIZZ = i8 + i9;
                        }
                        LJIJI(recycler, c619500OBl);
                    }
                    if (z && this.n.LIZLLL) {
                        break;
                    }
                    z2 = true;
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        if (z2) {
            updateCardLayoutInfo();
        }
        return i - c619500OBl.LJ;
    }

    public void LJIIZILJ(RecyclerView.Recycler recycler, RecyclerView.State state, C619500OBl c619500OBl, C619540OBp c619540OBp) {
        boolean z;
        int paddingTop;
        int iLIZLLL;
        int paddingLeft;
        int iLIZLLL2;
        boolean z2;
        View viewLIZ = c619500OBl.LIZ(recycler);
        if (viewLIZ == null) {
            c619540OBp.LIZIZ = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewLIZ.getLayoutParams();
        if (c619500OBl.LJIIJJI == null) {
            boolean z3 = this.d;
            if (c619500OBl.LJII == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3 == z2) {
                addView(viewLIZ);
            } else {
                addView(viewLIZ, 0);
            }
        } else {
            boolean z4 = this.d;
            if (c619500OBl.LJII == -1) {
                z = true;
            } else {
                z = false;
            }
            if (z4 == z) {
                addDisappearingView(viewLIZ);
            } else {
                addDisappearingView(viewLIZ, 0);
            }
        }
        measureChildWithMargins(viewLIZ, 0, 0);
        c619540OBp.LIZ = this.b.LIZJ(viewLIZ);
        if (getOrientation() == 1) {
            if (isLayoutRTL()) {
                iLIZLLL2 = getWidth() - getPaddingRight();
                paddingLeft = iLIZLLL2 - this.b.LIZLLL(viewLIZ);
            } else {
                paddingLeft = getPaddingLeft();
                iLIZLLL2 = this.b.LIZLLL(viewLIZ) + paddingLeft;
            }
            if (c619500OBl.LJII == -1) {
                iLIZLLL = c619500OBl.LIZLLL;
                paddingTop = iLIZLLL - c619540OBp.LIZ;
            } else {
                paddingTop = c619500OBl.LIZLLL;
                iLIZLLL = c619540OBp.LIZ + paddingTop;
            }
        } else {
            paddingTop = getPaddingTop();
            iLIZLLL = this.b.LIZLLL(viewLIZ) + paddingTop;
            if (c619500OBl.LJII == -1) {
                iLIZLLL2 = c619500OBl.LIZLLL;
                paddingLeft = iLIZLLL2 - c619540OBp.LIZ;
            } else {
                paddingLeft = c619500OBl.LIZLLL;
                iLIZLLL2 = c619540OBp.LIZ + paddingLeft;
            }
        }
        layoutDecorated(viewLIZ, paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop, iLIZLLL2 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, iLIZLLL - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            c619540OBp.LIZJ = true;
        }
        c619540OBp.LIZLLL = viewLIZ.isFocusable();
    }

    public final void updateLayoutStateExpose(int i, int i2, boolean z, RecyclerView.State state) {
        int iLJIIIIZZ;
        this.a.LJIIIZ = getExtraLayoutSpace(state);
        C619500OBl c619500OBl = this.a;
        c619500OBl.LJII = i;
        int i3 = -1;
        if (i == 1) {
            c619500OBl.LJIIIZ += this.b.LJII();
            View childClosestToEndExpose = getChildClosestToEndExpose();
            C619500OBl c619500OBl2 = this.a;
            if (!this.d) {
                i3 = 1;
            }
            c619500OBl2.LJI = i3;
            int position = getPosition(childClosestToEndExpose);
            C619500OBl c619500OBl3 = this.a;
            c619500OBl2.LJFF = position + c619500OBl3.LJI;
            c619500OBl3.LIZLLL = this.b.LIZIZ(childClosestToEndExpose) + computeAlignOffset(childClosestToEndExpose, true, false);
            iLJIIIIZZ = this.a.LIZLLL - this.b.LJI();
        } else {
            View childClosestToStartExpose = getChildClosestToStartExpose();
            this.a.LJIIIZ += this.b.LJIIIIZZ();
            C619500OBl c619500OBl4 = this.a;
            if (this.d) {
                i3 = 1;
            }
            c619500OBl4.LJI = i3;
            int position2 = getPosition(childClosestToStartExpose);
            C619500OBl c619500OBl5 = this.a;
            c619500OBl4.LJFF = position2 + c619500OBl5.LJI;
            c619500OBl5.LIZLLL = this.b.LJ(childClosestToStartExpose) + computeAlignOffset(childClosestToStartExpose, false, false);
            iLJIIIIZZ = (-this.a.LIZLLL) + this.b.LJIIIIZZ();
        }
        C619500OBl c619500OBl6 = this.a;
        c619500OBl6.LJ = i2;
        if (z) {
            c619500OBl6.LJ = i2 - iLJIIIIZZ;
        }
        c619500OBl6.LJIIIIZZ = iLJIIIIZZ;
    }
}
