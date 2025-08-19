package com.bytedance.android.live.broadcast.utils.flexlayout;

import X.C2289811EdE;
import X.C2289821EdF;
import X.C2289831EdG;
import X.C2289841EdH;
import X.C2289951EdS;
import X.InterfaceC2289941EdR;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements InterfaceC2289941EdR, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect y = new Rect();
    public int a;
    public int b;
    public int c;
    public boolean e;
    public boolean f;
    public RecyclerView.Recycler i;
    public RecyclerView.State j;
    public C2289831EdG k;
    public final C2289821EdF l;

    /* renamed from: m, reason: collision with root package name */
    public OrientationHelper f5649m;
    public OrientationHelper n;
    public SavedState o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final SparseArray<View> f5650t;
    public final Context u;
    public View v;
    public int w;
    public final C2289951EdS x;
    public final int d = -1;
    public List<C2289841EdH> g = new ArrayList();
    public final C2289811EdE h = new C2289811EdE(this);

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: X.1ETo
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.LayoutParams[] newArray(int i) {
                return new FlexboxLayoutManager.LayoutParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.LayoutParams createFromParcel(Parcel parcel) {
                return new FlexboxLayoutManager.LayoutParams(parcel);
            }
        };
        public final float a;
        public final float b;
        public final int c;
        public final float d;
        public int e;
        public int f;
        public final int g;
        public final int h;
        public final boolean i;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int LJJJJLI() {
            return this.h;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final float LJLJI() {
            return this.d;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final float LJZ() {
            return this.a;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int LLFII() {
            return this.c;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final boolean LLFZ() {
            return this.i;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final float LLIIIZ() {
            return this.b;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMaxWidth() {
            return this.g;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMinHeight() {
            return this.f;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getMinWidth() {
            return this.e;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public LayoutParams() {
            super(-2, -2);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final void B(int i) {
            this.e = i;
        }

        @Override // com.bytedance.android.live.broadcast.utils.flexlayout.FlexItem
        public final void v(int i) {
            this.f = i;
        }

        public LayoutParams(Parcel parcel) {
            boolean z;
            super(-2, -2);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            this.c = parcel.readInt();
            this.d = parcel.readFloat();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeInt(this.c);
            parcel.writeFloat(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1EdN
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState[] newArray(int i) {
                return new FlexboxLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState createFromParcel(Parcel parcel) {
                return new FlexboxLayoutManager.SavedState(parcel);
            }
        };
        public int a;
        public int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SavedState{mAnchorPosition=");
            sb.append(this.a);
            sb.append(", mAnchorOffset=");
            sb.append(this.b);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    public final int getFlexItemCount() {
        return this.j.getItemCount();
    }

    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public final void LJJIII() {
        int widthMode;
        boolean z;
        if (isMainAxisDirectionHorizontal()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        C2289831EdG c2289831EdG = this.k;
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z = false;
        } else {
            z = true;
        }
        c2289831EdG.LIZIZ = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        int width;
        if (this.b == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            int width2 = getWidth();
            View view = this.v;
            if (view != null) {
                width = view.getWidth();
            } else {
                width = 0;
            }
            if (width2 <= width) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        int height;
        if (this.b == 0) {
            return !isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            return true;
        }
        int height2 = getHeight();
        View view = this.v;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        if (height2 > height) {
            return true;
        }
        return false;
    }

    public final int getLargestMainSize() {
        if (this.g.size() == 0) {
            return 0;
        }
        int size = this.g.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.g.get(i).LIZ);
        }
        return iMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.o != null) {
            return new SavedState(this.o);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            savedState.a = getPosition(childAt);
            savedState.b = this.f5649m.getDecoratedStart(childAt) - this.f5649m.getStartAfterPadding();
            return savedState;
        }
        savedState.a = -1;
        return savedState;
    }

    public final void LJIILLIIL() {
        if (this.f5649m != null) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            if (this.b == 0) {
                this.f5649m = OrientationHelper.createHorizontalHelper(this);
                this.n = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f5649m = OrientationHelper.createVerticalHelper(this);
                this.n = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.b == 0) {
            this.f5649m = OrientationHelper.createVerticalHelper(this);
            this.n = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f5649m = OrientationHelper.createHorizontalHelper(this);
            this.n = OrientationHelper.createVerticalHelper(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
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
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.v = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.o = (SavedState) parcelable;
            requestLayout();
        }
    }

    public final int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public final View getFlexItemAt(int i) {
        View view = this.f5650t.get(i);
        if (view != null) {
            return view;
        }
        return this.i.getViewForPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.o = null;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.w = -1;
        this.l.LIZIZ();
        this.f5650t.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        this.p = i;
        this.q = Integer.MIN_VALUE;
        SavedState savedState = this.o;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final View LJIJ(int i) {
        View viewLJJ = LJJ(0, getChildCount(), i);
        if (viewLJJ == null) {
            return null;
        }
        int i2 = this.h.LIZJ[getPosition(viewLJJ)];
        if (i2 == -1) {
            return null;
        }
        return LJIJI(viewLJJ, this.g.get(i2));
    }

    public final View LJIJJ(int i) {
        View viewLJJ = LJJ(getChildCount() - 1, -1, i);
        if (viewLJJ == null) {
            return null;
        }
        return LJIJJLI(viewLJJ, this.g.get(this.h.LIZJ[getPosition(viewLJJ)]));
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        LJIILLIIL();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJ == null || viewLJIJJ == null) {
            return 0;
        }
        return Math.min(this.f5649m.getTotalSpace(), this.f5649m.getDecoratedEnd(viewLJIJJ) - this.f5649m.getDecoratedStart(viewLJIJ));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        View childAt;
        int i2;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        if (i < getPosition(childAt)) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        if (isMainAxisDirectionHorizontal()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    public final void setFlexDirection(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.f5649m = null;
            this.n = null;
            this.g.clear();
            this.l.LIZIZ();
            this.l.LIZLLL = 0;
            requestLayout();
        }
    }

    public final int LJJIFFI(int i) {
        int height;
        int height2;
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        LJIILLIIL();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.v;
        if (zIsMainAxisDirectionHorizontal) {
            height = view.getWidth();
            height2 = getWidth();
        } else {
            height = view.getHeight();
            height2 = getHeight();
        }
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((height2 + this.l.LIZLLL) - height, iAbs);
            }
            i2 = this.l.LIZLLL;
            if (i2 + i <= 0) {
                return i;
            }
        } else {
            if (i > 0) {
                return Math.min((height2 - this.l.LIZLLL) - height, i);
            }
            i2 = this.l.LIZLLL;
            if (i2 + i >= 0) {
                return i;
            }
        }
        return -i2;
    }

    public final void LJJIIJ(int i) {
        int position = -1;
        View viewLJIL = LJIL(getChildCount() - 1, -1);
        if (viewLJIL != null) {
            position = getPosition(viewLJIL);
        }
        if (i >= position) {
            return;
        }
        int childCount = getChildCount();
        this.h.LJI(childCount);
        this.h.LJII(childCount);
        this.h.LJFF(childCount);
        if (i >= this.h.LIZJ.length) {
            return;
        }
        this.w = i;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.p = getPosition(childAt);
        if (!isMainAxisDirectionHorizontal() && this.e) {
            this.q = this.f5649m.getDecoratedEnd(childAt) + this.f5649m.getEndPadding();
        } else {
            this.q = this.f5649m.getDecoratedStart(childAt) - this.f5649m.getStartAfterPadding();
        }
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() != 0 && viewLJIJ != null && viewLJIJJ != null) {
            int position = getPosition(viewLJIJ);
            int position2 = getPosition(viewLJIJJ);
            int iAbs = Math.abs(this.f5649m.getDecoratedEnd(viewLJIJJ) - this.f5649m.getDecoratedStart(viewLJIJ));
            int[] iArr = this.h.LIZJ;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (this.f5649m.getStartAfterPadding() - this.f5649m.getDecoratedStart(viewLJIJ)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        int position;
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJ == null || viewLJIJJ == null) {
            return 0;
        }
        View viewLJIL = LJIL(0, getChildCount());
        int position2 = -1;
        if (viewLJIL == null) {
            position = -1;
        } else {
            position = getPosition(viewLJIL);
        }
        View viewLJIL2 = LJIL(getChildCount() - 1, -1);
        if (viewLJIL2 != null) {
            position2 = getPosition(viewLJIL2);
        }
        return (int) ((Math.abs(this.f5649m.getDecoratedEnd(viewLJIJJ) - this.f5649m.getDecoratedStart(viewLJIJ)) / ((position2 - position) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public final void updateViewCache(int i, View view) {
        this.f5650t.put(i, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIJI(android.view.View r7, X.C2289841EdH r8) {
        /*
            r6 = this;
            boolean r5 = r6.isMainAxisDirectionHorizontal()
            int r4 = r8.LIZLLL
            r3 = 1
        L7:
            if (r3 >= r4) goto L3e
            android.view.View r2 = r6.getChildAt(r3)
            if (r2 == 0) goto L2c
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L2c
            boolean r0 = r6.e
            if (r0 == 0) goto L2f
            if (r5 != 0) goto L2f
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r1 = r0.getDecoratedEnd(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r0 = r0.getDecoratedEnd(r2)
            if (r1 >= r0) goto L2c
        L2b:
            r7 = r2
        L2c:
            int r3 = r3 + 1
            goto L7
        L2f:
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r1 = r0.getDecoratedStart(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r0 = r0.getDecoratedStart(r2)
            if (r1 <= r0) goto L2c
            goto L2b
        L3e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager.LJIJI(android.view.View, X.1EdH):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIJJLI(android.view.View r7, X.C2289841EdH r8) {
        /*
            r6 = this;
            boolean r5 = r6.isMainAxisDirectionHorizontal()
            int r0 = r6.getChildCount()
            int r3 = r0 + (-2)
            int r1 = r6.getChildCount()
            int r0 = r8.LIZLLL
            int r1 = r1 - r0
            int r4 = r1 + (-1)
        L13:
            if (r3 <= r4) goto L4a
            android.view.View r2 = r6.getChildAt(r3)
            if (r2 == 0) goto L38
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L38
            boolean r0 = r6.e
            if (r0 == 0) goto L3b
            if (r5 != 0) goto L3b
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r1 = r0.getDecoratedStart(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r0 = r0.getDecoratedStart(r2)
            if (r1 <= r0) goto L38
        L37:
            r7 = r2
        L38:
            int r3 = r3 + (-1)
            goto L13
        L3b:
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r1 = r0.getDecoratedEnd(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.f5649m
            int r0 = r0.getDecoratedEnd(r2)
            if (r1 >= r0) goto L38
            goto L37
        L4a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager.LJIJJLI(android.view.View, X.1EdH):android.view.View");
    }

    public final View LJIL(int i, int i2) {
        int i3;
        boolean z;
        boolean z2;
        if (i2 > i) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        while (i != i2) {
            View childAt = getChildAt(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
            if (decoratedLeft < width && decoratedRight < paddingLeft) {
                z = false;
            } else {
                z = true;
            }
            if (decoratedTop < height && decoratedBottom < paddingTop) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z && z2) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(androidx.recyclerview.widget.RecyclerView.Recycler r11, X.C2289831EdG r12) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager.LJJII(androidx.recyclerview.widget.RecyclerView$Recycler, X.1EdG):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0203  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r24, androidx.recyclerview.widget.RecyclerView.State r25) {
        /*
            Method dump skipped, instructions count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        }
        if (size < i) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (isMainAxisDirectionHorizontal() && this.b != 0) {
                int iLJJIFFI = LJJIFFI(i);
                this.l.LIZLLL += iLJJIFFI;
                this.n.offsetChildren(-iLJJIFFI);
                return iLJJIFFI;
            }
            int iLJJI = LJJI(i, recycler, state);
            this.f5650t.clear();
            return iLJJI;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.flexlayout.FlexboxLayoutManager", "com_bytedance_android_live_broadcast_utils_flexlayout_FlexboxLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (isMainAxisDirectionHorizontal() || (this.b == 0 && !isMainAxisDirectionHorizontal())) {
                int iLJJI = LJJI(i, recycler, state);
                this.f5650t.clear();
                return iLJJI;
            }
            int iLJJIFFI = LJJIFFI(i);
            this.l.LIZLLL += iLJJIFFI;
            this.n.offsetChildren(-iLJJIFFI);
            return iLJJIFFI;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.flexlayout.FlexboxLayoutManager", "com_bytedance_android_live_broadcast_utils_flexlayout_FlexboxLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final View LJJ(int i, int i2, int i3) {
        int i4;
        int position;
        LJIILLIIL();
        if (this.k == null) {
            this.k = new C2289831EdG();
        }
        int startAfterPadding = this.f5649m.getStartAfterPadding();
        int endAfterPadding = this.f5649m.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f5649m.getDecoratedStart(childAt) >= startAfterPadding && this.f5649m.getDecoratedEnd(childAt) <= endAfterPadding) {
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

    public final void LJJIIJZLJL(C2289821EdF c2289821EdF, boolean z, boolean z2) {
        int i;
        if (z2) {
            LJJIII();
        } else {
            this.k.LIZIZ = false;
        }
        if (!isMainAxisDirectionHorizontal() && this.e) {
            this.k.LIZ = c2289821EdF.LIZJ - getPaddingRight();
        } else {
            this.k.LIZ = this.f5649m.getEndAfterPadding() - c2289821EdF.LIZJ;
        }
        C2289831EdG c2289831EdG = this.k;
        c2289831EdG.LIZLLL = c2289821EdF.LIZ;
        c2289831EdG.LJII = 1;
        c2289831EdG.LJIIIIZZ = 1;
        c2289831EdG.LJ = c2289821EdF.LIZJ;
        c2289831EdG.LJFF = Integer.MIN_VALUE;
        c2289831EdG.LIZJ = c2289821EdF.LIZIZ;
        if (z && this.g.size() > 1 && (i = c2289821EdF.LIZIZ) >= 0 && i < this.g.size() - 1) {
            C2289841EdH c2289841EdH = this.g.get(c2289821EdF.LIZIZ);
            C2289831EdG c2289831EdG2 = this.k;
            c2289831EdG2.LIZJ++;
            c2289831EdG2.LIZLLL += c2289841EdH.LIZLLL;
        }
    }

    public final void LJJIIZ(C2289821EdF c2289821EdF, boolean z, boolean z2) {
        if (z2) {
            LJJIII();
        } else {
            this.k.LIZIZ = false;
        }
        if (!isMainAxisDirectionHorizontal() && this.e) {
            this.k.LIZ = (this.v.getWidth() - c2289821EdF.LIZJ) - this.f5649m.getStartAfterPadding();
        } else {
            this.k.LIZ = c2289821EdF.LIZJ - this.f5649m.getStartAfterPadding();
        }
        C2289831EdG c2289831EdG = this.k;
        c2289831EdG.LIZLLL = c2289821EdF.LIZ;
        c2289831EdG.LJII = 1;
        c2289831EdG.LJIIIIZZ = -1;
        c2289831EdG.LJ = c2289821EdF.LIZJ;
        c2289831EdG.LJFF = Integer.MIN_VALUE;
        int i = c2289821EdF.LIZIZ;
        c2289831EdG.LIZJ = i;
        if (z && i > 0) {
            int size = this.g.size();
            int i2 = c2289821EdF.LIZIZ;
            if (size > i2) {
                C2289841EdH c2289841EdH = this.g.get(i2);
                C2289831EdG c2289831EdG2 = this.k;
                c2289831EdG2.LIZJ--;
                c2289831EdG2.LIZLLL -= c2289841EdH.LIZLLL;
            }
        }
    }

    public final int LJIIZILJ(RecyclerView.Recycler recycler, RecyclerView.State state, C2289831EdG c2289831EdG) {
        int i;
        int i2;
        int i3;
        int i4 = c2289831EdG.LJFF;
        if (i4 != Integer.MIN_VALUE) {
            int i5 = c2289831EdG.LIZ;
            if (i5 < 0) {
                c2289831EdG.LJFF = i4 + i5;
            }
            LJJII(recycler, c2289831EdG);
        }
        int i6 = c2289831EdG.LIZ;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i7 = i6;
        int i8 = 0;
        while (true) {
            if (i7 <= 0 && !this.k.LIZIZ) {
                break;
            }
            List<C2289841EdH> list = this.g;
            int i9 = c2289831EdG.LIZLLL;
            if (i9 < 0 || i9 >= state.getItemCount() || (i = c2289831EdG.LIZJ) < 0 || i >= list.size()) {
                break;
            }
            C2289841EdH c2289841EdH = this.g.get(c2289831EdG.LIZJ);
            c2289831EdG.LIZLLL = c2289841EdH.LJIIJ;
            if (isMainAxisDirectionHorizontal()) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int width = getWidth();
                int i10 = c2289831EdG.LJ;
                if (c2289831EdG.LJIIIIZZ == -1) {
                    i10 -= c2289841EdH.LIZJ;
                }
                int i11 = c2289831EdG.LIZLLL;
                float f = this.l.LIZLLL;
                float measuredWidth = paddingLeft - f;
                float measuredWidth2 = (width - paddingRight) - f;
                float fMax = Math.max(0.0f, 0.0f);
                int i12 = c2289841EdH.LIZLLL;
                int i13 = 0;
                for (int i14 = i11; i14 < i11 + i12; i14++) {
                    View flexItemAt = getFlexItemAt(i14);
                    if (flexItemAt != null) {
                        if (c2289831EdG.LJIIIIZZ == 1) {
                            calculateItemDecorationsForChild(flexItemAt, y);
                            addView(flexItemAt);
                        } else {
                            calculateItemDecorationsForChild(flexItemAt, y);
                            addView(flexItemAt, i13);
                            i13++;
                        }
                        long j = this.h.LIZLLL[i14];
                        int i15 = (int) j;
                        int i16 = (int) (j >> 32);
                        if (shouldMeasureChild(flexItemAt, i15, i16, (RecyclerView.LayoutParams) flexItemAt.getLayoutParams())) {
                            flexItemAt.measure(i15, i16);
                        }
                        float leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) r4).leftMargin + getLeftDecorationWidth(flexItemAt);
                        float rightDecorationWidth = measuredWidth2 - (((ViewGroup.MarginLayoutParams) r4).rightMargin + getRightDecorationWidth(flexItemAt));
                        int topDecorationHeight = i10 + getTopDecorationHeight(flexItemAt);
                        if (this.e) {
                            this.h.LJIIJJI(flexItemAt, c2289841EdH, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                        } else {
                            this.h.LJIIJJI(flexItemAt, c2289841EdH, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth(), topDecorationHeight + flexItemAt.getMeasuredHeight());
                        }
                        measuredWidth = leftDecorationWidth + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r4).rightMargin + getRightDecorationWidth(flexItemAt) + fMax;
                        measuredWidth2 = rightDecorationWidth - (((flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r4).leftMargin) + getLeftDecorationWidth(flexItemAt)) + fMax);
                    }
                }
                c2289831EdG.LIZJ += this.k.LJIIIIZZ;
                i3 = c2289841EdH.LIZJ;
            } else {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i17 = c2289831EdG.LJ;
                if (c2289831EdG.LJIIIIZZ == -1) {
                    int i18 = c2289841EdH.LIZJ;
                    i2 = i17 + i18;
                    i17 -= i18;
                } else {
                    i2 = i17;
                }
                int i19 = c2289831EdG.LIZLLL;
                float f2 = this.l.LIZLLL;
                float measuredHeight = paddingTop - f2;
                float measuredHeight2 = (height - paddingBottom) - f2;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i20 = c2289841EdH.LIZLLL;
                int i21 = 0;
                for (int i22 = i19; i22 < i19 + i20; i22++) {
                    View flexItemAt2 = getFlexItemAt(i22);
                    if (flexItemAt2 != null) {
                        long j2 = this.h.LIZLLL[i22];
                        int i23 = (int) j2;
                        int i24 = (int) (j2 >> 32);
                        if (shouldMeasureChild(flexItemAt2, i23, i24, (RecyclerView.LayoutParams) flexItemAt2.getLayoutParams())) {
                            flexItemAt2.measure(i23, i24);
                        }
                        float topDecorationHeight2 = measuredHeight + ((ViewGroup.MarginLayoutParams) r4).topMargin + getTopDecorationHeight(flexItemAt2);
                        float bottomDecorationHeight = measuredHeight2 - (((ViewGroup.MarginLayoutParams) r4).rightMargin + getBottomDecorationHeight(flexItemAt2));
                        if (c2289831EdG.LJIIIIZZ == 1) {
                            calculateItemDecorationsForChild(flexItemAt2, y);
                            addView(flexItemAt2);
                        } else {
                            calculateItemDecorationsForChild(flexItemAt2, y);
                            addView(flexItemAt2, i21);
                            i21++;
                        }
                        int leftDecorationWidth2 = i17 + getLeftDecorationWidth(flexItemAt2);
                        int rightDecorationWidth2 = i2 - getRightDecorationWidth(flexItemAt2);
                        boolean z = this.e;
                        if (z) {
                            if (this.f) {
                                this.h.LJIIL(flexItemAt2, c2289841EdH, z, rightDecorationWidth2 - flexItemAt2.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt2.getMeasuredHeight(), rightDecorationWidth2, Math.round(bottomDecorationHeight));
                            } else {
                                this.h.LJIIL(flexItemAt2, c2289841EdH, z, rightDecorationWidth2 - flexItemAt2.getMeasuredWidth(), Math.round(topDecorationHeight2), rightDecorationWidth2, Math.round(topDecorationHeight2) + flexItemAt2.getMeasuredHeight());
                            }
                        } else if (this.f) {
                            this.h.LJIIL(flexItemAt2, c2289841EdH, false, leftDecorationWidth2, Math.round(bottomDecorationHeight) - flexItemAt2.getMeasuredHeight(), leftDecorationWidth2 + flexItemAt2.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        } else {
                            this.h.LJIIL(flexItemAt2, c2289841EdH, false, leftDecorationWidth2, Math.round(topDecorationHeight2), leftDecorationWidth2 + flexItemAt2.getMeasuredWidth(), Math.round(topDecorationHeight2) + flexItemAt2.getMeasuredHeight());
                        }
                        measuredHeight = topDecorationHeight2 + flexItemAt2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r4).topMargin + getBottomDecorationHeight(flexItemAt2) + fMax2;
                        measuredHeight2 = bottomDecorationHeight - (((flexItemAt2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r4).bottomMargin) + getTopDecorationHeight(flexItemAt2)) + fMax2);
                    }
                }
                c2289831EdG.LIZJ += this.k.LJIIIIZZ;
                i3 = c2289841EdH.LIZJ;
            }
            i8 += i3;
            if (!zIsMainAxisDirectionHorizontal && this.e) {
                c2289831EdG.LJ -= c2289841EdH.LIZJ * c2289831EdG.LJIIIIZZ;
            } else {
                c2289831EdG.LJ += c2289841EdH.LIZJ * c2289831EdG.LJIIIIZZ;
            }
            i7 -= c2289841EdH.LIZJ;
        }
        int i25 = c2289831EdG.LIZ - i8;
        c2289831EdG.LIZ = i25;
        int i26 = c2289831EdG.LJFF;
        if (i26 != Integer.MIN_VALUE) {
            int i27 = i26 + i8;
            c2289831EdG.LJFF = i27;
            if (i25 < 0) {
                c2289831EdG.LJFF = i27 + i25;
            }
            LJJII(recycler, c2289831EdG);
        }
        return i6 - c2289831EdG.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJI(int r25, androidx.recyclerview.widget.RecyclerView.Recycler r26, androidx.recyclerview.widget.RecyclerView.State r27) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.flexlayout.FlexboxLayoutManager.LJJI(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        LJJIIJ(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        LJJIIJ(i);
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        if (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
            return false;
        }
        return true;
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iLJJI;
        int endAfterPadding;
        if (!isMainAxisDirectionHorizontal() && this.e) {
            int startAfterPadding = i - this.f5649m.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iLJJI = LJJI(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f5649m.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iLJJI = -LJJI(-endAfterPadding2, recycler, state);
        }
        int i2 = i + iLJJI;
        if (z && (endAfterPadding = this.f5649m.getEndAfterPadding() - i2) > 0) {
            this.f5649m.offsetChildren(endAfterPadding);
            return endAfterPadding + iLJJI;
        }
        return iLJJI;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iLJJI;
        int startAfterPadding;
        if (!isMainAxisDirectionHorizontal() && this.e) {
            int endAfterPadding = this.f5649m.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iLJJI = LJJI(-endAfterPadding, recycler, state);
        } else {
            int startAfterPadding2 = i - this.f5649m.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iLJJI = -LJJI(startAfterPadding2, recycler, state);
        }
        int i2 = i + iLJJI;
        if (z && (startAfterPadding = i2 - this.f5649m.getStartAfterPadding()) > 0) {
            this.f5649m.offsetChildren(-startAfterPadding);
            return iLJJI - startAfterPadding;
        }
        return iLJJI;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        C2289821EdF c2289821EdF = new C2289821EdF(this);
        this.l = c2289821EdF;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.r = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.f5650t = new SparseArray<>();
        this.w = -1;
        this.x = new C2289951EdS();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        int i4 = this.b;
        if (i4 != 1) {
            if (i4 == 0) {
                removeAllViews();
                this.g.clear();
                c2289821EdF.LIZIZ();
                c2289821EdF.LIZLLL = 0;
            }
            this.b = 1;
            this.f5649m = null;
            this.n = null;
            requestLayout();
        }
        if (this.c != 4) {
            removeAllViews();
            this.g.clear();
            c2289821EdF.LIZIZ();
            c2289821EdF.LIZLLL = 0;
            this.c = 4;
            requestLayout();
        }
        this.u = context;
    }
}
