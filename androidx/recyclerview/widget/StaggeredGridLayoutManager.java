package androidx.recyclerview.widget;

import X.C2289181EcD;
import X.C2289321EcR;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes46.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final int GAP_HANDLING_LAZY = 1;
    public int mFullSizeSpec;
    public boolean mLastLayoutFromEnd;
    public boolean mLastLayoutRTL;
    public final LayoutState mLayoutState;
    public int mOrientation;
    public SavedState mPendingSavedState;
    public int[] mPrefetchDistances;
    public OrientationHelper mPrimaryOrientation;
    public BitSet mRemainingSpans;
    public boolean mReverseLayout;
    public OrientationHelper mSecondaryOrientation;
    public boolean mShouldReverseLayout;
    public int mSizePerSpan;
    public C2289181EcD[] mSpans;
    public int mSpanCount = -1;
    public int mPendingScrollPosition = -1;
    public int mPendingScrollPositionOffset = Integer.MIN_VALUE;
    public LazySpanLookup mLazySpanLookup = new LazySpanLookup();
    public int mGapStrategy = 2;
    public final Rect mTmpRect = new Rect();
    public final C2289321EcR mAnchorInfo = new C2289321EcR(this);
    public boolean mLaidOutInvalidFullSpan = false;
    public boolean mSmoothScrollbarEnabled = true;
    public final Runnable mCheckForGapsRunnable = new Runnable() { // from class: X.1Ecd
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.checkForGaps();
        }
    };

    public static class LazySpanLookup {
        public int[] mData;
        public List<FullSpanItem> mFullSpanItems;

        public int invalidateAfter(int i) {
            return androidx_recyclerview_widget_StaggeredGridLayoutManager$LazySpanLookup_androidx_recyclerview_widget_StaggeredGridLayoutManagerLancet_invalidateAfter(this, i);
        }

        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: X.1DjU
                @Override // android.os.Parcelable.Creator
                public final StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem[] newArray(int i) {
                    return new StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem[i];
                }

                @Override // android.os.Parcelable.Creator
                public final StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem createFromParcel(Parcel parcel) {
                    return new StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem(parcel);
                }
            };
            public int mGapDir;
            public int[] mGapPerSpan;
            public boolean mHasUnwantedGapAfter;
            public int mPosition;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public FullSpanItem() {
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FullSpanItem{mPosition=");
                sb.append(this.mPosition);
                sb.append(", mGapDir=");
                sb.append(this.mGapDir);
                sb.append(", mHasUnwantedGapAfter=");
                sb.append(this.mHasUnwantedGapAfter);
                sb.append(", mGapPerSpan=");
                sb.append(Arrays.toString(this.mGapPerSpan));
                sb.append('}');
                return StringBuilderCache.release(sb);
            }

            public int getGapForSpan(int i) {
                int[] iArr = this.mGapPerSpan;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            public FullSpanItem(Parcel parcel) {
                this.mPosition = parcel.readInt();
                this.mGapDir = parcel.readInt();
                this.mHasUnwantedGapAfter = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.mGapPerSpan = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.mPosition);
                parcel.writeInt(this.mGapDir);
                parcel.writeInt(this.mHasUnwantedGapAfter ? 1 : 0);
                int[] iArr = this.mGapPerSpan;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.mGapPerSpan);
                } else {
                    parcel.writeInt(0);
                }
            }
        }

        public void clear() {
            int[] iArr = this.mData;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.mFullSpanItems = null;
        }

        public int getSpan(int i) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length) {
                return iArr[i];
            }
            return -1;
        }

        public int sizeForPosition(int i) {
            int length = this.mData.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        public FullSpanItem getFullSpanItem(int i) {
            List<FullSpanItem> list = this.mFullSpanItems;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.mFullSpanItems.get(size);
                if (fullSpanItem.mPosition == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        private int invalidateFullSpansAfter(int i) {
            if (this.mFullSpanItems == null) {
                return -1;
            }
            FullSpanItem fullSpanItem = getFullSpanItem(i);
            if (fullSpanItem != null) {
                this.mFullSpanItems.remove(fullSpanItem);
            }
            int size = this.mFullSpanItems.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                if (this.mFullSpanItems.get(i2).mPosition >= i) {
                    if (i2 != -1) {
                        FullSpanItem fullSpanItem2 = this.mFullSpanItems.get(i2);
                        this.mFullSpanItems.remove(i2);
                        return fullSpanItem2.mPosition;
                    }
                } else {
                    i2++;
                }
            }
            return -1;
        }

        public void addFullSpanItem(FullSpanItem fullSpanItem) {
            if (this.mFullSpanItems == null) {
                this.mFullSpanItems = new ArrayList();
            }
            int size = this.mFullSpanItems.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.mFullSpanItems.get(i);
                if (fullSpanItem2.mPosition == fullSpanItem.mPosition) {
                    this.mFullSpanItems.remove(i);
                }
                if (fullSpanItem2.mPosition >= fullSpanItem.mPosition) {
                    this.mFullSpanItems.add(i, fullSpanItem);
                    return;
                }
            }
            this.mFullSpanItems.add(fullSpanItem);
        }

        public int androidx_recyclerview_widget_StaggeredGridLayoutManager$LazySpanLookup__invalidateAfter$___twin___(int i) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iInvalidateFullSpansAfter = invalidateFullSpansAfter(i);
            if (iInvalidateFullSpansAfter == -1) {
                int[] iArr2 = this.mData;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.mData.length;
            }
            int i2 = iInvalidateFullSpansAfter + 1;
            Arrays.fill(this.mData, i, i2, -1);
            return i2;
        }

        public void ensureSize(int i) {
            int[] iArr = this.mData;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.mData = iArr2;
                Arrays.fill(iArr2, -1);
            } else {
                if (i < iArr.length) {
                    return;
                }
                int[] iArr3 = new int[sizeForPosition(i)];
                this.mData = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.mData;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public int forceInvalidateAfter(int i) {
            List<FullSpanItem> list = this.mFullSpanItems;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.mFullSpanItems.get(size).mPosition >= i) {
                        this.mFullSpanItems.remove(size);
                    }
                }
            }
            return invalidateAfter(i);
        }

        public void setSpan(int i, C2289181EcD c2289181EcD) {
            ensureSize(i);
            this.mData[i] = c2289181EcD.LJ;
        }

        private void offsetFullSpansForAddition(int i, int i2) {
            List<FullSpanItem> list = this.mFullSpanItems;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.mFullSpanItems.get(size);
                int i3 = fullSpanItem.mPosition;
                if (i3 >= i) {
                    fullSpanItem.mPosition = i3 + i2;
                }
            }
        }

        public void offsetForAddition(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                ensureSize(i3);
                int[] iArr2 = this.mData;
                System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
                Arrays.fill(this.mData, i, i3, -1);
                offsetFullSpansForAddition(i, i2);
            }
        }

        private void offsetFullSpansForRemoval(int i, int i2) {
            List<FullSpanItem> list = this.mFullSpanItems;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.mFullSpanItems.get(size);
                int i4 = fullSpanItem.mPosition;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.mFullSpanItems.remove(size);
                    } else {
                        fullSpanItem.mPosition = i4 - i2;
                    }
                }
            }
        }

        public void offsetForRemoval(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length) {
                int i3 = i + i2;
                ensureSize(i3);
                int[] iArr2 = this.mData;
                System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
                int[] iArr3 = this.mData;
                Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
                offsetFullSpansForRemoval(i, i2);
            }
        }

        public static int androidx_recyclerview_widget_StaggeredGridLayoutManager$LazySpanLookup_androidx_recyclerview_widget_StaggeredGridLayoutManagerLancet_invalidateAfter(LazySpanLookup lazySpanLookup, int i) {
            int i2 = 0;
            if (!SettingsManager.getInstance().getBooleanValue("fix_StaggeredGridLayoutManager_out_of_bounds", false)) {
                return lazySpanLookup.androidx_recyclerview_widget_StaggeredGridLayoutManager$LazySpanLookup__invalidateAfter$___twin___(i);
            }
            int[] iArr = lazySpanLookup.mData;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            if (lazySpanLookup.mFullSpanItems != null) {
                FullSpanItem fullSpanItem = lazySpanLookup.getFullSpanItem(i);
                if (fullSpanItem != null) {
                    lazySpanLookup.mFullSpanItems.remove(fullSpanItem);
                }
                int size = lazySpanLookup.mFullSpanItems.size();
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    if (lazySpanLookup.mFullSpanItems.get(i2).mPosition >= i) {
                        if (i2 != -1) {
                            FullSpanItem fullSpanItem2 = lazySpanLookup.mFullSpanItems.get(i2);
                            lazySpanLookup.mFullSpanItems.remove(i2);
                            int i3 = fullSpanItem2.mPosition;
                            if (i3 != -1) {
                                int iMin = Math.min(i3 + 1, iArr.length);
                                Arrays.fill(iArr, i, iMin, -1);
                                return iMin;
                            }
                        }
                    } else {
                        i2++;
                    }
                }
            }
            Arrays.fill(iArr, i, iArr.length, -1);
            return iArr.length;
        }

        public FullSpanItem getFirstFullSpanItemInRange(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.mFullSpanItems;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.mFullSpanItems.get(i4);
                int i5 = fullSpanItem.mPosition;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.mGapDir == i3 || (z && fullSpanItem.mHasUnwantedGapAfter))) {
                    return fullSpanItem;
                }
            }
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return androidx_recyclerview_widget_StaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(this, i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return androidx_recyclerview_widget_StaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(this, i, recycler, state);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        public boolean mFullSpan;
        public C2289181EcD mSpan;

        public boolean isFullSpan() {
            return this.mFullSpan;
        }

        public final int getSpanIndex() {
            C2289181EcD c2289181EcD = this.mSpan;
            if (c2289181EcD == null) {
                return -1;
            }
            return c2289181EcD.LJ;
        }

        public void setFullSpan(boolean z) {
            this.mFullSpan = z;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1Dlj
            @Override // android.os.Parcelable.Creator
            public final StaggeredGridLayoutManager.SavedState[] newArray(int i) {
                return new StaggeredGridLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final StaggeredGridLayoutManager.SavedState createFromParcel(Parcel parcel) {
                return new StaggeredGridLayoutManager.SavedState(parcel);
            }
        };
        public int a;
        public int b;
        public int c;
        public int[] d;
        public int e;
        public int[] f;
        public List<LazySpanLookup.FullSpanItem> g;
        public boolean h;
        public boolean i;
        public boolean j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.c = savedState.c;
            this.a = savedState.a;
            this.b = savedState.b;
            this.d = savedState.d;
            this.e = savedState.e;
            this.f = savedState.f;
            this.h = savedState.h;
            this.i = savedState.i;
            this.j = savedState.j;
            this.g = savedState.g;
        }

        public SavedState(Parcel parcel) {
            boolean z;
            boolean z2;
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            int i = parcel.readInt();
            this.c = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.d = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.e = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f = iArr2;
                parcel.readIntArray(iArr2);
            }
            if (parcel.readInt() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.h = z;
            if (parcel.readInt() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.i = z2;
            this.j = parcel.readInt() == 1;
            this.g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }
    }

    public int getGapStrategy() {
        return this.mGapStrategy;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public int getSpanCount() {
        return this.mSpanCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.mOrientation == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.mOrientation == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        if (this.mGapStrategy != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null) {
            return true;
        }
        return false;
    }

    public int getFirstChildPosition() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public void invalidateSpanAssignments() {
        this.mLazySpanLookup.clear();
        requestLayout();
    }

    public boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    private void createOrientationHelpers() {
        this.mPrimaryOrientation = OrientationHelper.createOrientationHelper(this, this.mOrientation);
        this.mSecondaryOrientation = OrientationHelper.createOrientationHelper(this, 1 - this.mOrientation);
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation != 1 && isLayoutRTL()) {
            this.mShouldReverseLayout = !this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = this.mReverseLayout;
        }
    }

    public boolean areAllEndsEqual() {
        int iLJIIIIZZ = this.mSpans[0].LJIIIIZZ(Integer.MIN_VALUE);
        for (int i = 1; i < this.mSpanCount; i++) {
            if (this.mSpans[i].LJIIIIZZ(Integer.MIN_VALUE) != iLJIIIIZZ) {
                return false;
            }
        }
        return true;
    }

    public boolean areAllStartsEqual() {
        int iLJIIJJI = this.mSpans[0].LJIIJJI(Integer.MIN_VALUE);
        for (int i = 1; i < this.mSpanCount; i++) {
            if (this.mSpans[i].LJIIJJI(Integer.MIN_VALUE) != iLJIIJJI) {
                return false;
            }
        }
        return true;
    }

    public int findFirstVisibleItemPositionInt() {
        View viewFindFirstVisibleItemClosestToStart;
        if (this.mShouldReverseLayout) {
            viewFindFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToEnd(true);
        } else {
            viewFindFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToStart(true);
        }
        if (viewFindFirstVisibleItemClosestToStart == null) {
            return -1;
        }
        return getPosition(viewFindFirstVisibleItemClosestToStart);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    public int getLastChildPosition() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public boolean checkForGaps() {
        int firstChildPosition;
        int lastChildPosition;
        int i;
        if (getChildCount() == 0 || this.mGapStrategy == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.mShouldReverseLayout) {
            firstChildPosition = getLastChildPosition();
            lastChildPosition = getFirstChildPosition();
        } else {
            firstChildPosition = getFirstChildPosition();
            lastChildPosition = getLastChildPosition();
        }
        if (firstChildPosition == 0 && hasGapsToFix() != null) {
            this.mLazySpanLookup.clear();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.mLaidOutInvalidFullSpan) {
            return false;
        }
        if (this.mShouldReverseLayout) {
            i = -1;
        } else {
            i = 1;
        }
        int i2 = lastChildPosition + 1;
        LazySpanLookup.FullSpanItem firstFullSpanItemInRange = this.mLazySpanLookup.getFirstFullSpanItemInRange(firstChildPosition, i2, i, true);
        if (firstFullSpanItemInRange == null) {
            this.mLaidOutInvalidFullSpan = false;
            this.mLazySpanLookup.forceInvalidateAfter(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem firstFullSpanItemInRange2 = this.mLazySpanLookup.getFirstFullSpanItemInRange(firstChildPosition, firstFullSpanItemInRange.mPosition, -i, true);
        if (firstFullSpanItemInRange2 == null) {
            this.mLazySpanLookup.forceInvalidateAfter(firstFullSpanItemInRange.mPosition);
        } else {
            this.mLazySpanLookup.forceInvalidateAfter(firstFullSpanItemInRange2.mPosition + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    private void repositionToWrapContentIfNecessary() {
        if (this.mSecondaryOrientation.getMode() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float decoratedMeasurement = this.mSecondaryOrientation.getDecoratedMeasurement(childAt);
            if (decoratedMeasurement >= fMax) {
                if (((LayoutParams) childAt.getLayoutParams()).isFullSpan()) {
                    decoratedMeasurement = (decoratedMeasurement * 1.0f) / this.mSpanCount;
                }
                fMax = Math.max(fMax, decoratedMeasurement);
            }
        }
        int i2 = this.mSizePerSpan;
        int iRound = Math.round(fMax * this.mSpanCount);
        if (this.mSecondaryOrientation.getMode() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.mSecondaryOrientation.getTotalSpace());
        }
        updateMeasureSpecs(iRound);
        if (this.mSizePerSpan == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.mFullSpan) {
                if (isLayoutRTL() && this.mOrientation == 1) {
                    int i4 = this.mSpanCount;
                    int i5 = layoutParams.mSpan.LJ;
                    childAt2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.mSizePerSpan) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = layoutParams.mSpan.LJ;
                    int i7 = this.mSizePerSpan * i6;
                    int i8 = i6 * i2;
                    if (this.mOrientation == 1) {
                        childAt2.offsetLeftAndRight(i7 - i8);
                    } else {
                        childAt2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View hasGapsToFix() {
        /*
            r10 = this;
            int r6 = r10.getChildCount()
            r2 = 1
            int r6 = r6 - r2
            java.util.BitSet r5 = new java.util.BitSet
            int r0 = r10.mSpanCount
            r5.<init>(r0)
            int r1 = r10.mSpanCount
            r0 = 0
            r5.set(r0, r1, r2)
            int r0 = r10.mOrientation
            r9 = -1
            if (r0 != r2) goto La2
            boolean r0 = r10.isLayoutRTL()
            if (r0 == 0) goto La2
            r8 = 1
        L1f:
            boolean r0 = r10.mShouldReverseLayout
            if (r0 == 0) goto L9e
            r0 = -1
        L24:
            if (r6 >= r0) goto L27
            r9 = 1
        L27:
            if (r6 == r0) goto La5
            android.view.View r4 = r10.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r7 = r4.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r7 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r7
            X.1EcD r1 = r7.mSpan
            int r1 = r1.LJ
            boolean r1 = r5.get(r1)
            if (r1 == 0) goto L4d
            X.1EcD r1 = r7.mSpan
            boolean r1 = r10.checkSpanForGap(r1)
            if (r1 == 0) goto L46
            return r4
        L46:
            X.1EcD r1 = r7.mSpan
            int r1 = r1.LJ
            r5.clear(r1)
        L4d:
            boolean r1 = r7.mFullSpan
            if (r1 != 0) goto L9c
            int r1 = r6 + r9
            if (r1 == r0) goto L9c
            android.view.View r3 = r10.getChildAt(r1)
            boolean r1 = r10.mShouldReverseLayout
            if (r1 == 0) goto L6f
            androidx.recyclerview.widget.OrientationHelper r1 = r10.mPrimaryOrientation
            int r2 = r1.getDecoratedEnd(r4)
            androidx.recyclerview.widget.OrientationHelper r1 = r10.mPrimaryOrientation
            int r1 = r1.getDecoratedEnd(r3)
            if (r2 >= r1) goto L6c
            return r4
        L6c:
            if (r2 != r1) goto L9c
            goto L80
        L6f:
            androidx.recyclerview.widget.OrientationHelper r1 = r10.mPrimaryOrientation
            int r2 = r1.getDecoratedStart(r4)
            androidx.recyclerview.widget.OrientationHelper r1 = r10.mPrimaryOrientation
            int r1 = r1.getDecoratedStart(r3)
            if (r2 <= r1) goto L7e
            return r4
        L7e:
            if (r2 != r1) goto L9c
        L80:
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r3
            X.1EcD r1 = r7.mSpan
            int r2 = r1.LJ
            X.1EcD r1 = r3.mSpan
            int r1 = r1.LJ
            int r2 = r2 - r1
            if (r2 >= 0) goto L9a
            r2 = 1
        L92:
            if (r8 >= 0) goto L98
            r1 = 1
        L95:
            if (r2 == r1) goto L9c
            return r4
        L98:
            r1 = 0
            goto L95
        L9a:
            r2 = 0
            goto L92
        L9c:
            int r6 = r6 + r9
            goto L27
        L9e:
            int r0 = r6 + 1
            r6 = 0
            goto L24
        La2:
            r8 = -1
            goto L1f
        La5:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        int firstChildPosition;
        int iLJIIJJI;
        int startAfterPadding;
        int[] iArr;
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        savedState.h = this.mReverseLayout;
        savedState.i = this.mLastLayoutFromEnd;
        savedState.j = this.mLastLayoutRTL;
        LazySpanLookup lazySpanLookup = this.mLazySpanLookup;
        if (lazySpanLookup != null && (iArr = lazySpanLookup.mData) != null) {
            savedState.f = iArr;
            savedState.e = iArr.length;
            savedState.g = lazySpanLookup.mFullSpanItems;
        } else {
            savedState.e = 0;
        }
        if (getChildCount() > 0) {
            if (this.mLastLayoutFromEnd) {
                firstChildPosition = getLastChildPosition();
            } else {
                firstChildPosition = getFirstChildPosition();
            }
            savedState.a = firstChildPosition;
            savedState.b = findFirstVisibleItemPositionInt();
            int i = this.mSpanCount;
            savedState.c = i;
            savedState.d = new int[i];
            for (int i2 = 0; i2 < this.mSpanCount; i2++) {
                if (this.mLastLayoutFromEnd) {
                    iLJIIJJI = this.mSpans[i2].LJIIIIZZ(Integer.MIN_VALUE);
                    if (iLJIIJJI != Integer.MIN_VALUE) {
                        startAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
                        iLJIIJJI -= startAfterPadding;
                    }
                } else {
                    iLJIIJJI = this.mSpans[i2].LJIIJJI(Integer.MIN_VALUE);
                    if (iLJIIJJI != Integer.MIN_VALUE) {
                        startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
                        iLJIIJJI -= startAfterPadding;
                    }
                }
                savedState.d[i2] = iLJIIJJI;
            }
        } else {
            savedState.a = -1;
            savedState.b = -1;
            savedState.c = 0;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            checkForGaps();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.mLazySpanLookup.clear();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    private void appendViewToAllSpans(View view) {
        for (int i = this.mSpanCount - 1; i >= 0; i--) {
            this.mSpans[i].LIZ(view);
        }
    }

    private int calculateScrollDirectionForPosition(int i) {
        boolean z;
        if (getChildCount() == 0) {
            if (!this.mShouldReverseLayout) {
                return -1;
            }
            return 1;
        }
        if (i < getFirstChildPosition()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.mShouldReverseLayout) {
            return -1;
        }
        return 1;
    }

    private int findFirstReferenceChildPosition(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private int findLastReferenceChildPosition(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    private int getMaxEnd(int i) {
        int iLJIIIIZZ = this.mSpans[0].LJIIIIZZ(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int iLJIIIIZZ2 = this.mSpans[i2].LJIIIIZZ(i);
            if (iLJIIIIZZ2 > iLJIIIIZZ) {
                iLJIIIIZZ = iLJIIIIZZ2;
            }
        }
        return iLJIIIIZZ;
    }

    private int getMaxStart(int i) {
        int iLJIIJJI = this.mSpans[0].LJIIJJI(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int iLJIIJJI2 = this.mSpans[i2].LJIIJJI(i);
            if (iLJIIJJI2 > iLJIIJJI) {
                iLJIIJJI = iLJIIJJI2;
            }
        }
        return iLJIIJJI;
    }

    private int getMinEnd(int i) {
        int iLJIIIIZZ = this.mSpans[0].LJIIIIZZ(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int iLJIIIIZZ2 = this.mSpans[i2].LJIIIIZZ(i);
            if (iLJIIIIZZ2 < iLJIIIIZZ) {
                iLJIIIIZZ = iLJIIIIZZ2;
            }
        }
        return iLJIIIIZZ;
    }

    private int getMinStart(int i) {
        int iLJIIJJI = this.mSpans[0].LJIIJJI(i);
        for (int i2 = 1; i2 < this.mSpanCount; i2++) {
            int iLJIIJJI2 = this.mSpans[i2].LJIIJJI(i);
            if (iLJIIJJI2 < iLJIIJJI) {
                iLJIIJJI = iLJIIJJI2;
            }
        }
        return iLJIIJJI;
    }

    private void prependViewToAllSpans(View view) {
        for (int i = this.mSpanCount - 1; i >= 0; i--) {
            this.mSpans[i].LJIILJJIL(view);
        }
    }

    private void setLayoutStateDirection(int i) {
        boolean z;
        LayoutState layoutState = this.mLayoutState;
        layoutState.mLayoutDirection = i;
        boolean z2 = this.mShouldReverseLayout;
        int i2 = 1;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z2 != z) {
            i2 = -1;
        }
        layoutState.mItemDirection = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        int iCalculateScrollDirectionForPosition = calculateScrollDirectionForPosition(i);
        PointF pointF = new PointF();
        if (iCalculateScrollDirectionForPosition == 0) {
            return null;
        }
        if (this.mOrientation == 0) {
            pointF.x = iCalculateScrollDirectionForPosition;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iCalculateScrollDirectionForPosition;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            C2289181EcD c2289181EcD = this.mSpans[i2];
            int i3 = c2289181EcD.LIZIZ;
            if (i3 != Integer.MIN_VALUE) {
                c2289181EcD.LIZIZ = i3 + i;
            }
            int i4 = c2289181EcD.LIZJ;
            if (i4 != Integer.MIN_VALUE) {
                c2289181EcD.LIZJ = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            C2289181EcD c2289181EcD = this.mSpans[i2];
            int i3 = c2289181EcD.LIZIZ;
            if (i3 != Integer.MIN_VALUE) {
                c2289181EcD.LIZIZ = i3 + i;
            }
            int i4 = c2289181EcD.LIZJ;
            if (i4 != Integer.MIN_VALUE) {
                c2289181EcD.LIZJ = i4 + i;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo.LIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.a != i) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        requestLayout();
    }

    public void setGapStrategy(int i) {
        assertNotInLayoutOrScroll(null);
        if (i == this.mGapStrategy) {
            return;
        }
        if (i != 0 && i != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.mGapStrategy = i;
        requestLayout();
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.h != z) {
            savedState.h = z;
        }
        this.mReverseLayout = z;
        requestLayout();
    }

    public void updateMeasureSpecs(int i) {
        this.mSizePerSpan = i / this.mSpanCount;
        this.mFullSizeSpec = View.MeasureSpec.makeMeasureSpec(i, this.mSecondaryOrientation.getMode());
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.computeScrollExtent(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.computeScrollOffset(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.computeScrollRange(state, this.mPrimaryOrientation, findFirstVisibleItemClosestToStart(!this.mSmoothScrollbarEnabled), findFirstVisibleItemClosestToEnd(!this.mSmoothScrollbarEnabled), this, this.mSmoothScrollbarEnabled);
    }

    private LazySpanLookup.FullSpanItem createFullSpanItemFromEnd(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.mGapPerSpan = new int[this.mSpanCount];
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            fullSpanItem.mGapPerSpan[i2] = i - this.mSpans[i2].LJIIIIZZ(i);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem createFullSpanItemFromStart(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.mGapPerSpan = new int[this.mSpanCount];
        for (int i2 = 0; i2 < this.mSpanCount; i2++) {
            fullSpanItem.mGapPerSpan[i2] = this.mSpans[i2].LJIIJJI(i) - i;
        }
        return fullSpanItem;
    }

    private boolean preferLastSpan(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.mOrientation == 0) {
            if (i == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != this.mShouldReverseLayout) {
                return true;
            }
            return false;
        }
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z == this.mShouldReverseLayout) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == isLayoutRTL()) {
            return true;
        }
        return false;
    }

    public View findFirstVisibleItemClosestToEnd(boolean z) {
        int startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(childAt);
            int decoratedEnd = this.mPrimaryOrientation.getDecoratedEnd(childAt);
            if (decoratedEnd > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedEnd > endAfterPadding && z) {
                    if (view == null) {
                        view = childAt;
                    }
                } else {
                    return childAt;
                }
            }
        }
        return view;
    }

    public View findFirstVisibleItemClosestToStart(boolean z) {
        int startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(childAt);
            if (this.mPrimaryOrientation.getDecoratedEnd(childAt) > startAfterPadding && decoratedStart < endAfterPadding) {
                if (decoratedStart < startAfterPadding && z) {
                    if (view == null) {
                        view = childAt;
                    }
                } else {
                    return childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewFindFirstVisibleItemClosestToStart = findFirstVisibleItemClosestToStart(false);
            View viewFindFirstVisibleItemClosestToEnd = findFirstVisibleItemClosestToEnd(false);
            if (viewFindFirstVisibleItemClosestToStart != null && viewFindFirstVisibleItemClosestToEnd != null) {
                int position = getPosition(viewFindFirstVisibleItemClosestToStart);
                int position2 = getPosition(viewFindFirstVisibleItemClosestToEnd);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                } else {
                    accessibilityEvent.setFromIndex(position2);
                    accessibilityEvent.setToIndex(position);
                }
            }
        }
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.mOrientation) {
            return;
        }
        this.mOrientation = i;
        OrientationHelper orientationHelper = this.mPrimaryOrientation;
        this.mPrimaryOrientation = this.mSecondaryOrientation;
        this.mSecondaryOrientation = orientationHelper;
        requestLayout();
    }

    public void setSpanCount(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.mSpanCount) {
            invalidateSpanAssignments();
            this.mSpanCount = i;
            this.mRemainingSpans = new BitSet(this.mSpanCount);
            this.mSpans = new C2289181EcD[this.mSpanCount];
            for (int i2 = 0; i2 < this.mSpanCount; i2++) {
                this.mSpans[i2] = new C2289181EcD(this, i2);
            }
            requestLayout();
        }
    }

    private void applyPendingSavedState(C2289321EcR c2289321EcR) {
        int startAfterPadding;
        SavedState savedState = this.mPendingSavedState;
        int i = savedState.c;
        if (i > 0) {
            if (i != this.mSpanCount) {
                savedState.d = null;
                savedState.c = 0;
                savedState.e = 0;
                savedState.f = null;
                savedState.g = null;
                savedState.a = savedState.b;
            } else {
                for (int i2 = 0; i2 < this.mSpanCount; i2++) {
                    this.mSpans[i2].LIZLLL();
                    SavedState savedState2 = this.mPendingSavedState;
                    int i3 = savedState2.d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        if (savedState2.i) {
                            startAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
                        } else {
                            startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
                        }
                        i3 += startAfterPadding;
                    }
                    C2289181EcD c2289181EcD = this.mSpans[i2];
                    c2289181EcD.LIZIZ = i3;
                    c2289181EcD.LIZJ = i3;
                }
            }
        }
        SavedState savedState3 = this.mPendingSavedState;
        this.mLastLayoutRTL = savedState3.j;
        setReverseLayout(savedState3.h);
        resolveShouldLayoutReverse();
        SavedState savedState4 = this.mPendingSavedState;
        int i4 = savedState4.a;
        if (i4 != -1) {
            this.mPendingScrollPosition = i4;
            c2289321EcR.LIZJ = savedState4.i;
        } else {
            c2289321EcR.LIZJ = this.mShouldReverseLayout;
        }
        if (savedState4.e > 1) {
            LazySpanLookup lazySpanLookup = this.mLazySpanLookup;
            lazySpanLookup.mData = savedState4.f;
            lazySpanLookup.mFullSpanItems = savedState4.g;
        }
    }

    private boolean checkSpanForGap(C2289181EcD c2289181EcD) {
        int i;
        boolean z;
        int i2 = Integer.MIN_VALUE;
        if (this.mShouldReverseLayout) {
            int i3 = c2289181EcD.LIZJ;
            if (i3 == Integer.MIN_VALUE) {
                c2289181EcD.LIZIZ();
                i3 = c2289181EcD.LIZJ;
            }
            if (i3 < this.mPrimaryOrientation.getEndAfterPadding()) {
                z = C2289181EcD.LJIIJ(c2289181EcD.LIZ.get(r1.size() - 1)).mFullSpan;
                return !z;
            }
            return false;
        }
        c2289181EcD.getClass();
        if (!((Boolean) FixStaggeredIndexOutOfBoundsSetting.LIZ.getValue()).booleanValue()) {
            i = c2289181EcD.LIZIZ;
            if (i == Integer.MIN_VALUE) {
                c2289181EcD.LIZJ();
                i = c2289181EcD.LIZIZ;
            }
        } else {
            try {
                i = c2289181EcD.LIZIZ;
                if (i == Integer.MIN_VALUE) {
                    c2289181EcD.LIZJ();
                    i = c2289181EcD.LIZIZ;
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        i2 = i;
        if (i2 > this.mPrimaryOrientation.getStartAfterPadding()) {
            z = C2289181EcD.LJIIJ(c2289181EcD.LIZ.get(0)).mFullSpan;
            return !z;
        }
        return false;
    }

    private int convertFocusDirectionToLayoutDirection(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i != 66) {
                            if (i == 130 && this.mOrientation == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.mOrientation == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.mOrientation == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.mOrientation == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.mOrientation != 1 && isLayoutRTL()) {
                return -1;
            }
            return 1;
        }
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            return -1;
        }
        return 1;
    }

    private C2289181EcD getNextSpan(LayoutState layoutState) {
        int i;
        int i2;
        int i3;
        if (preferLastSpan(layoutState.mLayoutDirection)) {
            i2 = this.mSpanCount - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.mSpanCount;
            i2 = 0;
            i3 = 1;
        }
        C2289181EcD c2289181EcD = null;
        if (layoutState.mLayoutDirection == 1) {
            int startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
            int i4 = UserPublishActiveness.INVALID_VALUE;
            while (i2 != i) {
                C2289181EcD c2289181EcD2 = this.mSpans[i2];
                int iLJIIIIZZ = c2289181EcD2.LJIIIIZZ(startAfterPadding);
                if (iLJIIIIZZ < i4) {
                    c2289181EcD = c2289181EcD2;
                    i4 = iLJIIIIZZ;
                }
                i2 += i3;
            }
            return c2289181EcD;
        }
        int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        int i5 = Integer.MIN_VALUE;
        while (i2 != i) {
            C2289181EcD c2289181EcD3 = this.mSpans[i2];
            int iLJIIJJI = c2289181EcD3.LJIIJJI(endAfterPadding);
            if (iLJIIJJI > i5) {
                c2289181EcD = c2289181EcD3;
                i5 = iLJIIJJI;
            }
            i2 += i3;
        }
        return c2289181EcD;
    }

    public int[] findFirstCompletelyVisibleItemPositions(int[] iArr) {
        int iLJII;
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Provided int[]'s size must be more than or equal to span count. Expected:");
            sb.append(this.mSpanCount);
            sb.append(", array size:");
            sb.append(iArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (int i = 0; i < this.mSpanCount; i++) {
            C2289181EcD c2289181EcD = this.mSpans[i];
            if (c2289181EcD.LJFF.mReverseLayout) {
                iLJII = c2289181EcD.LJII(c2289181EcD.LIZ.size() - 1, -1, true);
            } else {
                iLJII = c2289181EcD.LJII(0, c2289181EcD.LIZ.size(), true);
            }
            iArr[i] = iLJII;
        }
        return iArr;
    }

    public int[] findFirstVisibleItemPositions(int[] iArr) {
        int iLJII;
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Provided int[]'s size must be more than or equal to span count. Expected:");
            sb.append(this.mSpanCount);
            sb.append(", array size:");
            sb.append(iArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (int i = 0; i < this.mSpanCount; i++) {
            C2289181EcD c2289181EcD = this.mSpans[i];
            if (c2289181EcD.LJFF.mReverseLayout) {
                iLJII = c2289181EcD.LJII(c2289181EcD.LIZ.size() - 1, -1, false);
            } else {
                iLJII = c2289181EcD.LJII(0, c2289181EcD.LIZ.size(), false);
            }
            iArr[i] = iLJII;
        }
        return iArr;
    }

    public int[] findLastCompletelyVisibleItemPositions(int[] iArr) {
        int iLJII;
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Provided int[]'s size must be more than or equal to span count. Expected:");
            sb.append(this.mSpanCount);
            sb.append(", array size:");
            sb.append(iArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (int i = 0; i < this.mSpanCount; i++) {
            C2289181EcD c2289181EcD = this.mSpans[i];
            if (c2289181EcD.LJFF.mReverseLayout) {
                iLJII = c2289181EcD.LJII(0, c2289181EcD.LIZ.size(), true);
            } else {
                iLJII = c2289181EcD.LJII(c2289181EcD.LIZ.size() - 1, -1, true);
            }
            iArr[i] = iLJII;
        }
        return iArr;
    }

    public int[] findLastVisibleItemPositions(int[] iArr) {
        int iLJII;
        if (iArr == null) {
            iArr = new int[this.mSpanCount];
        } else if (iArr.length < this.mSpanCount) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Provided int[]'s size must be more than or equal to span count. Expected:");
            sb.append(this.mSpanCount);
            sb.append(", array size:");
            sb.append(iArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        for (int i = 0; i < this.mSpanCount; i++) {
            C2289181EcD c2289181EcD = this.mSpans[i];
            if (c2289181EcD.LJFF.mReverseLayout) {
                iLJII = c2289181EcD.LJII(0, c2289181EcD.LIZ.size(), false);
            } else {
                iLJII = c2289181EcD.LJII(c2289181EcD.LIZ.size() - 1, -1, false);
            }
            iArr[i] = iLJII;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        onLayoutChildren(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return this.mSpanCount;
        }
        return super.getColumnCountForAccessibility(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return this.mSpanCount;
        }
        return super.getRowCountForAccessibility(recycler, state);
    }

    private void updateAllRemainingSpans(int i, int i2) {
        for (int i3 = 0; i3 < this.mSpanCount; i3++) {
            if (!this.mSpans[i3].LIZ.isEmpty()) {
                updateRemainingSpans(this.mSpans[i3], i, i2);
            }
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.State state, C2289321EcR c2289321EcR) {
        int iFindFirstReferenceChildPosition;
        if (this.mLastLayoutFromEnd) {
            iFindFirstReferenceChildPosition = findLastReferenceChildPosition(state.getItemCount());
        } else {
            iFindFirstReferenceChildPosition = findFirstReferenceChildPosition(state.getItemCount());
        }
        c2289321EcR.LIZ = iFindFirstReferenceChildPosition;
        c2289321EcR.LIZIZ = Integer.MIN_VALUE;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        removeCallbacks(this.mCheckForGapsRunnable);
        for (int i = 0; i < this.mSpanCount; i++) {
            this.mSpans[i].LIZLLL();
        }
        recyclerView.requestLayout();
    }

    public void scrollToPositionWithOffset(int i, int i2) {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        requestLayout();
    }

    public void prepareLayoutStateForDelta(int i, RecyclerView.State state) {
        int firstChildPosition;
        int i2;
        if (i > 0) {
            firstChildPosition = getLastChildPosition();
            i2 = 1;
        } else {
            firstChildPosition = getFirstChildPosition();
            i2 = -1;
        }
        this.mLayoutState.mRecycle = true;
        updateLayoutState(firstChildPosition, state);
        setLayoutStateDirection(i2);
        LayoutState layoutState = this.mLayoutState;
        layoutState.mCurrentPosition = firstChildPosition + layoutState.mItemDirection;
        layoutState.mAvailable = Math.abs(i);
    }

    public void updateAnchorInfoForLayout(RecyclerView.State state, C2289321EcR c2289321EcR) {
        int startAfterPadding;
        if (updateAnchorFromPendingData(state, c2289321EcR) || updateAnchorFromChildren(state, c2289321EcR)) {
            return;
        }
        if (c2289321EcR.LIZJ) {
            startAfterPadding = c2289321EcR.LJI.mPrimaryOrientation.getEndAfterPadding();
        } else {
            startAfterPadding = c2289321EcR.LJI.mPrimaryOrientation.getStartAfterPadding();
        }
        c2289321EcR.LIZIZ = startAfterPadding;
        c2289321EcR.LIZ = 0;
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.mOrientation = i2;
        setSpanCount(i);
        this.mLayoutState = new LayoutState();
        createOrientationHelpers();
    }

    private void recycle(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int iMin;
        int iMin2;
        if (layoutState.mRecycle && !layoutState.mInfinite) {
            if (layoutState.mAvailable == 0) {
                if (layoutState.mLayoutDirection == -1) {
                    recycleFromEnd(recycler, layoutState.mEndLine);
                    return;
                } else {
                    recycleFromStart(recycler, layoutState.mStartLine);
                    return;
                }
            }
            if (layoutState.mLayoutDirection == -1) {
                int i = layoutState.mStartLine;
                int maxStart = i - getMaxStart(i);
                if (maxStart < 0) {
                    iMin2 = layoutState.mEndLine;
                } else {
                    iMin2 = layoutState.mEndLine - Math.min(maxStart, layoutState.mAvailable);
                }
                recycleFromEnd(recycler, iMin2);
                return;
            }
            int minEnd = getMinEnd(layoutState.mEndLine) - layoutState.mEndLine;
            if (minEnd < 0) {
                iMin = layoutState.mStartLine;
            } else {
                iMin = Math.min(minEnd, layoutState.mAvailable) + layoutState.mStartLine;
            }
            recycleFromStart(recycler, iMin);
        }
    }

    private void recycleFromEnd(RecyclerView.Recycler recycler, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.mPrimaryOrientation.getDecoratedStart(childAt) >= i && this.mPrimaryOrientation.getTransformedStartWithDecoration(childAt) >= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mFullSpan) {
                    for (int i2 = 0; i2 < this.mSpanCount; i2++) {
                        if (this.mSpans[i2].LIZ.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.mSpanCount; i3++) {
                        this.mSpans[i3].LJIIL();
                    }
                } else if (layoutParams.mSpan.LIZ.size() == 1) {
                    return;
                } else {
                    layoutParams.mSpan.LJIIL();
                }
                removeAndRecycleView(childAt, recycler);
            } else {
                return;
            }
        }
    }

    private void recycleFromStart(RecyclerView.Recycler recycler, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.mPrimaryOrientation.getDecoratedEnd(childAt) <= i && this.mPrimaryOrientation.getTransformedEndWithDecoration(childAt) <= i) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.mFullSpan) {
                    for (int i2 = 0; i2 < this.mSpanCount; i2++) {
                        if (this.mSpans[i2].LIZ.size() == 1) {
                            return;
                        }
                    }
                    for (int i3 = 0; i3 < this.mSpanCount; i3++) {
                        this.mSpans[i3].LJIILIIL();
                    }
                } else if (layoutParams.mSpan.LIZ.size() == 1) {
                    return;
                } else {
                    layoutParams.mSpan.LJIILIIL();
                }
                removeAndRecycleView(childAt, recycler);
            } else {
                return;
            }
        }
    }

    private void updateLayoutState(int i, RecyclerView.State state) {
        int totalSpace;
        int totalSpace2;
        int targetScrollPosition;
        boolean z;
        LayoutState layoutState = this.mLayoutState;
        boolean z2 = false;
        layoutState.mAvailable = 0;
        layoutState.mCurrentPosition = i;
        if (isSmoothScrolling() && (targetScrollPosition = state.getTargetScrollPosition()) != -1) {
            boolean z3 = this.mShouldReverseLayout;
            if (targetScrollPosition < i) {
                z = true;
            } else {
                z = false;
            }
            if (z3 == z) {
                totalSpace = this.mPrimaryOrientation.getTotalSpace();
                totalSpace2 = 0;
            } else {
                totalSpace2 = this.mPrimaryOrientation.getTotalSpace();
                totalSpace = 0;
            }
        } else {
            totalSpace = 0;
            totalSpace2 = 0;
        }
        if (getClipToPadding()) {
            this.mLayoutState.mStartLine = this.mPrimaryOrientation.getStartAfterPadding() - totalSpace2;
            this.mLayoutState.mEndLine = this.mPrimaryOrientation.getEndAfterPadding() + totalSpace;
        } else {
            this.mLayoutState.mEndLine = this.mPrimaryOrientation.getEnd() + totalSpace;
            this.mLayoutState.mStartLine = -totalSpace2;
        }
        LayoutState layoutState2 = this.mLayoutState;
        layoutState2.mStopInFocusable = false;
        layoutState2.mRecycle = true;
        if (this.mPrimaryOrientation.getMode() == 0 && this.mPrimaryOrientation.getEnd() == 0) {
            z2 = true;
        }
        layoutState2.mInfinite = z2;
    }

    public boolean updateAnchorFromPendingData(RecyclerView.State state, C2289321EcR c2289321EcR) {
        int i;
        int startAfterPadding;
        int firstChildPosition;
        int startAfterPadding2;
        boolean z = false;
        if (!state.isPreLayout() && (i = this.mPendingScrollPosition) != -1) {
            if (i >= 0 && i < state.getItemCount()) {
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.a != -1 && savedState.c >= 1) {
                    c2289321EcR.LIZIZ = Integer.MIN_VALUE;
                    c2289321EcR.LIZ = this.mPendingScrollPosition;
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition != null) {
                    if (this.mShouldReverseLayout) {
                        firstChildPosition = getLastChildPosition();
                    } else {
                        firstChildPosition = getFirstChildPosition();
                    }
                    c2289321EcR.LIZ = firstChildPosition;
                    if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                        if (c2289321EcR.LIZJ) {
                            c2289321EcR.LIZIZ = (this.mPrimaryOrientation.getEndAfterPadding() - this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.getDecoratedEnd(viewFindViewByPosition);
                            return true;
                        }
                        c2289321EcR.LIZIZ = (this.mPrimaryOrientation.getStartAfterPadding() + this.mPendingScrollPositionOffset) - this.mPrimaryOrientation.getDecoratedStart(viewFindViewByPosition);
                        return true;
                    }
                    if (this.mPrimaryOrientation.getDecoratedMeasurement(viewFindViewByPosition) > this.mPrimaryOrientation.getTotalSpace()) {
                        if (c2289321EcR.LIZJ) {
                            startAfterPadding2 = this.mPrimaryOrientation.getEndAfterPadding();
                        } else {
                            startAfterPadding2 = this.mPrimaryOrientation.getStartAfterPadding();
                        }
                        c2289321EcR.LIZIZ = startAfterPadding2;
                        return true;
                    }
                    int decoratedStart = this.mPrimaryOrientation.getDecoratedStart(viewFindViewByPosition) - this.mPrimaryOrientation.getStartAfterPadding();
                    if (decoratedStart < 0) {
                        c2289321EcR.LIZIZ = -decoratedStart;
                        return true;
                    }
                    int endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding() - this.mPrimaryOrientation.getDecoratedEnd(viewFindViewByPosition);
                    if (endAfterPadding < 0) {
                        c2289321EcR.LIZIZ = endAfterPadding;
                        return true;
                    }
                    c2289321EcR.LIZIZ = Integer.MIN_VALUE;
                    return true;
                }
                int i2 = this.mPendingScrollPosition;
                c2289321EcR.LIZ = i2;
                int i3 = this.mPendingScrollPositionOffset;
                if (i3 == Integer.MIN_VALUE) {
                    if (calculateScrollDirectionForPosition(i2) == 1) {
                        z = true;
                    }
                    c2289321EcR.LIZJ = z;
                    OrientationHelper orientationHelper = c2289321EcR.LJI.mPrimaryOrientation;
                    if (z) {
                        startAfterPadding = orientationHelper.getEndAfterPadding();
                    } else {
                        startAfterPadding = orientationHelper.getStartAfterPadding();
                    }
                    c2289321EcR.LIZIZ = startAfterPadding;
                } else if (c2289321EcR.LIZJ) {
                    c2289321EcR.LIZIZ = c2289321EcR.LJI.mPrimaryOrientation.getEndAfterPadding() - i3;
                } else {
                    c2289321EcR.LIZIZ = c2289321EcR.LJI.mPrimaryOrientation.getStartAfterPadding() + i3;
                }
                c2289321EcR.LIZLLL = true;
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    public int androidx_recyclerview_widget_StaggeredGridLayoutManager__scrollHorizontallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy(i, recycler, state);
    }

    public int androidx_recyclerview_widget_StaggeredGridLayoutManager__scrollVerticallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        handleUpdate(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        handleUpdate(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    private void attachViewToSpans(View view, LayoutParams layoutParams, LayoutState layoutState) {
        if (layoutState.mLayoutDirection == 1) {
            if (layoutParams.mFullSpan) {
                appendViewToAllSpans(view);
                return;
            } else {
                layoutParams.mSpan.LIZ(view);
                return;
            }
        }
        if (layoutParams.mFullSpan) {
            prependViewToAllSpans(view);
        } else {
            layoutParams.mSpan.LJIILJJIL(view);
        }
    }

    private void fixEndGap(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int endAfterPadding;
        int maxEnd = getMaxEnd(Integer.MIN_VALUE);
        if (maxEnd != Integer.MIN_VALUE && (endAfterPadding = this.mPrimaryOrientation.getEndAfterPadding() - maxEnd) > 0) {
            int i = endAfterPadding - (-scrollBy(-endAfterPadding, recycler, state));
            if (z && i > 0) {
                this.mPrimaryOrientation.offsetChildren(i);
            }
        }
    }

    private void fixStartGap(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int startAfterPadding;
        int minStart = getMinStart(UserPublishActiveness.INVALID_VALUE);
        if (minStart != Integer.MAX_VALUE && (startAfterPadding = minStart - this.mPrimaryOrientation.getStartAfterPadding()) > 0) {
            int iScrollBy = startAfterPadding - scrollBy(startAfterPadding, recycler, state);
            if (z && iScrollBy > 0) {
                this.mPrimaryOrientation.offsetChildren(-iScrollBy);
            }
        }
    }

    private int updateSpecWithExtra(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode);
    }

    public int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        prepareLayoutStateForDelta(i, state);
        int iFill = fill(recycler, this.mLayoutState, state);
        if (this.mLayoutState.mAvailable >= iFill) {
            if (i < 0) {
                i = -iFill;
            } else {
                i = iFill;
            }
        }
        this.mPrimaryOrientation.offsetChildren(-i);
        this.mLastLayoutFromEnd = this.mShouldReverseLayout;
        LayoutState layoutState = this.mLayoutState;
        layoutState.mAvailable = 0;
        recycle(recycler, layoutState);
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleUpdate(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.mShouldReverseLayout
            if (r0 == 0) goto L3e
            int r5 = r6.getLastChildPosition()
        L8:
            r4 = 8
            if (r9 != r4) goto L3b
            if (r7 >= r8) goto L37
            int r3 = r8 + 1
        L10:
            r2 = r7
        L11:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r6.mLazySpanLookup
            r0.invalidateAfter(r2)
            r1 = 1
            if (r9 == r1) goto L31
            r0 = 2
            if (r9 == r0) goto L2b
            if (r9 != r4) goto L28
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r6.mLazySpanLookup
            r0.offsetForRemoval(r7, r1)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r6.mLazySpanLookup
            r0.offsetForAddition(r8, r1)
        L28:
            if (r3 > r5) goto L43
            return
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r6.mLazySpanLookup
            r0.offsetForRemoval(r7, r8)
            goto L28
        L31:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r0 = r6.mLazySpanLookup
            r0.offsetForAddition(r7, r8)
            goto L28
        L37:
            int r3 = r7 + 1
            r2 = r8
            goto L11
        L3b:
            int r3 = r7 + r8
            goto L10
        L3e:
            int r5 = r6.getFirstChildPosition()
            goto L8
        L43:
            boolean r0 = r6.mShouldReverseLayout
            if (r0 == 0) goto L51
            int r0 = r6.getFirstChildPosition()
        L4b:
            if (r2 > r0) goto L50
            r6.requestLayout()
        L50:
            return
        L51:
            int r0 = r6.getLastChildPosition()
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(int, int, int):void");
    }

    private void updateRemainingSpans(C2289181EcD c2289181EcD, int i, int i2) {
        int i3;
        int i4 = c2289181EcD.LIZLLL;
        int i5 = Integer.MIN_VALUE;
        if (i == -1) {
            if (!((Boolean) FixStaggeredIndexOutOfBoundsSetting.LIZ.getValue()).booleanValue()) {
                i3 = c2289181EcD.LIZIZ;
                if (i3 == Integer.MIN_VALUE) {
                    c2289181EcD.LIZJ();
                    i3 = c2289181EcD.LIZIZ;
                }
            } else {
                try {
                    i3 = c2289181EcD.LIZIZ;
                    if (i3 == Integer.MIN_VALUE) {
                        c2289181EcD.LIZJ();
                        i3 = c2289181EcD.LIZIZ;
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            i5 = i3;
            if (i5 + i4 <= i2) {
                this.mRemainingSpans.set(c2289181EcD.LJ, false);
                return;
            }
            return;
        }
        int i6 = c2289181EcD.LIZJ;
        if (i6 == Integer.MIN_VALUE) {
            c2289181EcD.LIZIZ();
            i6 = c2289181EcD.LIZJ;
        }
        if (i6 - i4 < i2) {
            return;
        }
        this.mRemainingSpans.set(c2289181EcD.LJ, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i, (this.mSizePerSpan * this.mSpanCount) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i2, (this.mSizePerSpan * this.mSpanCount) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    private void measureChildWithDecorationsAndMargin(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.mFullSpan) {
            if (this.mOrientation == 1) {
                measureChildWithDecorationsAndMargin(view, this.mFullSizeSpec, RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
                return;
            } else {
                measureChildWithDecorationsAndMargin(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.mFullSizeSpec, z);
                return;
            }
        }
        if (this.mOrientation == 1) {
            measureChildWithDecorationsAndMargin(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.mSizePerSpan, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
        } else {
            measureChildWithDecorationsAndMargin(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.getChildMeasureSpec(this.mSizePerSpan, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r12, androidx.recyclerview.widget.RecyclerView.State r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    private int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i;
        int startAfterPadding;
        int maxEnd;
        boolean z;
        C2289181EcD nextSpan;
        int iLJIIJJI;
        int decoratedMeasurement;
        int startAfterPadding2;
        int decoratedMeasurement2;
        boolean zAreAllStartsEqual;
        ?? r4 = 0;
        this.mRemainingSpans.set(0, this.mSpanCount, true);
        if (this.mLayoutState.mInfinite) {
            if (layoutState.mLayoutDirection == 1) {
                i = UserPublishActiveness.INVALID_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
        } else if (layoutState.mLayoutDirection == 1) {
            i = layoutState.mEndLine + layoutState.mAvailable;
        } else {
            i = layoutState.mStartLine - layoutState.mAvailable;
        }
        updateAllRemainingSpans(layoutState.mLayoutDirection, i);
        if (this.mShouldReverseLayout) {
            startAfterPadding = this.mPrimaryOrientation.getEndAfterPadding();
        } else {
            startAfterPadding = this.mPrimaryOrientation.getStartAfterPadding();
        }
        boolean z2 = false;
        while (layoutState.hasMore(state) && (this.mLayoutState.mInfinite || !this.mRemainingSpans.isEmpty())) {
            View next = layoutState.next(recycler);
            LayoutParams layoutParams = (LayoutParams) next.getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition();
            int span = this.mLazySpanLookup.getSpan(viewLayoutPosition);
            if (span == -1) {
                z = true;
                if (layoutParams.mFullSpan) {
                    nextSpan = this.mSpans[r4];
                } else {
                    nextSpan = getNextSpan(layoutState);
                }
                this.mLazySpanLookup.setSpan(viewLayoutPosition, nextSpan);
            } else {
                z = false;
                nextSpan = this.mSpans[span];
            }
            layoutParams.mSpan = nextSpan;
            if (layoutState.mLayoutDirection == 1) {
                addView(next);
            } else {
                addView(next, r4);
            }
            measureChildWithDecorationsAndMargin(next, layoutParams, r4);
            if (layoutState.mLayoutDirection == 1) {
                if (layoutParams.mFullSpan) {
                    decoratedMeasurement = getMaxEnd(startAfterPadding);
                } else {
                    decoratedMeasurement = nextSpan.LJIIIIZZ(startAfterPadding);
                }
                iLJIIJJI = this.mPrimaryOrientation.getDecoratedMeasurement(next) + decoratedMeasurement;
                if (z && layoutParams.mFullSpan) {
                    LazySpanLookup.FullSpanItem fullSpanItemCreateFullSpanItemFromEnd = createFullSpanItemFromEnd(decoratedMeasurement);
                    fullSpanItemCreateFullSpanItemFromEnd.mGapDir = -1;
                    fullSpanItemCreateFullSpanItemFromEnd.mPosition = viewLayoutPosition;
                    this.mLazySpanLookup.addFullSpanItem(fullSpanItemCreateFullSpanItemFromEnd);
                }
            } else {
                if (layoutParams.mFullSpan) {
                    iLJIIJJI = getMinStart(startAfterPadding);
                } else {
                    iLJIIJJI = nextSpan.LJIIJJI(startAfterPadding);
                }
                decoratedMeasurement = iLJIIJJI - this.mPrimaryOrientation.getDecoratedMeasurement(next);
                if (z && layoutParams.mFullSpan) {
                    LazySpanLookup.FullSpanItem fullSpanItemCreateFullSpanItemFromStart = createFullSpanItemFromStart(iLJIIJJI);
                    fullSpanItemCreateFullSpanItemFromStart.mGapDir = 1;
                    fullSpanItemCreateFullSpanItemFromStart.mPosition = viewLayoutPosition;
                    this.mLazySpanLookup.addFullSpanItem(fullSpanItemCreateFullSpanItemFromStart);
                }
            }
            if (layoutParams.mFullSpan && layoutState.mItemDirection == -1) {
                if (z) {
                    this.mLaidOutInvalidFullSpan = true;
                } else {
                    if (layoutState.mLayoutDirection == 1) {
                        zAreAllStartsEqual = areAllEndsEqual();
                    } else {
                        zAreAllStartsEqual = areAllStartsEqual();
                    }
                    if (!zAreAllStartsEqual) {
                        LazySpanLookup.FullSpanItem fullSpanItem = this.mLazySpanLookup.getFullSpanItem(viewLayoutPosition);
                        if (fullSpanItem != null) {
                            fullSpanItem.mHasUnwantedGapAfter = true;
                        }
                        this.mLaidOutInvalidFullSpan = true;
                    }
                }
            }
            attachViewToSpans(next, layoutParams, layoutState);
            if (isLayoutRTL() && this.mOrientation == 1) {
                if (layoutParams.mFullSpan) {
                    decoratedMeasurement2 = this.mSecondaryOrientation.getEndAfterPadding();
                } else {
                    decoratedMeasurement2 = this.mSecondaryOrientation.getEndAfterPadding() - (((this.mSpanCount - 1) - nextSpan.LJ) * this.mSizePerSpan);
                }
                startAfterPadding2 = decoratedMeasurement2 - this.mSecondaryOrientation.getDecoratedMeasurement(next);
            } else {
                if (layoutParams.mFullSpan) {
                    startAfterPadding2 = this.mSecondaryOrientation.getStartAfterPadding();
                } else {
                    startAfterPadding2 = (nextSpan.LJ * this.mSizePerSpan) + this.mSecondaryOrientation.getStartAfterPadding();
                }
                decoratedMeasurement2 = this.mSecondaryOrientation.getDecoratedMeasurement(next) + startAfterPadding2;
            }
            if (this.mOrientation == 1) {
                layoutDecoratedWithMargins(next, startAfterPadding2, decoratedMeasurement, decoratedMeasurement2, iLJIIJJI);
            } else {
                layoutDecoratedWithMargins(next, decoratedMeasurement, startAfterPadding2, iLJIIJJI, decoratedMeasurement2);
            }
            if (layoutParams.mFullSpan) {
                updateAllRemainingSpans(this.mLayoutState.mLayoutDirection, i);
            } else {
                updateRemainingSpans(nextSpan, this.mLayoutState.mLayoutDirection, i);
            }
            recycle(recycler, this.mLayoutState);
            if (this.mLayoutState.mStopInFocusable && next.hasFocusable()) {
                if (layoutParams.mFullSpan) {
                    this.mRemainingSpans.clear();
                } else {
                    this.mRemainingSpans.set(nextSpan.LJ, false);
                }
            }
            r4 = 0;
            z2 = true;
        }
        if (!z2) {
            recycle(recycler, this.mLayoutState);
        }
        if (this.mLayoutState.mLayoutDirection == -1) {
            maxEnd = this.mPrimaryOrientation.getStartAfterPadding() - getMinStart(this.mPrimaryOrientation.getStartAfterPadding());
        } else {
            maxEnd = getMaxEnd(this.mPrimaryOrientation.getEndAfterPadding()) - this.mPrimaryOrientation.getEndAfterPadding();
        }
        if (maxEnd > 0) {
            return Math.min(layoutState.mAvailable, maxEnd);
        }
        return r4;
    }

    public static int androidx_recyclerview_widget_StaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(StaggeredGridLayoutManager staggeredGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return staggeredGridLayoutManager.androidx_recyclerview_widget_StaggeredGridLayoutManager__scrollHorizontallyBy$___twin___(i, recycler, state);
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public static int androidx_recyclerview_widget_StaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(StaggeredGridLayoutManager staggeredGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return staggeredGridLayoutManager.androidx_recyclerview_widget_StaggeredGridLayoutManager__scrollVerticallyBy$___twin___(i, recycler, state);
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        handleUpdate(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        handleUpdate(i, i2, 4);
    }

    private void measureChildWithDecorationsAndMargin(View view, int i, int i2, boolean z) {
        boolean zShouldMeasureChild;
        calculateItemDecorationsForChild(view, this.mTmpRect);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.mTmpRect;
        int iUpdateSpecWithExtra = updateSpecWithExtra(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.mTmpRect;
        int iUpdateSpecWithExtra2 = updateSpecWithExtra(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z) {
            zShouldMeasureChild = shouldReMeasureChild(view, iUpdateSpecWithExtra, iUpdateSpecWithExtra2, layoutParams);
        } else {
            zShouldMeasureChild = shouldMeasureChild(view, iUpdateSpecWithExtra, iUpdateSpecWithExtra2, layoutParams);
        }
        if (zShouldMeasureChild) {
            view.measure(iUpdateSpecWithExtra, iUpdateSpecWithExtra2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int i = 1;
        if (this.mOrientation == 0) {
            int spanIndex = layoutParams2.getSpanIndex();
            if (layoutParams2.mFullSpan) {
                i = this.mSpanCount;
            }
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(spanIndex, i, -1, -1, false, false));
            return;
        }
        int spanIndex2 = layoutParams2.getSpanIndex();
        if (layoutParams2.mFullSpan) {
            i = this.mSpanCount;
        }
        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(-1, -1, spanIndex2, i, false, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iLJIIIIZZ;
        int iLJIIJJI;
        if (this.mOrientation != 0) {
            i = i2;
        }
        if (getChildCount() != 0 && i != 0) {
            prepareLayoutStateForDelta(i, state);
            int[] iArr = this.mPrefetchDistances;
            if (iArr == null || iArr.length < this.mSpanCount) {
                this.mPrefetchDistances = new int[this.mSpanCount];
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.mSpanCount; i4++) {
                LayoutState layoutState = this.mLayoutState;
                if (layoutState.mItemDirection == -1) {
                    iLJIIIIZZ = layoutState.mStartLine;
                    iLJIIJJI = this.mSpans[i4].LJIIJJI(iLJIIIIZZ);
                } else {
                    iLJIIIIZZ = this.mSpans[i4].LJIIIIZZ(layoutState.mEndLine);
                    iLJIIJJI = this.mLayoutState.mEndLine;
                }
                int i5 = iLJIIIIZZ - iLJIIJJI;
                if (i5 >= 0) {
                    this.mPrefetchDistances[i3] = i5;
                    i3++;
                }
            }
            Arrays.sort(this.mPrefetchDistances, 0, i3);
            for (int i6 = 0; i6 < i3 && this.mLayoutState.hasMore(state); i6++) {
                layoutPrefetchRegistry.addPosition(this.mLayoutState.mCurrentPosition, this.mPrefetchDistances[i6]);
                LayoutState layoutState2 = this.mLayoutState;
                layoutState2.mCurrentPosition += layoutState2.mItemDirection;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.orientation);
        setSpanCount(properties.LIZ);
        setReverseLayout(properties.reverseLayout);
        this.mLayoutState = new LayoutState();
        createOrientationHelpers();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View viewFindContainingItemView;
        int firstChildPosition;
        boolean z;
        boolean z2;
        int iLJFF;
        int iLJFF2;
        int iLJFF3;
        View viewLJIIIZ;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        boolean z3 = layoutParams.mFullSpan;
        C2289181EcD c2289181EcD = layoutParams.mSpan;
        if (iConvertFocusDirectionToLayoutDirection == 1) {
            firstChildPosition = getLastChildPosition();
        } else {
            firstChildPosition = getFirstChildPosition();
        }
        updateLayoutState(firstChildPosition, state);
        setLayoutStateDirection(iConvertFocusDirectionToLayoutDirection);
        LayoutState layoutState = this.mLayoutState;
        layoutState.mCurrentPosition = layoutState.mItemDirection + firstChildPosition;
        layoutState.mAvailable = (int) (this.mPrimaryOrientation.getTotalSpace() * 0.33333334f);
        LayoutState layoutState2 = this.mLayoutState;
        layoutState2.mStopInFocusable = true;
        layoutState2.mRecycle = false;
        fill(recycler, layoutState2, state);
        this.mLastLayoutFromEnd = this.mShouldReverseLayout;
        if (!z3 && (viewLJIIIZ = c2289181EcD.LJIIIZ(firstChildPosition, iConvertFocusDirectionToLayoutDirection)) != null && viewLJIIIZ != viewFindContainingItemView) {
            return viewLJIIIZ;
        }
        if (preferLastSpan(iConvertFocusDirectionToLayoutDirection)) {
            for (int i2 = this.mSpanCount - 1; i2 >= 0; i2--) {
                View viewLJIIIZ2 = this.mSpans[i2].LJIIIZ(firstChildPosition, iConvertFocusDirectionToLayoutDirection);
                if (viewLJIIIZ2 != null && viewLJIIIZ2 != viewFindContainingItemView) {
                    return viewLJIIIZ2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.mSpanCount; i3++) {
                View viewLJIIIZ3 = this.mSpans[i3].LJIIIZ(firstChildPosition, iConvertFocusDirectionToLayoutDirection);
                if (viewLJIIIZ3 != null && viewLJIIIZ3 != viewFindContainingItemView) {
                    return viewLJIIIZ3;
                }
            }
        }
        boolean z4 = !this.mReverseLayout;
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z4 == z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            if (z2) {
                iLJFF3 = c2289181EcD.LJ();
            } else {
                iLJFF3 = c2289181EcD.LJFF();
            }
            View viewFindViewByPosition = findViewByPosition(iLJFF3);
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (preferLastSpan(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.mSpanCount - 1; i4 >= 0; i4--) {
                if (i4 != c2289181EcD.LJ) {
                    if (z2) {
                        iLJFF2 = this.mSpans[i4].LJ();
                    } else {
                        iLJFF2 = this.mSpans[i4].LJFF();
                    }
                    View viewFindViewByPosition2 = findViewByPosition(iLJFF2);
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.mSpanCount; i5++) {
                if (z2) {
                    iLJFF = this.mSpans[i5].LJ();
                } else {
                    iLJFF = this.mSpans[i5].LJFF();
                }
                View viewFindViewByPosition3 = findViewByPosition(iLJFF);
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }
}
