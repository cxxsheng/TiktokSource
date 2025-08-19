package androidx.recyclerview.widget;

import X.C2289211EcG;
import X.C2289271EcM;
import X.C2289421Ecb;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SaasLinearLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;

/* loaded from: classes46.dex */
public class SaasLinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public int b;
    public C2289271EcM c;
    public OrientationHelper d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public SavedState l;

    /* renamed from: m, reason: collision with root package name */
    public final C2289211EcG f5100m;
    public final C2289421Ecb n;
    public final int o;
    public final int a = 1;
    public final boolean i = true;
    public int j = -1;
    public int k = Integer.MIN_VALUE;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1EcW
            @Override // android.os.Parcelable.Creator
            public final SaasLinearLayoutManager.SavedState[] newArray(int i) {
                return new SaasLinearLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SaasLinearLayoutManager.SavedState createFromParcel(Parcel parcel) {
                return new SaasLinearLayoutManager.SavedState(parcel);
            }
        };
        public int a;
        public int b;
        public boolean c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
            this.c = savedState.c;
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt() == 1;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final void ensureLayoutState() {
        if (this.c == null) {
            this.c = new C2289271EcM();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        if (this.l == null && this.e == this.h) {
            return true;
        }
        return false;
    }

    public final View getChildClosestToEnd() {
        int childCount;
        if (this.g) {
            childCount = 0;
        } else {
            childCount = getChildCount() - 1;
        }
        return getChildAt(childCount);
    }

    public final View getChildClosestToStart() {
        int childCount;
        if (this.g) {
            childCount = getChildCount() - 1;
        } else {
            childCount = 0;
        }
        return getChildAt(childCount);
    }

    public final void resolveShouldLayoutReverse() {
        if (this.b != 1 && getLayoutDirection() == 1) {
            this.g = !this.f;
        } else {
            this.g = this.f;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean shouldMeasureTwice() {
        if (getHeightMode() != 1073741824 && getWidthMode() != 1073741824 && hasFlexibleChildInBothOrientations()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.l != null) {
            return new SavedState(this.l);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.e ^ this.g;
            savedState.c = z;
            if (z) {
                View childClosestToEnd = getChildClosestToEnd();
                savedState.b = this.d.getEndAfterPadding() - this.d.getDecoratedEnd(childClosestToEnd);
                savedState.a = getPosition(childClosestToEnd);
                return savedState;
            }
            View childClosestToStart = getChildClosestToStart();
            savedState.a = getPosition(childClosestToStart);
            savedState.b = this.d.getDecoratedStart(childClosestToStart) - this.d.getStartAfterPadding();
            return savedState;
        }
        savedState.a = -1;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.l == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.l = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.l = null;
        this.j = -1;
        this.k = Integer.MIN_VALUE;
        this.f5100m.LIZLLL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        this.j = i;
        this.k = Integer.MIN_VALUE;
        SavedState savedState = this.l;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.computeScrollExtent(state, this.d, findFirstVisibleChildClosestToStart(!this.i, true), findFirstVisibleChildClosestToEnd(!this.i, true), this, this.i);
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.computeScrollOffset(state, this.d, findFirstVisibleChildClosestToStart(!this.i, true), findFirstVisibleChildClosestToEnd(!this.i, true), this, this.i, this.g);
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.computeScrollRange(state, this.d, findFirstVisibleChildClosestToStart(!this.i, true), findFirstVisibleChildClosestToEnd(!this.i, true), this, this.i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.g) {
            i2 = -1;
        }
        if (this.b == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i) {
                return childAt;
            }
        }
        return super.findViewByPosition(i);
    }

    public final int getExtraLayoutSpace(RecyclerView.State state) {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.b == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return this.a * (height - paddingBottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int position;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
            int position2 = -1;
            if (viewFindOneVisibleChild == null) {
                position = -1;
            } else {
                position = getPosition(viewFindOneVisibleChild);
            }
            accessibilityEvent.setFromIndex(position);
            View viewFindOneVisibleChild2 = findOneVisibleChild(getChildCount() - 1, -1, false, true);
            if (viewFindOneVisibleChild2 != null) {
                position2 = getPosition(viewFindOneVisibleChild2);
            }
            accessibilityEvent.setToIndex(position2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    public final void scrollToPositionWithOffset(int i, int i2) {
        this.j = i;
        this.k = i2;
        SavedState savedState = this.l;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        if (this.g) {
            return findOneVisibleChild(0, getChildCount(), z, true);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z, true);
    }

    public final View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        if (this.g) {
            return findOneVisibleChild(getChildCount() - 1, -1, z, true);
        }
        return findOneVisibleChild(0, getChildCount(), z, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectInitialPrefetchPositions(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z;
        int i2;
        int i3;
        SavedState savedState = this.l;
        int i4 = 1;
        if (savedState != null && (i2 = savedState.a) >= 0) {
            z = savedState.c;
        } else {
            resolveShouldLayoutReverse();
            z = this.g;
            i2 = this.j;
            if (i2 == -1) {
                if (z) {
                    i2 = i - 1;
                    i4 = -1;
                } else {
                    i2 = 0;
                }
            }
            for (i3 = 0; i3 < this.o && i2 >= 0 && i2 < i; i3++) {
                layoutPrefetchRegistry.addPosition(i2, 0);
                i2 += i4;
            }
            return;
        }
        if (z) {
            i4 = -1;
        }
        while (i3 < this.o) {
            layoutPrefetchRegistry.addPosition(i2, 0);
            i2 += i4;
        }
    }

    public final View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if (i2 <= i && i2 >= i) {
            return getChildAt(i);
        }
        if (this.d.getDecoratedStart(getChildAt(i)) < this.d.getStartAfterPadding()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = MessageConstant.MessageType.MESSAGE_NOTIFICATION;
        }
        if (this.b == 0) {
            return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, i4);
        }
        return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, i4);
    }

    public final void updateLayoutStateToFillEnd(int i, int i2) {
        int i3;
        this.c.LIZJ = this.d.getEndAfterPadding() - i2;
        C2289271EcM c2289271EcM = this.c;
        if (this.g) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        c2289271EcM.LJ = i3;
        c2289271EcM.LIZLLL = i;
        c2289271EcM.LJFF = 1;
        c2289271EcM.LIZIZ = i2;
        c2289271EcM.LJI = Integer.MIN_VALUE;
    }

    public final void updateLayoutStateToFillStart(int i, int i2) {
        int i3;
        this.c.LIZJ = i2 - this.d.getStartAfterPadding();
        C2289271EcM c2289271EcM = this.c;
        c2289271EcM.LIZLLL = i;
        if (this.g) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        c2289271EcM.LJ = i3;
        c2289271EcM.LJFF = -1;
        c2289271EcM.LIZIZ = i2;
        c2289271EcM.LJI = Integer.MIN_VALUE;
    }

    public final void LJIIZILJ(RecyclerView.Recycler recycler, C2289271EcM c2289271EcM) {
        if (c2289271EcM.LIZ && !c2289271EcM.LJIIJ) {
            if (c2289271EcM.LJFF == -1) {
                int i = c2289271EcM.LJI;
                int i2 = c2289271EcM.LJIIIIZZ;
                int childCount = getChildCount();
                if (i >= 0) {
                    int end = (this.d.getEnd() - i) + i2;
                    if (this.g) {
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = getChildAt(i3);
                            if (this.d.getDecoratedStart(childAt) < end || this.d.getTransformedStartWithDecoration(childAt) < end) {
                                recycleChildren(recycler, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = childCount - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View childAt2 = getChildAt(i5);
                        if (this.d.getDecoratedStart(childAt2) < end || this.d.getTransformedStartWithDecoration(childAt2) < end) {
                            recycleChildren(recycler, i4, i5);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            int i6 = c2289271EcM.LJI;
            int i7 = c2289271EcM.LJIIIIZZ;
            if (i6 >= 0) {
                int i8 = i6 - i7;
                int childCount2 = getChildCount();
                if (this.g) {
                    int i9 = childCount2 - 1;
                    for (int i10 = i9; i10 >= 0; i10--) {
                        View childAt3 = getChildAt(i10);
                        if (this.d.getDecoratedEnd(childAt3) > i8 || this.d.getTransformedEndWithDecoration(childAt3) > i8) {
                            recycleChildren(recycler, i9, i10);
                            return;
                        }
                    }
                    return;
                }
                for (int i11 = 0; i11 < childCount2; i11++) {
                    View childAt4 = getChildAt(i11);
                    if (this.d.getDecoratedEnd(childAt4) > i8 || this.d.getTransformedEndWithDecoration(childAt4) > i8) {
                        recycleChildren(recycler, 0, i11);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03c1  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r18, androidx.recyclerview.widget.RecyclerView.State r19) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.SaasLinearLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (this.b != 1) {
                return scrollBy(i, recycler, state);
            }
            return 0;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (this.b != 0) {
                return scrollBy(i, recycler, state);
            }
            return 0;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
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

    public final int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.c.LIZ = true;
        ensureLayoutState();
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        updateLayoutState(i2, iAbs, true, state);
        C2289271EcM c2289271EcM = this.c;
        int iLJIILLIIL = c2289271EcM.LJI + LJIILLIIL(recycler, c2289271EcM, state, false);
        if (iLJIILLIIL < 0) {
            return 0;
        }
        if (iAbs > iLJIILLIIL) {
            i = i2 * iLJIILLIIL;
        }
        this.d.offsetChildren(-i);
        this.c.getClass();
        return i;
    }

    public final View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        int i3;
        ensureLayoutState();
        if (z) {
            i3 = 24579;
        } else {
            i3 = 320;
        }
        if (this.b == 0) {
            return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, 320);
        }
        return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(i, i2, i3, 320);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i3;
        if (this.b != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            if (i > 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            updateLayoutState(i3, Math.abs(i), true, state);
            C2289271EcM c2289271EcM = this.c;
            int i4 = c2289271EcM.LIZLLL;
            if (i4 >= 0 && i4 < state.getItemCount()) {
                layoutPrefetchRegistry.addPosition(i4, Math.max(0, c2289271EcM.LJI));
            }
        }
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int endAfterPadding;
        int endAfterPadding2 = this.d.getEndAfterPadding() - i;
        if (endAfterPadding2 > 0) {
            int i2 = -scrollBy(-endAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (endAfterPadding = this.d.getEndAfterPadding() - i3) > 0) {
                this.d.offsetChildren(endAfterPadding);
                return endAfterPadding + i2;
            }
            return i2;
        }
        return 0;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int startAfterPadding;
        int startAfterPadding2 = i - this.d.getStartAfterPadding();
        if (startAfterPadding2 > 0) {
            int i2 = -scrollBy(startAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (startAfterPadding = i3 - this.d.getStartAfterPadding()) > 0) {
                this.d.offsetChildren(-startAfterPadding);
                return i2 - startAfterPadding;
            }
            return i2;
        }
        return 0;
    }

    public SaasLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.b = 1;
        C2289211EcG c2289211EcG = new C2289211EcG();
        this.f5100m = c2289211EcG;
        this.n = new C2289421Ecb();
        this.o = 2;
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0 && i3 != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid orientation:");
            sb.append(i3);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        assertNotInLayoutOrScroll(null);
        if (i3 != this.b || this.d == null) {
            OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(this, i3);
            this.d = orientationHelperCreateOrientationHelper;
            c2289211EcG.LIZ = orientationHelperCreateOrientationHelper;
            this.b = i3;
            requestLayout();
        }
        boolean z = properties.reverseLayout;
        assertNotInLayoutOrScroll(null);
        if (z != this.f) {
            this.f = z;
            requestLayout();
        }
        boolean z2 = properties.LIZIZ;
        assertNotInLayoutOrScroll(null);
        if (this.h != z2) {
            this.h = z2;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    public final void prepareForDrop(View view, View view2, int i, int i2) {
        char c;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        if (position < position2) {
            c = 1;
        } else {
            c = 65535;
        }
        if (this.g) {
            if (c == 1) {
                scrollToPositionWithOffset(position2, this.d.getEndAfterPadding() - (this.d.getDecoratedStart(view2) + this.d.getDecoratedMeasurement(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.d.getEndAfterPadding() - this.d.getDecoratedEnd(view2));
                return;
            }
        }
        if (c == 65535) {
            scrollToPositionWithOffset(position2, this.d.getDecoratedStart(view2));
        } else {
            scrollToPositionWithOffset(position2, this.d.getDecoratedEnd(view2) - this.d.getDecoratedMeasurement(view));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        if (r8.b == 1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00af, code lost:
    
        if (r8.b == 0) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5 A[RETURN] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r9, int r10, androidx.recyclerview.widget.RecyclerView.Recycler r11, androidx.recyclerview.widget.RecyclerView.State r12) {
        /*
            r8 = this;
            r8.resolveShouldLayoutReverse()
            int r0 = r8.getChildCount()
            r7 = 0
            if (r0 != 0) goto Lb
            return r7
        Lb:
            r1 = -1
            r6 = 1
            r4 = 0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r6) goto La1
            r0 = 2
            if (r10 == r0) goto L96
            r0 = 17
            if (r10 == r0) goto Lad
            r0 = 33
            if (r10 == r0) goto L91
            r0 = 66
            if (r10 == r0) goto L8c
            r0 = 130(0x82, float:1.82E-43)
            if (r10 != r0) goto Lb6
            int r0 = r8.b
            if (r0 != r6) goto Lb6
        L29:
            r3 = 1
        L2a:
            r8.ensureLayoutState()
            r8.ensureLayoutState()
            androidx.recyclerview.widget.OrientationHelper r0 = r8.d
            int r0 = r0.getTotalSpace()
            float r2 = (float) r0
            r0 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r2 = r2 * r0
            int r0 = (int) r2
            r8.updateLayoutState(r3, r0, r4, r12)
            X.1EcM r0 = r8.c
            r0.LJI = r5
            r0.LIZ = r4
            r8.LJIILLIIL(r11, r0, r12, r6)
            if (r3 != r1) goto L6e
            boolean r0 = r8.g
            if (r0 == 0) goto L65
            int r0 = r8.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r2 = r8.findOnePartiallyOrCompletelyInvisibleChild(r0, r1)
        L58:
            android.view.View r1 = r8.getChildClosestToStart()
        L5c:
            boolean r0 = r1.hasFocusable()
            if (r0 == 0) goto Lb5
            if (r2 != 0) goto Lb4
            return r7
        L65:
            int r0 = r8.getChildCount()
            android.view.View r2 = r8.findOnePartiallyOrCompletelyInvisibleChild(r4, r0)
            goto L58
        L6e:
            boolean r0 = r8.g
            if (r0 == 0) goto L81
            int r0 = r8.getChildCount()
            android.view.View r2 = r8.findOnePartiallyOrCompletelyInvisibleChild(r4, r0)
        L7a:
            if (r3 == r1) goto L58
            android.view.View r1 = r8.getChildClosestToEnd()
            goto L5c
        L81:
            int r0 = r8.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r2 = r8.findOnePartiallyOrCompletelyInvisibleChild(r0, r1)
            goto L7a
        L8c:
            int r0 = r8.b
            if (r0 != 0) goto Lb6
            goto L29
        L91:
            int r0 = r8.b
            if (r0 != r6) goto Lb6
            goto Lb1
        L96:
            int r0 = r8.b
            if (r0 == r6) goto L29
            int r0 = r8.getLayoutDirection()
            if (r0 != r6) goto L29
            goto Lb1
        La1:
            int r0 = r8.b
            if (r0 == r6) goto Lb1
            int r0 = r8.getLayoutDirection()
            if (r0 != r6) goto Lb1
            goto L29
        Lad:
            int r0 = r8.b
            if (r0 != 0) goto Lb6
        Lb1:
            r3 = -1
            goto L2a
        Lb4:
            return r1
        Lb5:
            return r2
        Lb6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.SaasLinearLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    public final void updateLayoutState(int i, int i2, boolean z, RecyclerView.State state) {
        boolean z2;
        int startAfterPadding;
        C2289271EcM c2289271EcM = this.c;
        int i3 = 1;
        if (this.d.getMode() == 0 && this.d.getEnd() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c2289271EcM.LJIIJ = z2;
        this.c.LJII = getExtraLayoutSpace(state);
        C2289271EcM c2289271EcM2 = this.c;
        c2289271EcM2.LJFF = i;
        int i4 = c2289271EcM2.LJII;
        c2289271EcM2.LJIIIIZZ = i4;
        if (i == 1) {
            c2289271EcM2.LJII = i4 + this.d.getEndPadding();
            View childClosestToEnd = getChildClosestToEnd();
            C2289271EcM c2289271EcM3 = this.c;
            if (this.g) {
                i3 = -1;
            }
            c2289271EcM3.LJ = i3;
            int position = getPosition(childClosestToEnd);
            C2289271EcM c2289271EcM4 = this.c;
            c2289271EcM3.LIZLLL = position + c2289271EcM4.LJ;
            c2289271EcM4.LIZIZ = this.d.getDecoratedEnd(childClosestToEnd);
            startAfterPadding = this.d.getDecoratedEnd(childClosestToEnd) - this.d.getEndAfterPadding();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.c.LJII += this.d.getStartAfterPadding();
            C2289271EcM c2289271EcM5 = this.c;
            if (!this.g) {
                i3 = -1;
            }
            c2289271EcM5.LJ = i3;
            int position2 = getPosition(childClosestToStart);
            C2289271EcM c2289271EcM6 = this.c;
            c2289271EcM5.LIZLLL = position2 + c2289271EcM6.LJ;
            c2289271EcM6.LIZIZ = this.d.getDecoratedStart(childClosestToStart);
            startAfterPadding = (-this.d.getDecoratedStart(childClosestToStart)) + this.d.getStartAfterPadding();
        }
        C2289271EcM c2289271EcM7 = this.c;
        c2289271EcM7.LIZJ = i2;
        if (z) {
            c2289271EcM7.LIZJ = i2 - startAfterPadding;
        }
        c2289271EcM7.LJI = startAfterPadding;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108 A[EDGE_INSN: B:87:0x0108->B:64:0x0108 BREAK  A[LOOP:0: B:8:0x001d->B:90:0x001d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL(androidx.recyclerview.widget.RecyclerView.Recycler r20, X.C2289271EcM r21, androidx.recyclerview.widget.RecyclerView.State r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.SaasLinearLayoutManager.LJIILLIIL(androidx.recyclerview.widget.RecyclerView$Recycler, X.1EcM, androidx.recyclerview.widget.RecyclerView$State, boolean):int");
    }

    public final View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3) {
        int i4;
        ensureLayoutState();
        int startAfterPadding = this.d.getStartAfterPadding();
        int endAfterPadding = this.d.getEndAfterPadding();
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
                    if (this.d.getDecoratedStart(childAt) < endAfterPadding && this.d.getDecoratedEnd(childAt) >= startAfterPadding) {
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
}
