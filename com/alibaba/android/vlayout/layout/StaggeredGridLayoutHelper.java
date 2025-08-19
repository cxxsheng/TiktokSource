package com.alibaba.android.vlayout.layout;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.Range;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes46.dex */
public class StaggeredGridLayoutHelper extends BaseLayoutHelper {
    public int anchorPosition;
    public final Runnable checkForGapsRunnable;
    public boolean enableClearWhenDataChanged;
    public boolean enableItemChangeClearSpanData;
    public boolean enableOffsetForCacheAdditionShiftOptimize;
    public boolean enableStaggerSingleCardSnapOptimize;
    public boolean enableStaggeredEndAlign;
    public boolean enableStaggeredEndAlignExt;
    public boolean fixEndLinePadding;
    public boolean fixSpanEndCalculate;
    public int mColLength;
    public int mEachGap;
    public int mHGap;
    public int mLastGap;
    public WeakReference<VirtualLayoutManager> mLayoutManager;
    public boolean mLayoutWithAnchor;
    public LazySpanLookup mLazySpanLookup;
    public int mNumLanes;
    public BitSet mRemainingSpans;
    public Span[] mSpans;
    public int mVGap;
    public boolean needCleanSpanCache;
    public List<View> prelayoutViewList;
    public boolean runNewCode;

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onItemsChanged(LayoutManagerHelper layoutManagerHelper) {
    }

    public static class Span {
        public int mCachedEnd;
        public int mCachedStart;
        public int mDeletedSize;
        public int mDynamicOffset;
        public final int mIndex;
        public boolean mIsOffsetCompensating;
        public int mLastEdgeEnd;
        public int mLastEdgeStart;
        public int mRealLastEnd;
        public int mSpanLastCardAnchorOffsetForLayoutStartWhenInEndLine;
        public ArrayList<View> mViews;

        public int getDeletedSize() {
            return this.mDeletedSize;
        }

        public void clear() {
            this.mViews.clear();
            invalidateCache();
            this.mDeletedSize = 0;
        }

        public void invalidateCache() {
            this.mRealLastEnd = this.mCachedEnd;
            this.mCachedStart = Integer.MIN_VALUE;
            this.mCachedEnd = Integer.MIN_VALUE;
            this.mLastEdgeEnd = Integer.MIN_VALUE;
            this.mLastEdgeStart = Integer.MIN_VALUE;
        }

        public int getEndLine(OrientationHelperEx orientationHelperEx) {
            return getEndLine(Integer.MIN_VALUE, orientationHelperEx);
        }

        public RecyclerView.LayoutParams getLayoutParams(View view) {
            return (RecyclerView.LayoutParams) view.getLayoutParams();
        }

        public int getStartLine(OrientationHelperEx orientationHelperEx) {
            return getStartLine(Integer.MIN_VALUE, orientationHelperEx);
        }

        public void setLine(int i) {
            this.mCachedStart = i;
            this.mCachedEnd = i;
            this.mLastEdgeEnd = Integer.MIN_VALUE;
            this.mLastEdgeStart = Integer.MIN_VALUE;
        }

        public void calculateCachedStart(OrientationHelperEx orientationHelperEx) {
            if (this.mViews.size() == 0) {
                this.mCachedStart = Integer.MIN_VALUE;
            } else {
                this.mCachedStart = orientationHelperEx.getDecoratedStart(this.mViews.get(0));
            }
        }

        public boolean findEnd(View view) {
            int size = this.mViews.size();
            if (size <= 0 || this.mViews.get(size - 1) != view) {
                return false;
            }
            return true;
        }

        public boolean findStart(View view) {
            if (this.mViews.size() <= 0 || this.mViews.get(0) != view) {
                return false;
            }
            return true;
        }

        public void onOffset(int i) {
            int i2 = this.mLastEdgeStart;
            if (i2 != Integer.MIN_VALUE) {
                this.mLastEdgeStart = i2 + i;
            }
            int i3 = this.mCachedStart;
            if (i3 != Integer.MIN_VALUE) {
                this.mCachedStart = i3 + i;
            }
            int i4 = this.mLastEdgeEnd;
            if (i4 != Integer.MIN_VALUE) {
                this.mLastEdgeEnd = i4 + i;
            }
            int i5 = this.mCachedEnd;
            if (i5 != Integer.MIN_VALUE) {
                this.mCachedEnd = i5 + i;
            }
        }

        public Span(int i) {
            this.mViews = new ArrayList<>();
            this.mCachedStart = Integer.MIN_VALUE;
            this.mCachedEnd = Integer.MIN_VALUE;
            this.mDeletedSize = 0;
            this.mLastEdgeStart = Integer.MIN_VALUE;
            this.mLastEdgeEnd = Integer.MIN_VALUE;
            this.mSpanLastCardAnchorOffsetForLayoutStartWhenInEndLine = Integer.MIN_VALUE;
            this.mRealLastEnd = Integer.MIN_VALUE;
            this.mDynamicOffset = Integer.MIN_VALUE;
            this.mIsOffsetCompensating = false;
            this.mIndex = i;
        }

        public void calculateCachedEnd(OrientationHelperEx orientationHelperEx) {
            if (this.mViews.size() == 0) {
                this.mCachedEnd = Integer.MIN_VALUE;
            } else {
                this.mCachedEnd = orientationHelperEx.getDecoratedEnd(this.mViews.get(r1.size() - 1));
            }
        }

        public void popEnd(OrientationHelperEx orientationHelperEx) {
            int size = this.mViews.size();
            View viewRemove = this.mViews.remove(size - 1);
            RecyclerView.LayoutParams layoutParams = getLayoutParams(viewRemove);
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.mDeletedSize -= orientationHelperEx.getDecoratedMeasurement(viewRemove);
            }
            if (size == 1) {
                this.mCachedStart = Integer.MIN_VALUE;
            }
            this.mCachedEnd = Integer.MIN_VALUE;
        }

        public void popStart(OrientationHelperEx orientationHelperEx) {
            View viewRemove = this.mViews.remove(0);
            RecyclerView.LayoutParams layoutParams = getLayoutParams(viewRemove);
            if (this.mViews.size() == 0) {
                this.mCachedEnd = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.mDeletedSize -= orientationHelperEx.getDecoratedMeasurement(viewRemove);
            }
            this.mCachedStart = Integer.MIN_VALUE;
        }

        public int getEndLine(int i, OrientationHelperEx orientationHelperEx) {
            int i2 = this.mCachedEnd;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (i != Integer.MIN_VALUE && this.mViews.size() == 0) {
                int i3 = this.mLastEdgeStart;
                if (i3 != Integer.MIN_VALUE) {
                    return i3;
                }
                return i;
            }
            calculateCachedEnd(orientationHelperEx);
            return this.mCachedEnd;
        }

        public int getStartLine(int i, OrientationHelperEx orientationHelperEx) {
            int i2 = this.mCachedStart;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (i != Integer.MIN_VALUE && this.mViews.size() == 0) {
                int i3 = this.mLastEdgeEnd;
                if (i3 != Integer.MIN_VALUE) {
                    return i3;
                }
                return i;
            }
            calculateCachedStart(orientationHelperEx);
            return this.mCachedStart;
        }

        public void appendToSpan(View view, OrientationHelperEx orientationHelperEx) {
            RecyclerView.LayoutParams layoutParams = getLayoutParams(view);
            this.mViews.add(view);
            this.mCachedEnd = Integer.MIN_VALUE;
            if (this.mViews.size() == 1) {
                this.mCachedStart = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.mDeletedSize += orientationHelperEx.getDecoratedMeasurement(view);
            }
        }

        public void prependToSpan(View view, OrientationHelperEx orientationHelperEx) {
            RecyclerView.LayoutParams layoutParams = getLayoutParams(view);
            this.mViews.add(0, view);
            this.mCachedStart = Integer.MIN_VALUE;
            if (this.mViews.size() == 1) {
                this.mCachedEnd = Integer.MIN_VALUE;
            }
            if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                this.mDeletedSize += orientationHelperEx.getDecoratedMeasurement(view);
            }
        }

        public void cacheReferenceLineAndClear(boolean z, int i, OrientationHelperEx orientationHelperEx) {
            int startLine;
            if (z) {
                startLine = getEndLine(orientationHelperEx);
            } else {
                startLine = getStartLine(orientationHelperEx);
            }
            clear();
            if (startLine == Integer.MIN_VALUE) {
                return;
            }
            if (z) {
                orientationHelperEx.getEndAfterPadding();
            } else {
                orientationHelperEx.getStartAfterPadding();
            }
            if (i != Integer.MIN_VALUE) {
                startLine += i;
            }
            this.mCachedEnd = startLine;
            this.mCachedStart = startLine;
            this.mLastEdgeEnd = Integer.MIN_VALUE;
            this.mLastEdgeStart = Integer.MIN_VALUE;
        }

        public boolean isEmpty(int i, int i2, OrientationHelperEx orientationHelperEx) {
            int size = this.mViews.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = this.mViews.get(i3);
                if (orientationHelperEx.getDecoratedStart(view) < i2 && orientationHelperEx.getDecoratedEnd(view) > i) {
                    return false;
                }
            }
            return true;
        }

        public int getNormalizedOffset(int i, int i2, int i3, OrientationHelperEx orientationHelperEx) {
            if (this.mViews.size() == 0) {
                return 0;
            }
            if (i < 0) {
                int endLine = getEndLine(0, orientationHelperEx) - i3;
                if (endLine <= 0) {
                    return 0;
                }
                if ((-i) > endLine) {
                    return -endLine;
                }
                return i;
            }
            int startLine = i2 - getStartLine(0, orientationHelperEx);
            if (startLine <= 0) {
                return 0;
            }
            if (startLine < i) {
                return startLine;
            }
            return i;
        }
    }

    public int getColLength() {
        return this.mColLength;
    }

    public int getHGap() {
        return this.mHGap;
    }

    public int getLane() {
        return this.mNumLanes;
    }

    public int getVGap() {
        return this.mVGap;
    }

    public static class LazySpanLookup {
        public int[] mData;

        public void clear() {
            int[] iArr = this.mData;
            if (iArr != null) {
                Arrays.fill(iArr, Integer.MIN_VALUE);
            }
        }

        public int getSpan(int i) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length && i >= 0) {
                return iArr[i];
            }
            return Integer.MIN_VALUE;
        }

        public int sizeForPosition(int i) {
            int length = this.mData.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        public int invalidateAfter(int i) {
            int[] iArr = this.mData;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            Arrays.fill(iArr, i, iArr.length, Integer.MIN_VALUE);
            return this.mData.length;
        }

        public void ensureSize(int i) {
            int[] iArr = this.mData;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.mData = iArr2;
                Arrays.fill(iArr2, Integer.MIN_VALUE);
            } else {
                if (i < iArr.length) {
                    return;
                }
                int[] iArr3 = new int[sizeForPosition(i)];
                this.mData = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.mData;
                Arrays.fill(iArr4, iArr.length, iArr4.length, Integer.MIN_VALUE);
            }
        }

        public void setSpan(int i, Span span) {
            ensureSize(i);
            this.mData[i] = span.mIndex;
        }

        public void offsetForAddition(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length && i >= 0 && i2 > 0) {
                ensureSize(i2 + i);
                int[] iArr2 = this.mData;
                Arrays.fill(iArr2, i, iArr2.length, Integer.MIN_VALUE);
            }
        }

        public void offsetForCacheAdditionShift(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i <= iArr.length && i >= 0 && i2 > 0) {
                int length = iArr.length;
                int i3 = i2 + i;
                int iMax = Math.max(length, i3);
                ensureSize(iMax);
                if (i < length) {
                    int[] iArr2 = this.mData;
                    System.arraycopy(iArr2, i, iArr2, i3, length - i);
                }
                Arrays.fill(this.mData, i, i3, Integer.MIN_VALUE);
                int[] iArr3 = this.mData;
                if (iMax < iArr3.length) {
                    Arrays.fill(iArr3, iMax, iArr3.length, Integer.MIN_VALUE);
                }
            }
        }

        public void offsetForCacheAdditionShiftV2(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i <= iArr.length && i >= 0 && i2 > 0) {
                int length = iArr.length;
                int i3 = i + i2;
                int iMax = Math.max(length, i3);
                ensureSize(i3);
                if (i < length) {
                    int[] iArr2 = this.mData;
                    System.arraycopy(iArr2, i, iArr2, i3, (length - i) - i2);
                }
                Arrays.fill(this.mData, i, i3, Integer.MIN_VALUE);
                int[] iArr3 = this.mData;
                if (iMax < iArr3.length) {
                    Arrays.fill(iArr3, iMax, iArr3.length, Integer.MIN_VALUE);
                }
            }
        }

        public void offsetForCacheRemovalShift(int i, int i2) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length && i >= 0 && i2 > 0) {
                int iMin = Math.min(i2 + i, iArr.length);
                int i3 = iMin - i;
                int[] iArr2 = this.mData;
                if (iMin < iArr2.length) {
                    System.arraycopy(iArr2, iMin, iArr2, i, iArr2.length - iMin);
                }
                int[] iArr3 = this.mData;
                Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, Integer.MIN_VALUE);
            }
        }

        public void offsetForRemoval(int i, int i2, int i3) {
            int[] iArr = this.mData;
            if (iArr != null && i < iArr.length && i >= 0 && i2 > 0) {
                ensureSize(i2 + i);
                int[] iArr2 = this.mData;
                int i4 = iArr2[i];
                if (i4 == Integer.MIN_VALUE) {
                    Arrays.fill(iArr2, i, iArr2.length, Integer.MIN_VALUE);
                    return;
                }
                int i5 = (i4 + 1) % i3;
                int i6 = i - 1;
                while (true) {
                    if (i6 < 0) {
                        break;
                    }
                    if (this.mData[i6] == i5) {
                        i = i6;
                        break;
                    }
                    i6--;
                }
                int[] iArr3 = this.mData;
                Arrays.fill(iArr3, i, iArr3.length, Integer.MIN_VALUE);
            }
        }
    }

    public StaggeredGridLayoutHelper() {
        this(1, 0);
    }

    /* renamed from: com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType;

        static {
            int[] iArr = new int[LayoutHelper.ItemChangeType.values().length];
            $SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType = iArr;
            try {
                iArr[LayoutHelper.ItemChangeType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType[LayoutHelper.ItemChangeType.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType[LayoutHelper.ItemChangeType.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType[LayoutHelper.ItemChangeType.UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void ensureLanes() {
        Span[] spanArr = this.mSpans;
        if (spanArr == null || spanArr.length != this.mNumLanes || this.mRemainingSpans == null) {
            this.mRemainingSpans = new BitSet(this.mNumLanes);
            this.mSpans = new Span[this.mNumLanes];
            for (int i = 0; i < this.mNumLanes; i++) {
                this.mSpans[i] = new Span(i);
            }
        }
    }

    public void checkForGaps() {
        VirtualLayoutManager virtualLayoutManager;
        int iIntValue;
        int position;
        int decoratedEnd;
        WeakReference<VirtualLayoutManager> weakReference = this.mLayoutManager;
        if (weakReference != null && (virtualLayoutManager = weakReference.get()) != null && virtualLayoutManager.getChildCount() != 0) {
            Range<Integer> range = getRange();
            if (virtualLayoutManager.getReverseLayout()) {
                iIntValue = ((Integer) range.getUpper()).intValue() - 1;
            } else {
                iIntValue = ((Integer) range.getLower()).intValue();
            }
            OrientationHelperEx mainOrientationHelper = virtualLayoutManager.getMainOrientationHelper();
            int childCount = virtualLayoutManager.getChildCount();
            if (virtualLayoutManager.getReverseLayout()) {
                int i = childCount - 1;
                for (int i2 = i; i2 >= 0; i2--) {
                    View childAt = virtualLayoutManager.getChildAt(i2);
                    position = virtualLayoutManager.getPosition(childAt);
                    if (position == iIntValue) {
                        if (i2 == i) {
                            decoratedEnd = mainOrientationHelper.getDecoratedEnd(childAt);
                        } else {
                            View childAt2 = virtualLayoutManager.getChildAt(i2 + 1);
                            decoratedEnd = virtualLayoutManager.getPosition(childAt2) == position + (-1) ? (mainOrientationHelper.getDecoratedStart(childAt2) - virtualLayoutManager.obtainExtraMargin(childAt2, false)) + virtualLayoutManager.obtainExtraMargin(childAt, true) : mainOrientationHelper.getDecoratedEnd(childAt);
                        }
                    }
                }
                return;
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt3 = virtualLayoutManager.getChildAt(i3);
                position = virtualLayoutManager.getPosition(childAt3);
                if (position == iIntValue) {
                    if (i3 == 0) {
                        decoratedEnd = getMinStart(mainOrientationHelper.getStartAfterPadding(), mainOrientationHelper);
                    } else {
                        View childAt4 = virtualLayoutManager.getChildAt(i3 - 1);
                        decoratedEnd = (mainOrientationHelper.getDecoratedEnd(childAt4) + virtualLayoutManager.obtainExtraMargin(childAt4, true, false)) - virtualLayoutManager.obtainExtraMargin(childAt3, false, false);
                        if (decoratedEnd != mainOrientationHelper.getDecoratedStart(childAt3)) {
                            int position2 = virtualLayoutManager.getPosition(childAt4);
                            int i4 = iIntValue - 1;
                            if (position2 != i4) {
                                LayoutHelper layoutHelperFindLayoutHelperByPosition = virtualLayoutManager.findLayoutHelperByPosition(i4);
                                if (layoutHelperFindLayoutHelperByPosition != null && (layoutHelperFindLayoutHelperByPosition instanceof StickyLayoutHelper) && layoutHelperFindLayoutHelperByPosition.getFixedView() != null) {
                                    decoratedEnd += layoutHelperFindLayoutHelperByPosition.getFixedView().getMeasuredHeight();
                                }
                            } else {
                                virtualLayoutManager.findLayoutHelperByPosition(position2).getRange();
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
            return;
            if (position != Integer.MIN_VALUE && hasGapsToFix(virtualLayoutManager, position, decoratedEnd) != null) {
                Span[] spanArr = this.mSpans;
                if (spanArr != null) {
                    int length = spanArr.length;
                    for (int i5 = 0; i5 < length; i5++) {
                        this.mSpans[i5].clear();
                    }
                }
                virtualLayoutManager.requestSimpleAnimationsInNextLayout();
                virtualLayoutManager.requestLayout();
            }
        }
    }

    public void setHGap(int i) {
        this.mHGap = i;
    }

    public void setVGap(int i) {
        this.mVGap = i;
    }

    public StaggeredGridLayoutHelper(int i) {
        this(i, 0);
    }

    public int getSpanIndex(int i) {
        return this.mLazySpanLookup.getSpan(i);
    }

    public void setGap(int i) {
        setHGap(i);
        setVGap(i);
    }

    public void setLane(int i) {
        this.mNumLanes = i;
        ensureLanes();
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void onClear(LayoutManagerHelper layoutManagerHelper) {
        super.onClear(layoutManagerHelper);
        this.mLazySpanLookup.clear();
        this.mSpans = null;
        this.mLayoutManager = null;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.mLazySpanLookup.mData = bundle.getIntArray("StaggeredGridLayoutHelper_LazySpanLookup");
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onSaveState(Bundle bundle) {
        super.onSaveState(bundle);
        bundle.putIntArray("StaggeredGridLayoutHelper_LazySpanLookup", this.mLazySpanLookup.mData);
    }

    private int getMaxEnd(int i, OrientationHelperEx orientationHelperEx) {
        int endLine = this.mSpans[0].getEndLine(i, orientationHelperEx);
        for (int i2 = 1; i2 < this.mNumLanes; i2++) {
            int endLine2 = this.mSpans[i2].getEndLine(i, orientationHelperEx);
            if (endLine2 > endLine) {
                endLine = endLine2;
            }
        }
        return endLine;
    }

    private int getMaxStart(int i, OrientationHelperEx orientationHelperEx) {
        int startLine = this.mSpans[0].getStartLine(i, orientationHelperEx);
        for (int i2 = 1; i2 < this.mNumLanes; i2++) {
            int startLine2 = this.mSpans[i2].getStartLine(i, orientationHelperEx);
            if (startLine2 > startLine) {
                startLine = startLine2;
            }
        }
        return startLine;
    }

    private int getMinEnd(int i, OrientationHelperEx orientationHelperEx) {
        int endLine = this.mSpans[0].getEndLine(i, orientationHelperEx);
        for (int i2 = 1; i2 < this.mNumLanes; i2++) {
            int endLine2 = this.mSpans[i2].getEndLine(i, orientationHelperEx);
            if (endLine2 < endLine) {
                endLine = endLine2;
            }
        }
        return endLine;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onOffsetChildrenHorizontal(int i, LayoutManagerHelper layoutManagerHelper) {
        Span[] spanArr;
        super.onOffsetChildrenHorizontal(i, layoutManagerHelper);
        if (layoutManagerHelper.getOrientation() == 0 && (spanArr = this.mSpans) != null) {
            int length = spanArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.mSpans[i2].onOffset(i);
            }
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onOffsetChildrenVertical(int i, LayoutManagerHelper layoutManagerHelper) {
        Span[] spanArr;
        super.onOffsetChildrenVertical(i, layoutManagerHelper);
        if (layoutManagerHelper.getOrientation() == 1 && (spanArr = this.mSpans) != null) {
            int length = spanArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.mSpans[i2].onOffset(i);
            }
        }
    }

    public StaggeredGridLayoutHelper(int i, int i2) {
        this.mLazySpanLookup = new LazySpanLookup();
        this.prelayoutViewList = new ArrayList();
        this.mLayoutManager = null;
        this.enableClearWhenDataChanged = false;
        this.enableItemChangeClearSpanData = false;
        this.enableStaggeredEndAlign = false;
        this.enableStaggerSingleCardSnapOptimize = false;
        this.enableStaggeredEndAlignExt = false;
        this.enableOffsetForCacheAdditionShiftOptimize = false;
        this.checkForGapsRunnable = new Runnable() { // from class: com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StaggeredGridLayoutHelper.this.checkForGaps();
            }
        };
        this.fixSpanEndCalculate = false;
        this.runNewCode = false;
        this.fixEndLinePadding = false;
        this.needCleanSpanCache = false;
        setLane(i);
        setGap(i2);
    }

    private int getMinStart(int i, OrientationHelperEx orientationHelperEx) {
        int startLine;
        int startLine2 = this.mSpans[0].getStartLine(i, orientationHelperEx);
        for (int i2 = 1; i2 < this.mNumLanes; i2++) {
            if (this.mSpans[i2].mViews.size() != 0 && (startLine = this.mSpans[i2].getStartLine(i, orientationHelperEx)) < startLine2) {
                startLine2 = startLine;
            }
        }
        return startLine2;
    }

    private Span getNextSpan(int i, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutManagerHelper layoutManagerHelper) {
        return getNextSpan(i, layoutStateWrapper, layoutManagerHelper, 0);
    }

    private void updateAllRemainingSpans(int i, int i2, OrientationHelperEx orientationHelperEx) {
        for (int i3 = 0; i3 < this.mNumLanes; i3++) {
            if (!this.mSpans[i3].mViews.isEmpty()) {
                updateRemainingSpans(this.mSpans[i3], i, i2, orientationHelperEx);
            }
        }
    }

    private boolean checkSpanForGap(Span span, VirtualLayoutManager virtualLayoutManager, int i) {
        boolean z;
        boolean z2;
        OrientationHelperEx mainOrientationHelper = virtualLayoutManager.getMainOrientationHelper();
        if (virtualLayoutManager.getReverseLayout()) {
            if (virtualLayoutManager.getOrientation() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (span.getEndLine(mainOrientationHelper) + computeEndSpace(virtualLayoutManager, z2, true, virtualLayoutManager.isEnableMarginOverLap()) < i) {
                return true;
            }
        } else {
            if (virtualLayoutManager.getOrientation() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (span.getStartLine(mainOrientationHelper) - computeStartSpace(virtualLayoutManager, z, true, virtualLayoutManager.isEnableMarginOverLap()) > i) {
                return true;
            }
        }
        return false;
    }

    private void recycleFromEnd(RecyclerView.Recycler recycler, int i, LayoutManagerHelper layoutManagerHelper) {
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        for (int childCount = layoutManagerHelper.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = layoutManagerHelper.getChildAt(childCount);
            if (childAt != null && mainOrientationHelper.getDecoratedStart(childAt) > i) {
                Span spanFindSpan = findSpan(((RecyclerView.LayoutParams) childAt.getLayoutParams()).getViewPosition(), childAt, false);
                if (spanFindSpan != null) {
                    spanFindSpan.popEnd(mainOrientationHelper);
                    layoutManagerHelper.removeChildView(childAt);
                    recycler.recycleView(childAt);
                }
            } else {
                return;
            }
        }
    }

    private void recycleFromStart(RecyclerView.Recycler recycler, int i, LayoutManagerHelper layoutManagerHelper) {
        View childAt;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        boolean z = true;
        while (layoutManagerHelper.getChildCount() > 0 && z && (childAt = layoutManagerHelper.getChildAt(0)) != null && mainOrientationHelper.getDecoratedEnd(childAt) < i) {
            Span spanFindSpan = findSpan(((RecyclerView.LayoutParams) childAt.getLayoutParams()).getViewPosition(), childAt, true);
            if (spanFindSpan != null) {
                spanFindSpan.popStart(mainOrientationHelper);
                layoutManagerHelper.removeChildView(childAt);
                recycler.recycleView(childAt);
            } else {
                z = false;
            }
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRefreshLayout(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
        Span[] spanArr;
        super.onRefreshLayout(state, anchorInfoWrapper, layoutManagerHelper);
        ensureLanes();
        if (isOutOfRange(anchorInfoWrapper.position) && (spanArr = this.mSpans) != null) {
            int length = spanArr.length;
            for (int i = 0; i < length; i++) {
                this.mSpans[i].clear();
            }
        }
    }

    private Span findSpan(int i, View view, boolean z) {
        int span = this.mLazySpanLookup.getSpan(i);
        Span[] spanArr = this.mSpans;
        if (spanArr == null) {
            return null;
        }
        if (span >= 0 && span < spanArr.length) {
            Span span2 = spanArr[span];
            if (z) {
                if (span2.findStart(view)) {
                    return span2;
                }
            } else if (span2.findEnd(view)) {
                return span2;
            }
        }
        int i2 = 0;
        while (true) {
            Span[] spanArr2 = this.mSpans;
            if (i2 >= spanArr2.length) {
                return null;
            }
            if (i2 != span) {
                Span span3 = spanArr2[i2];
                if (z) {
                    if (span3.findStart(view)) {
                        return span3;
                    }
                } else if (span3.findEnd(view)) {
                    return span3;
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getDefaultNewViewLine(int r7, int r8, com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.Span r9) {
        /*
            r6 = this;
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 != r5) goto L5
            return r7
        L5:
            int r4 = r9.mRealLastEnd
            int r0 = r9.mIndex
            r3 = 1
            int r2 = r0 + 1
            int r0 = r6.mNumLanes
            int r2 = r2 % r0
            if (r2 < 0) goto L27
            com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$Span[] r1 = r6.mSpans
            int r0 = r1.length
            if (r2 >= r0) goto L27
            r2 = r1[r2]
            if (r2 == 0) goto L28
            int r0 = r2.mRealLastEnd
        L1c:
            int r1 = r9.mDynamicOffset
            if (r4 == r5) goto L24
            if (r0 == r5) goto L24
            int r1 = r0 - r4
        L24:
            if (r1 != r5) goto L2b
            return r7
        L27:
            r2 = 0
        L28:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L1c
        L2b:
            if (r2 == 0) goto L36
            int r0 = -r1
            r2.mDynamicOffset = r0
            r2.mIsOffsetCompensating = r3
            r9.mDynamicOffset = r1
            r9.mIsOffsetCompensating = r3
        L36:
            if (r1 > 0) goto L40
            if (r1 >= 0) goto L41
            if (r2 == 0) goto L41
            int r0 = r2.mSpanLastCardAnchorOffsetForLayoutStartWhenInEndLine
            if (r7 != r0) goto L41
        L40:
            int r7 = r7 - r1
        L41:
            r9.mSpanLastCardAnchorOffsetForLayoutStartWhenInEndLine = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.getDefaultNewViewLine(int, int, com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$Span):int");
    }

    private View hasGapsToFix(VirtualLayoutManager virtualLayoutManager, int i, int i2) {
        View view;
        if (virtualLayoutManager.findViewByPosition(i) == null) {
            return null;
        }
        new BitSet(this.mNumLanes).set(0, this.mNumLanes, true);
        Span[] spanArr = this.mSpans;
        if (spanArr != null) {
            int length = spanArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                Span span = this.mSpans[i3];
                if (span.mViews.size() != 0 && checkSpanForGap(span, virtualLayoutManager, i2)) {
                    if (virtualLayoutManager.getReverseLayout()) {
                        ArrayList<View> arrayList = span.mViews;
                        view = arrayList.get(arrayList.size() - 1);
                    } else {
                        view = span.mViews.get(0);
                    }
                    return view;
                }
            }
        }
        return null;
    }

    private void recycleForPreLayout(RecyclerView.Recycler recycler, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutManagerHelper layoutManagerHelper) {
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        for (int size = this.prelayoutViewList.size() - 1; size >= 0; size--) {
            View view = this.prelayoutViewList.get(size);
            if (view != null && mainOrientationHelper.getDecoratedStart(view) > mainOrientationHelper.getEndAfterPadding()) {
                Span spanFindSpan = findSpan(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewPosition(), view, false);
                if (spanFindSpan != null) {
                    spanFindSpan.popEnd(mainOrientationHelper);
                }
                layoutManagerHelper.removeChildView(view);
                recycler.recycleView(view);
            } else {
                Span spanFindSpan2 = findSpan(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewPosition(), view, false);
                if (spanFindSpan2 != null) {
                    spanFindSpan2.popEnd(mainOrientationHelper);
                }
                layoutManagerHelper.removeChildView(view);
                recycler.recycleView(view);
                return;
            }
        }
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        int contentHeight;
        int verticalPadding;
        int i;
        super.beforeLayout(recycler, state, layoutManagerHelper);
        if (layoutManagerHelper.getOrientation() == 1) {
            contentHeight = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingLeft()) - layoutManagerHelper.getPaddingRight()) - getHorizontalMargin();
            verticalPadding = getHorizontalPadding();
        } else {
            contentHeight = ((layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingTop()) - layoutManagerHelper.getPaddingBottom()) - getVerticalMargin();
            verticalPadding = getVerticalPadding();
        }
        int i2 = contentHeight - verticalPadding;
        int i3 = this.mHGap;
        int i4 = this.mNumLanes;
        int i5 = (int) (((i2 - (i3 * (i4 - 1))) / i4) + 0.5d);
        this.mColLength = i5;
        int i6 = i2 - (i5 * i4);
        if (i4 <= 1) {
            this.mLastGap = 0;
            this.mEachGap = 0;
        } else if (i4 == 2) {
            this.mEachGap = i6;
            this.mLastGap = i6;
        } else {
            if (layoutManagerHelper.getOrientation() == 1) {
                i = this.mHGap;
            } else {
                i = this.mVGap;
            }
            this.mLastGap = i;
            this.mEachGap = i;
        }
        WeakReference<VirtualLayoutManager> weakReference = this.mLayoutManager;
        if ((weakReference == null || weakReference.get() == null || this.mLayoutManager.get() != layoutManagerHelper) && (layoutManagerHelper instanceof VirtualLayoutManager)) {
            this.mLayoutManager = new WeakReference<>(layoutManagerHelper);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void checkAnchorInfo(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
        int i;
        int iMin;
        boolean z;
        super.checkAnchorInfo(state, anchorInfoWrapper, layoutManagerHelper);
        ensureLanes();
        Range<Integer> range = getRange();
        View viewFindViewByPosition = layoutManagerHelper.findViewByPosition(anchorInfoWrapper.position);
        int i2 = 0;
        if (layoutManagerHelper.getOrientation() == 1) {
            i = this.mVGap;
        } else {
            i = this.mHGap;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        if (viewFindViewByPosition == null) {
            Span[] spanArr = this.mSpans;
            if (spanArr != null) {
                int length = spanArr.length;
                while (i2 < length) {
                    this.mSpans[i2].clear();
                    i2++;
                }
                return;
            }
            return;
        }
        int i3 = Integer.MIN_VALUE;
        if (anchorInfoWrapper.layoutFromEnd) {
            iMin = Integer.MIN_VALUE;
        } else {
            iMin = UserPublishActiveness.INVALID_VALUE;
        }
        Span[] spanArr2 = this.mSpans;
        if (spanArr2 != null) {
            int length2 = spanArr2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                Span span = this.mSpans[i4];
                if (!span.mViews.isEmpty()) {
                    if (anchorInfoWrapper.layoutFromEnd) {
                        ArrayList<View> arrayList = span.mViews;
                        iMin = Math.max(iMin, layoutManagerHelper.getPosition(arrayList.get(arrayList.size() - 1)));
                    } else {
                        iMin = Math.min(iMin, layoutManagerHelper.getPosition(span.mViews.get(0)));
                    }
                }
            }
        }
        if (!isOutOfRange(iMin)) {
            if (iMin == ((Integer) range.getLower()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            View viewFindViewByPosition2 = layoutManagerHelper.findViewByPosition(iMin);
            if (viewFindViewByPosition2 != null) {
                if (anchorInfoWrapper.layoutFromEnd) {
                    anchorInfoWrapper.position = iMin;
                    int decoratedEnd = mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition);
                    int i5 = anchorInfoWrapper.coordinate;
                    if (decoratedEnd < i5) {
                        int i6 = i5 - decoratedEnd;
                        if (z) {
                            i = 0;
                        }
                        i3 = i6 + i;
                        anchorInfoWrapper.coordinate = mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition2) + i3;
                    } else {
                        if (z) {
                            i = 0;
                        }
                        anchorInfoWrapper.coordinate = mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition2) + i;
                        i3 = i;
                    }
                } else {
                    anchorInfoWrapper.position = iMin;
                    int decoratedStart = mainOrientationHelper.getDecoratedStart(viewFindViewByPosition);
                    VirtualLayoutManager virtualLayoutManager = this.mLayoutManager.get();
                    if (ExposeLinearLayoutManagerEx.setFix2 && virtualLayoutManager != null && virtualLayoutManager.mCurrentPendingScrollPosition != -1) {
                        anchorInfoWrapper.coordinate = mainOrientationHelper.getDecoratedStart(viewFindViewByPosition2) + i + (((ExposeLinearLayoutManagerEx) virtualLayoutManager).mPendingScrollPositionOffset - decoratedStart);
                        this.needCleanSpanCache = true;
                    } else {
                        int i7 = anchorInfoWrapper.coordinate;
                        if (decoratedStart > i7) {
                            int i8 = i7 - decoratedStart;
                            if (z) {
                                i = 0;
                            }
                            i3 = i8 - i;
                            anchorInfoWrapper.coordinate = mainOrientationHelper.getDecoratedStart(viewFindViewByPosition2) + i3;
                        } else {
                            if (z) {
                                i = 0;
                            }
                            i3 = -i;
                            anchorInfoWrapper.coordinate = mainOrientationHelper.getDecoratedStart(viewFindViewByPosition2) + i3;
                        }
                    }
                }
            }
        } else {
            this.anchorPosition = anchorInfoWrapper.position;
            this.mLayoutWithAnchor = true;
        }
        Span[] spanArr3 = this.mSpans;
        if (spanArr3 != null) {
            int length3 = spanArr3.length;
            while (i2 < length3) {
                this.mSpans[i2].cacheReferenceLineAndClear(layoutManagerHelper.getReverseLayout() ^ anchorInfoWrapper.layoutFromEnd, i3, mainOrientationHelper);
                i2++;
            }
        }
    }

    private void updateRemainingSpans(Span span, int i, int i2, OrientationHelperEx orientationHelperEx) {
        int deletedSize = span.getDeletedSize();
        if (i == -1) {
            if (span.getStartLine(orientationHelperEx) + deletedSize < i2) {
                this.mRemainingSpans.set(span.mIndex, false);
            }
        } else {
            if (span.getEndLine(orientationHelperEx) - deletedSize <= i2) {
                return;
            }
            this.mRemainingSpans.set(span.mIndex, false);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onScrollStateChanged(int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        if (i2 <= ((Integer) getRange().getUpper()).intValue() && i3 >= ((Integer) getRange().getLower()).intValue() && i == 0) {
            checkForGaps();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.Span getNextSpan(int r9, com.alibaba.android.vlayout.VirtualLayoutManager.LayoutStateWrapper r10, com.alibaba.android.vlayout.LayoutManagerHelper r11, int r12) {
        /*
            r8 = this;
            com.alibaba.android.vlayout.OrientationHelperEx r5 = r11.getMainOrientationHelper()
            int r0 = r11.getOrientation()
            r4 = -1
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L3b
            int r0 = r10.getLayoutDirection()
            if (r0 != r4) goto L39
            r1 = 1
        L14:
            boolean r0 = r11.getReverseLayout()
            if (r1 == r0) goto L62
        L1a:
            int r0 = r8.mNumLanes
            int r3 = r0 + (-1)
            r7 = -1
        L1f:
            int r0 = r10.getLayoutDirection()
            r6 = 0
            if (r0 != r2) goto L67
            r2 = 2147483647(0x7fffffff, float:NaN)
        L29:
            if (r3 == r4) goto L66
            com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$Span[] r0 = r8.mSpans
            r1 = r0[r3]
            int r0 = r1.getEndLine(r9, r5)
            if (r0 >= r2) goto L37
            r6 = r1
            r2 = r0
        L37:
            int r3 = r3 + r7
            goto L29
        L39:
            r1 = 0
            goto L14
        L3b:
            int r0 = r10.getLayoutDirection()
            if (r0 != r4) goto L5d
            r1 = 1
        L42:
            boolean r0 = r11.getReverseLayout()
            if (r1 != r0) goto L5b
            r1 = 1
        L49:
            boolean r0 = r11.isDoLayoutRTL()
            if (r1 != r0) goto L59
            r1 = 1
        L50:
            boolean r0 = r8.enableStaggerSingleCardSnapOptimize
            if (r0 == 0) goto L5f
            if (r1 == 0) goto L62
            if (r12 == r2) goto L62
            goto L1a
        L59:
            r1 = 0
            goto L50
        L5b:
            r1 = 0
            goto L49
        L5d:
            r1 = 0
            goto L42
        L5f:
            if (r1 == 0) goto L62
            goto L1a
        L62:
            int r4 = r8.mNumLanes
            r7 = 1
            goto L1f
        L66:
            return r6
        L67:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
        L69:
            if (r3 == r4) goto L79
            com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$Span[] r0 = r8.mSpans
            r1 = r0[r3]
            int r0 = r1.getStartLine(r9, r5)
            if (r0 <= r2) goto L77
            r6 = r1
            r2 = r0
        L77:
            int r3 = r3 + r7
            goto L69
        L79:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.getNextSpan(int, com.alibaba.android.vlayout.VirtualLayoutManager$LayoutStateWrapper, com.alibaba.android.vlayout.LayoutManagerHelper, int):com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper$Span");
    }

    @Override // com.alibaba.android.vlayout.layout.MarginLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public int computeAlignOffset(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        boolean z3;
        if (layoutManagerHelper.getOrientation() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View viewFindViewByPosition = layoutManagerHelper.findViewByPosition(((Integer) getRange().getLower()).intValue() + i);
        if (viewFindViewByPosition == null) {
            return 0;
        }
        ensureLanes();
        if (z3) {
            if (z) {
                if (i == getItemCount() - 1) {
                    return this.mMarginBottom + this.mPaddingBottom + (getMaxEnd(mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition), mainOrientationHelper) - mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition));
                }
                if (!z2) {
                    return getMinEnd(mainOrientationHelper.getDecoratedStart(viewFindViewByPosition), mainOrientationHelper) - mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition);
                }
            } else {
                if (i == 0) {
                    return ((-this.mMarginTop) - this.mPaddingTop) - (mainOrientationHelper.getDecoratedStart(viewFindViewByPosition) - getMinStart(mainOrientationHelper.getDecoratedStart(viewFindViewByPosition), mainOrientationHelper));
                }
                if (!z2) {
                    return getMaxStart(mainOrientationHelper.getDecoratedEnd(viewFindViewByPosition), mainOrientationHelper) - mainOrientationHelper.getDecoratedStart(viewFindViewByPosition);
                }
            }
        }
        return 0;
    }

    private void recycle(RecyclerView.Recycler recycler, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, Span span, int i, LayoutManagerHelper layoutManagerHelper) {
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        if (layoutStateWrapper.getLayoutDirection() == -1) {
            recycleFromEnd(recycler, Math.max(i, getMaxStart(span.getStartLine(mainOrientationHelper), mainOrientationHelper)) + (mainOrientationHelper.getEnd() - mainOrientationHelper.getStartAfterPadding()), layoutManagerHelper);
        } else {
            recycleFromStart(recycler, Math.min(i, getMinEnd(span.getEndLine(mainOrientationHelper), mainOrientationHelper)) - (mainOrientationHelper.getEnd() - mainOrientationHelper.getStartAfterPadding()), layoutManagerHelper);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public boolean isRecyclable(int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper, boolean z) {
        View viewFindViewByPosition;
        boolean zIsRecyclable = super.isRecyclable(i, i2, i3, layoutManagerHelper, z);
        if (zIsRecyclable && (viewFindViewByPosition = layoutManagerHelper.findViewByPosition(i)) != null) {
            OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
            int viewPosition = ((RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams()).getViewPosition();
            if (layoutManagerHelper.getReverseLayout()) {
                if (z) {
                    Span spanFindSpan = findSpan(viewPosition, viewFindViewByPosition, true);
                    if (spanFindSpan != null) {
                        spanFindSpan.popEnd(mainOrientationHelper);
                    }
                } else {
                    Span spanFindSpan2 = findSpan(viewPosition, viewFindViewByPosition, false);
                    if (spanFindSpan2 != null) {
                        spanFindSpan2.popStart(mainOrientationHelper);
                        return zIsRecyclable;
                    }
                }
            } else if (z) {
                Span spanFindSpan3 = findSpan(viewPosition, viewFindViewByPosition, true);
                if (spanFindSpan3 != null) {
                    spanFindSpan3.popStart(mainOrientationHelper);
                    return zIsRecyclable;
                }
            } else {
                Span spanFindSpan4 = findSpan(viewPosition, viewFindViewByPosition, false);
                if (spanFindSpan4 != null) {
                    spanFindSpan4.popEnd(mainOrientationHelper);
                    return zIsRecyclable;
                }
            }
        }
        return zIsRecyclable;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onItemsChanged(LayoutManagerHelper layoutManagerHelper, int i, int i2, LayoutHelper.ItemChangeType itemChangeType, boolean z) {
        Span span;
        super.onItemsChanged(layoutManagerHelper, i, i2, itemChangeType, z);
        if (this.enableItemChangeClearSpanData) {
            int i3 = AnonymousClass2.$SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType[itemChangeType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    if (z) {
                        this.mLazySpanLookup.offsetForCacheRemovalShift(i, i2);
                        return;
                    }
                    int iIntValue = (((Integer) this.mRange.getUpper()).intValue() - this.mNumLanes) + 1;
                    for (int i4 = i; i4 < i + i2; i4++) {
                        if (i4 >= iIntValue) {
                            int spanIndex = getSpanIndex(i4);
                            if (spanIndex == Integer.MIN_VALUE) {
                                return;
                            }
                            Span[] spanArr = this.mSpans;
                            Span span2 = spanArr[spanIndex];
                            if (span2 != null && span2.mIsOffsetCompensating) {
                                span2.mIsOffsetCompensating = false;
                                span2.mDynamicOffset = Integer.MIN_VALUE;
                            }
                            int i5 = (spanIndex + 1) % this.mNumLanes;
                            if (i5 < spanArr.length && (span = spanArr[i5]) != null && span.mIsOffsetCompensating) {
                                span.mIsOffsetCompensating = false;
                                span.mDynamicOffset = Integer.MIN_VALUE;
                            }
                        }
                    }
                    this.mLazySpanLookup.offsetForRemoval(i, i2, this.mNumLanes);
                    return;
                }
                return;
            }
            if (z) {
                if (this.enableOffsetForCacheAdditionShiftOptimize) {
                    this.mLazySpanLookup.offsetForCacheAdditionShiftV2(i, i2);
                    return;
                } else {
                    this.mLazySpanLookup.offsetForCacheAdditionShift(i, i2);
                    return;
                }
            }
            this.mLazySpanLookup.offsetForAddition(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0234  */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layoutViews(androidx.recyclerview.widget.RecyclerView.Recycler r36, androidx.recyclerview.widget.RecyclerView.State r37, com.alibaba.android.vlayout.VirtualLayoutManager.LayoutStateWrapper r38, com.alibaba.android.vlayout.layout.LayoutChunkResult r39, com.alibaba.android.vlayout.LayoutManagerHelper r40) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper.layoutViews(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, com.alibaba.android.vlayout.VirtualLayoutManager$LayoutStateWrapper, com.alibaba.android.vlayout.layout.LayoutChunkResult, com.alibaba.android.vlayout.LayoutManagerHelper):void");
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void afterLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        super.afterLayout(recycler, state, i, i2, i3, layoutManagerHelper);
        this.mLayoutWithAnchor = false;
        if (i <= ((Integer) getRange().getUpper()).intValue() && i2 >= ((Integer) getRange().getLower()).intValue() && !state.isPreLayout() && layoutManagerHelper.getChildCount() > 0) {
            ViewCompat.postOnAnimation(layoutManagerHelper.getChildAt(0), this.checkForGapsRunnable);
        }
    }
}
