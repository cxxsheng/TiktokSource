package com.alibaba.android.vlayout;

import android.content.Context;
import android.graphics.Rect;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.extend.LayoutManagerCanScrollListener;
import com.alibaba.android.vlayout.extend.PerformanceMonitor;
import com.alibaba.android.vlayout.extend.ViewLifeCycleHelper;
import com.alibaba.android.vlayout.extend.ViewLifeCycleListener;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCardEx;
import com.alibaba.android.vlayout.layout.BaseLayoutHelper;
import com.alibaba.android.vlayout.layout.DefaultLayoutHelper;
import com.alibaba.android.vlayout.layout.FixAreaAdjuster;
import com.alibaba.android.vlayout.layout.FixAreaLayoutHelper;
import com.alibaba.android.vlayout.layout.LayoutChunkResult;
import com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class VirtualLayoutManager extends ExposeLinearLayoutManagerEx implements LayoutManagerHelper {
    public static LayoutHelper DEFAULT_LAYOUT_HELPER = new DefaultLayoutHelper();
    public static boolean sDebuggable;
    public LayoutManagerCanScrollListener layoutManagerCanScrollListener;
    public boolean mCanScrollHorizontally;
    public boolean mCanScrollVertically;
    public Rect mDecorInsets;
    public LayoutHelper mDefaultLayoutHelper;
    public boolean mEnableMarginOverlapping;
    public FixAreaAdjuster mFixAreaAdjustor;
    public LayoutHelperFinder mHelperFinder;
    public ArrayList<ILayoutChildrenChangeListener> mLayoutChildrenChangeListeners;
    public BaseLayoutHelper.LayoutViewBindListener mLayoutViewBindListener;
    public LayoutViewFactory mLayoutViewFatory;
    public int mMaxMeasureSize;
    public int mMeasuredFullSpace;
    public int mNested;
    public boolean mNestedScrolling;
    public boolean mNoScrolling;
    public OrientationHelperEx mOrientationHelper;
    public PerformanceMonitor mPerformanceMonitor;
    public Comparator<Pair<Range<Integer>, Integer>> mRangeComparator;
    public List<Pair<Range<Integer>, Integer>> mRangeLengths;
    public RecyclerView mRecyclerView;
    public OrientationHelperEx mSecondaryOrientationHelper;
    public boolean mSpaceMeasured;
    public boolean mSpaceMeasuring;
    public AnchorInfoWrapper mTempAnchorInfoWrapper;
    public LayoutStateWrapper mTempLayoutStateWrapper;
    public ViewLifeCycleHelper mViewLifeCycleHelper;
    public HashMap<Integer, LayoutHelper> newHelpersSet;
    public HashMap<Integer, LayoutHelper> oldHelpersSet;

    public static class AnchorInfoWrapper {
        public int coordinate;
        public boolean layoutFromEnd;
        public int position;
    }

    public interface CacheViewHolder {
        boolean needCached();
    }

    public interface ILayoutChildrenChangeListener {
        boolean isShouldInterceptHeightSpec(View view);

        void measureChildAfter(View view, int i, int i2, int i3);

        int measureChildBefore(int i, View view, int i2, LinearLayoutManager linearLayoutManager);

        void onLayoutChildrenChanged(LinearLayoutManager linearLayoutManager);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public static class LayoutStateWrapper {
        public ExposeLinearLayoutManagerEx.LayoutState mLayoutState;

        public LayoutStateWrapper() {
        }

        public int getAvailable() {
            return this.mLayoutState.mAvailable;
        }

        public int getCurrentPosition() {
            return this.mLayoutState.mCurrentPosition;
        }

        public int getExtra() {
            return this.mLayoutState.mExtra;
        }

        public int getItemDirection() {
            return this.mLayoutState.mItemDirection;
        }

        public int getLayoutDirection() {
            return this.mLayoutState.mLayoutDirection;
        }

        public int getOffset() {
            return this.mLayoutState.mOffset;
        }

        public int getRemainingSpace() {
            return this.mLayoutState.mRemainingSpace;
        }

        public int getScrollingOffset() {
            return this.mLayoutState.mScrollingOffset;
        }

        public boolean isPreLayout() {
            return this.mLayoutState.mIsPreLayout;
        }

        public boolean isRecycle() {
            return this.mLayoutState.mRecycle;
        }

        public boolean isRefreshLayout() {
            return this.mLayoutState.mOnRefresLayout;
        }

        public boolean hasScrapList() {
            if (this.mLayoutState.mScrapList != null) {
                return true;
            }
            return false;
        }

        public void skipCurrentPosition() {
            ExposeLinearLayoutManagerEx.LayoutState layoutState = this.mLayoutState;
            layoutState.mCurrentPosition += layoutState.mItemDirection;
        }

        public LayoutStateWrapper(ExposeLinearLayoutManagerEx.LayoutState layoutState) {
            this.mLayoutState = layoutState;
        }

        public boolean hasMore(RecyclerView.State state) {
            return this.mLayoutState.hasMore(state);
        }

        public View next(RecyclerView.Recycler recycler) {
            return this.mLayoutState.next(recycler);
        }

        public View retrieve(RecyclerView.Recycler recycler, int i) {
            ExposeLinearLayoutManagerEx.LayoutState layoutState = this.mLayoutState;
            int i2 = layoutState.mCurrentPosition;
            layoutState.mCurrentPosition = i;
            View next = next(recycler);
            this.mLayoutState.mCurrentPosition = i2;
            return next;
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public OrientationHelperEx getMainOrientationHelper() {
        return this.mOrientationHelper;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public OrientationHelperEx getSecondaryOrientationHelper() {
        return this.mSecondaryOrientationHelper;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, com.alibaba.android.vlayout.LayoutManagerHelper
    public boolean isEnableMarginOverLap() {
        return this.mEnableMarginOverlapping;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public int getContentHeight() {
        return super.getHeight();
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public int getContentWidth() {
        return super.getWidth();
    }

    public List<LayoutHelper> getLayoutHelpers() {
        return this.mHelperFinder.getLayoutHelpers();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public int getOrientation() {
        return super.getOrientation();
    }

    public int getVirtualLayoutDirection() {
        return ((ExposeLinearLayoutManagerEx) this).mLayoutState.mLayoutDirection;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public boolean isDoLayoutRTL() {
        return isLayoutRTL();
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        public float mAspectRatio;
        public int mOriginHeight;
        public int mOriginMarginBottom;
        public int mOriginMarginTop;
        public int mOriginWidth;
        public int zIndex;

        public void restoreOriginHeight() {
            int i = this.mOriginHeight;
            if (i != Integer.MIN_VALUE) {
                ((ViewGroup.MarginLayoutParams) this).height = i;
            }
        }

        public void restoreOriginMarginBottom() {
            int i = this.mOriginMarginBottom;
            if (i != Integer.MIN_VALUE) {
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = i;
                this.mOriginMarginBottom = Integer.MIN_VALUE;
            }
        }

        public void restoreOriginMarginTop() {
            int i = this.mOriginMarginTop;
            if (i != Integer.MIN_VALUE) {
                ((ViewGroup.MarginLayoutParams) this).topMargin = i;
                this.mOriginMarginTop = Integer.MIN_VALUE;
            }
        }

        public void restoreOriginWidth() {
            int i = this.mOriginWidth;
            if (i != Integer.MIN_VALUE) {
                ((ViewGroup.MarginLayoutParams) this).width = i;
            }
        }

        public void storeOriginHeight() {
            if (this.mOriginHeight == Integer.MIN_VALUE) {
                this.mOriginHeight = ((ViewGroup.MarginLayoutParams) this).height;
            }
        }

        public void storeOriginMarginBottom() {
            if (this.mOriginMarginBottom == Integer.MIN_VALUE) {
                this.mOriginMarginBottom = ((ViewGroup.MarginLayoutParams) this).bottomMargin;
            }
        }

        public void storeOriginMarginTop() {
            if (this.mOriginMarginTop == Integer.MIN_VALUE) {
                this.mOriginMarginTop = ((ViewGroup.MarginLayoutParams) this).topMargin;
            }
        }

        public void storeOriginWidth() {
            if (this.mOriginWidth == Integer.MIN_VALUE) {
                this.mOriginWidth = ((ViewGroup.MarginLayoutParams) this).width;
            }
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mAspectRatio = Float.NaN;
            this.mOriginWidth = Integer.MIN_VALUE;
            this.mOriginHeight = Integer.MIN_VALUE;
            this.mOriginMarginTop = Integer.MIN_VALUE;
            this.mOriginMarginBottom = Integer.MIN_VALUE;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.mAspectRatio = Float.NaN;
            this.mOriginWidth = Integer.MIN_VALUE;
            this.mOriginHeight = Integer.MIN_VALUE;
            this.mOriginMarginTop = Integer.MIN_VALUE;
            this.mOriginMarginBottom = Integer.MIN_VALUE;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mAspectRatio = Float.NaN;
            this.mOriginWidth = Integer.MIN_VALUE;
            this.mOriginHeight = Integer.MIN_VALUE;
            this.mOriginMarginTop = Integer.MIN_VALUE;
            this.mOriginMarginBottom = Integer.MIN_VALUE;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mAspectRatio = Float.NaN;
            this.mOriginWidth = Integer.MIN_VALUE;
            this.mOriginHeight = Integer.MIN_VALUE;
            this.mOriginMarginTop = Integer.MIN_VALUE;
            this.mOriginMarginBottom = Integer.MIN_VALUE;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mAspectRatio = Float.NaN;
            this.mOriginWidth = Integer.MIN_VALUE;
            this.mOriginHeight = Integer.MIN_VALUE;
            this.mOriginMarginTop = Integer.MIN_VALUE;
            this.mOriginMarginBottom = Integer.MIN_VALUE;
        }
    }

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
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
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        boolean z;
        LayoutManagerCanScrollListener layoutManagerCanScrollListener = this.layoutManagerCanScrollListener;
        if (layoutManagerCanScrollListener != null && !layoutManagerCanScrollListener.canScrollHorizontally()) {
            z = false;
        } else {
            z = true;
        }
        if (!this.mCanScrollHorizontally || this.mNoScrolling || !z) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        boolean z;
        LayoutManagerCanScrollListener layoutManagerCanScrollListener = this.layoutManagerCanScrollListener;
        if (layoutManagerCanScrollListener != null && !layoutManagerCanScrollListener.canScrollVertically()) {
            z = false;
        } else {
            z = true;
        }
        if (!this.mCanScrollVertically || this.mNoScrolling || !z) {
            return false;
        }
        return true;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public final View generateLayoutView() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return null;
        }
        View viewGenerateLayoutView = this.mLayoutViewFatory.generateLayoutView(recyclerView.getContext());
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ExposeLinearLayoutManagerEx.attachViewHolder(layoutParams, new LayoutViewHolder(viewGenerateLayoutView));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGenerateLayoutView, layoutParams);
        return viewGenerateLayoutView;
    }

    public List<View> getFixedViews() {
        if (this.mRecyclerView == null) {
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            View fixedView = it.next().getFixedView();
            if (fixedView != null) {
                linkedList.add(fixedView);
            }
        }
        return linkedList;
    }

    public void runAdjustLayout() throws Exception {
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        LayoutHelper layoutHelper = this.mHelperFinder.getLayoutHelper(iFindFirstVisibleItemPosition);
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        LayoutHelper layoutHelper2 = this.mHelperFinder.getLayoutHelper(iFindLastVisibleItemPosition);
        List<LayoutHelper> layoutHelpers = this.mHelperFinder.getLayoutHelpers();
        int iIndexOf = layoutHelpers.indexOf(layoutHelper2);
        for (int iIndexOf2 = layoutHelpers.indexOf(layoutHelper); iIndexOf2 <= iIndexOf; iIndexOf2++) {
            try {
                layoutHelpers.get(iIndexOf2).adjustLayout(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, this);
            } catch (Exception e) {
                if (sDebuggable) {
                    throw e;
                }
            }
        }
    }

    public int getOffsetToStart() {
        int iIntValue = -1;
        if (getChildCount() == 0) {
            return -1;
        }
        View childAt = getChildAt(0);
        if (childAt == null) {
            return -1;
        }
        int position = getPosition(childAt);
        int iFindRangeLength = findRangeLength(Range.create(Integer.valueOf(position), Integer.valueOf(position)));
        if (iFindRangeLength >= 0 && iFindRangeLength < this.mRangeLengths.size()) {
            iIntValue = -this.mOrientationHelper.getDecoratedStart(childAt);
            for (int i = 0; i < iFindRangeLength; i++) {
                Pair<Range<Integer>, Integer> pair = this.mRangeLengths.get(i);
                if (pair != null) {
                    iIntValue += ((Integer) pair.second).intValue();
                }
            }
        }
        return iIntValue;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void validateChildOrderExpose() {
        boolean z = true;
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int decoratedStart = this.mOrientationHelper.getDecoratedStart(getChildAt(0));
        if (this.mShouldReverseLayoutExpose) {
            for (int i = 1; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                int position2 = getPosition(childAt);
                if (skipValidateOrder(position2)) {
                    return;
                }
                int decoratedStart2 = this.mOrientationHelper.getDecoratedStart(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("detected invalid position. loc invalid? ");
                    if (decoratedStart2 >= decoratedStart) {
                        z = false;
                    }
                    sb.append(z);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                if (skipValidateOrder(position2)) {
                    return;
                }
                if (decoratedStart2 > decoratedStart) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i2 = 1; i2 < getChildCount(); i2++) {
            View childAt2 = getChildAt(i2);
            int position3 = getPosition(childAt2);
            if (skipValidateOrder(position3)) {
                return;
            }
            int decoratedStart3 = this.mOrientationHelper.getDecoratedStart(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("detected invalid position. loc invalid? ");
                if (decoratedStart3 >= decoratedStart) {
                    z = false;
                }
                sb2.append(z);
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
            if (decoratedStart3 < decoratedStart) {
                logChildren();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public static class LayoutViewHolder extends RecyclerView.ViewHolder {
        public LayoutViewHolder(View view) {
            super(view);
        }
    }

    public static void enableDebugging(boolean z) {
        sDebuggable = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, com.alibaba.android.vlayout.LayoutManagerHelper
    public void hideView(View view) {
        super.hideView(view);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void removeChildView(View view) {
        removeView(view);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }

    public void setCanScrollHorizontally(boolean z) {
        this.mCanScrollHorizontally = z;
    }

    public void setCanScrollVertically(boolean z) {
        this.mCanScrollVertically = z;
    }

    public void setEnableMarginOverlapping(boolean z) {
        this.mEnableMarginOverlapping = z;
    }

    public void setLayoutManagerCanScrollListener(LayoutManagerCanScrollListener layoutManagerCanScrollListener) {
        this.layoutManagerCanScrollListener = layoutManagerCanScrollListener;
    }

    public void setPerformanceMonitor(PerformanceMonitor performanceMonitor) {
        this.mPerformanceMonitor = performanceMonitor;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, com.alibaba.android.vlayout.LayoutManagerHelper
    public void showView(View view) {
        super.showView(view);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addFixedView(View view) {
        addOffFlowView(view, false);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public LayoutHelper findLayoutHelperByPosition(int i) {
        return this.mHelperFinder.getLayoutHelper(i);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    public void setNestedScrolling(boolean z) {
        setNestedScrolling(z, -1);
    }

    public void unregisterLayoutChildrenChangeListener(ILayoutChildrenChangeListener iLayoutChildrenChangeListener) {
        ArrayList<ILayoutChildrenChangeListener> arrayList = this.mLayoutChildrenChangeListeners;
        if (arrayList != null) {
            arrayList.remove(iLayoutChildrenChangeListener);
        }
    }

    public VirtualLayoutManager(Context context) {
        this(context, 1);
    }

    private void setDefaultLayoutHelper(LayoutHelper layoutHelper) {
        if (layoutHelper != null) {
            this.mDefaultLayoutHelper = layoutHelper;
            return;
        }
        throw new IllegalArgumentException("layoutHelper should not be null");
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public RecyclerView.ViewHolder getChildViewHolder(View view) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getChildViewHolder(view);
        }
        return null;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public boolean isViewHolderUpdated(View view) {
        RecyclerView.ViewHolder childViewHolder = getChildViewHolder(view);
        if (childViewHolder != null && !ExposeLinearLayoutManagerEx.isViewHolderUpdated(childViewHolder)) {
            return false;
        }
        return true;
    }

    public void registerLayoutChildrenChangeListener(ILayoutChildrenChangeListener iLayoutChildrenChangeListener) {
        ArrayList<ILayoutChildrenChangeListener> arrayList = this.mLayoutChildrenChangeListeners;
        if (arrayList != null && !arrayList.contains(iLayoutChildrenChangeListener)) {
            this.mLayoutChildrenChangeListeners.add(iLayoutChildrenChangeListener);
        }
    }

    public void setLayoutViewFactory(LayoutViewFactory layoutViewFactory) {
        if (layoutViewFactory != null) {
            this.mLayoutViewFatory = layoutViewFactory;
            return;
        }
        throw new IllegalArgumentException("factory should not be null");
    }

    public void setNoScrolling(boolean z) {
        this.mNoScrolling = z;
        this.mSpaceMeasured = false;
        this.mMeasuredFullSpace = 0;
        this.mSpaceMeasuring = false;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i) {
        this.mOrientationHelper = OrientationHelperEx.createOrientationHelper(this, i);
        super.setOrientation(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setReverseLayout(boolean z) {
        if (!z) {
            super.setReverseLayout(false);
            return;
        }
        throw new UnsupportedOperationException("VirtualLayoutManager does not support reverse layout in current version.");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (!z) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("VirtualLayoutManager does not support stack from end.");
    }

    private ILayoutChildrenChangeListener findInterceptListener(View view) {
        ArrayList<ILayoutChildrenChangeListener> arrayList = this.mLayoutChildrenChangeListeners;
        if (arrayList != null) {
            Iterator<ILayoutChildrenChangeListener> it = arrayList.iterator();
            while (it.hasNext()) {
                ILayoutChildrenChangeListener next = it.next();
                if (next.isShouldInterceptHeightSpec(view)) {
                    return next;
                }
            }
            return null;
        }
        return null;
    }

    private View tryGetRenderingItemViewFromLayoutDirection(ExposeLinearLayoutManagerEx.LayoutState layoutState) {
        View itemView;
        GraduallyRenderCard graduallyRenderCardFindGraduallyRenderCardFromScreen = findGraduallyRenderCardFromScreen(layoutState.mLayoutDirection);
        if ((graduallyRenderCardFindGraduallyRenderCardFromScreen instanceof View) && (itemView = GraduallyRenderCardEx.getItemView(graduallyRenderCardFindGraduallyRenderCardFromScreen)) != null && getPosition(itemView) + layoutState.mItemDirection == layoutState.mCurrentPosition) {
            return itemView;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().onOffsetChildrenHorizontal(i, this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().onItemsChanged(this);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void recycleView(View view) {
        ViewParent parent;
        RecyclerView recyclerView;
        if (this.mRecyclerView != null && (parent = view.getParent()) != null && parent == (recyclerView = this.mRecyclerView)) {
            this.mRecyclerView.getRecycledViewPool().putRecycledView(recyclerView.getChildViewHolder(view));
        }
    }

    public void setViewLifeCycleListener(ViewLifeCycleListener viewLifeCycleListener) {
        if (viewLifeCycleListener != null) {
            this.mViewLifeCycleHelper = new ViewLifeCycleHelper(this, viewLifeCycleListener);
            return;
        }
        throw new IllegalArgumentException("ViewLifeCycleListener should not be null!");
    }

    public boolean skipValidateOrder(int i) {
        LayoutHelper layoutHelper;
        LayoutHelperFinder layoutHelperFinder = this.mHelperFinder;
        if (layoutHelperFinder == null) {
            layoutHelper = null;
        } else {
            layoutHelper = layoutHelperFinder.getLayoutHelper(i);
        }
        if (layoutHelper instanceof StaggeredGridLayoutHelper) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(childAt);
            if ((childViewHolder instanceof CacheViewHolder) && ((CacheViewHolder) childViewHolder).needCached()) {
                ExposeLinearLayoutManagerEx.ViewHolderWrapper.setFlags(childViewHolder, 0, 6);
            }
            GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard = GraduallyRenderCardEx.tryGetGraduallyRenderCard(childAt);
            if (graduallyRenderCardTryGetGraduallyRenderCard != null) {
                graduallyRenderCardTryGetGraduallyRenderCard.detachAndScrapAttachedViews();
            }
        }
        super.detachAndScrapAttachedViews(recycler);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        View viewFindViewByPosition = super.findViewByPosition(i);
        if (viewFindViewByPosition != null && getPosition(viewFindViewByPosition) == i) {
            return viewFindViewByPosition;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && getPosition(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            return new LayoutParams((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().onOffsetChildrenVertical(i, this);
        }
        ViewLifeCycleHelper viewLifeCycleHelper = this.mViewLifeCycleHelper;
        if (viewLifeCycleHelper != null) {
            viewLifeCycleHelper.checkViewStatusInScreen();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(i, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, this);
        }
    }

    public void setHelperFinder(LayoutHelperFinder layoutHelperFinder) {
        if (layoutHelperFinder != null) {
            LinkedList linkedList = new LinkedList();
            LayoutHelperFinder layoutHelperFinder2 = this.mHelperFinder;
            if (layoutHelperFinder2 != null) {
                Iterator<LayoutHelper> it = layoutHelperFinder2.getLayoutHelpers().iterator();
                while (it.hasNext()) {
                    linkedList.add(it.next());
                }
            }
            this.mHelperFinder = layoutHelperFinder;
            if (linkedList.size() > 0) {
                this.mHelperFinder.setLayouts(linkedList);
            }
            this.mSpaceMeasured = false;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("finder is null");
    }

    private int findRangeLength(Range<Integer> range) {
        int size = this.mRangeLengths.size();
        if (size == 0) {
            return -1;
        }
        int i = size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) / 2;
            Range<T> range2 = (Range) this.mRangeLengths.get(i3).first;
            if (range2 == 0) {
                break;
            }
            if (!range2.contains((Range<T>) range.getLower()) && !range2.contains((Range<T>) range.getUpper()) && !range.contains(range2)) {
                if (((Integer) range2.getLower()).intValue() > ((Integer) range.getUpper()).intValue()) {
                    i = i3 - 1;
                } else if (((Integer) range2.getUpper()).intValue() < ((Integer) range.getLower()).intValue()) {
                    i2 = i3 + 1;
                }
            } else {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public GraduallyRenderCard findGraduallyRenderCardFromScreen(int i) {
        int childCount = getChildCount();
        if (i == 1) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard = GraduallyRenderCardEx.tryGetGraduallyRenderCard(getChildAt(i2));
                if (graduallyRenderCardTryGetGraduallyRenderCard != null && GraduallyRenderCardEx.rendering(graduallyRenderCardTryGetGraduallyRenderCard) && graduallyRenderCardTryGetGraduallyRenderCard.getGraduallyLayoutDirection() == i) {
                    return graduallyRenderCardTryGetGraduallyRenderCard;
                }
            }
            return null;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard2 = GraduallyRenderCardEx.tryGetGraduallyRenderCard(getChildAt(i3));
            if (graduallyRenderCardTryGetGraduallyRenderCard2 != null && GraduallyRenderCardEx.rendering(graduallyRenderCardTryGetGraduallyRenderCard2) && graduallyRenderCardTryGetGraduallyRenderCard2.getGraduallyLayoutDirection() == i) {
                return graduallyRenderCardTryGetGraduallyRenderCard2;
            }
        }
        return null;
    }

    public void setLayoutHelpers(List<LayoutHelper> list) {
        BaseLayoutHelper.LayoutViewBindListener layoutViewBindListener;
        for (LayoutHelper layoutHelper : this.mHelperFinder.getLayoutHelpers()) {
            this.oldHelpersSet.put(Integer.valueOf(System.identityHashCode(layoutHelper)), layoutHelper);
        }
        if (list != null) {
            int itemCount = 0;
            for (LayoutHelper layoutHelper2 : list) {
                if (layoutHelper2 instanceof FixAreaLayoutHelper) {
                    ((FixAreaLayoutHelper) layoutHelper2).setAdjuster(this.mFixAreaAdjustor);
                }
                if ((layoutHelper2 instanceof BaseLayoutHelper) && (layoutViewBindListener = this.mLayoutViewBindListener) != null) {
                    ((BaseLayoutHelper) layoutHelper2).setLayoutViewBindListener(layoutViewBindListener);
                }
                if (layoutHelper2.getItemCount() > 0) {
                    layoutHelper2.setRange(itemCount, (layoutHelper2.getItemCount() + itemCount) - 1);
                } else {
                    layoutHelper2.setRange(-1, -1);
                }
                itemCount += layoutHelper2.getItemCount();
            }
        }
        this.mHelperFinder.setLayouts(list);
        for (LayoutHelper layoutHelper3 : this.mHelperFinder.getLayoutHelpers()) {
            this.newHelpersSet.put(Integer.valueOf(System.identityHashCode(layoutHelper3)), layoutHelper3);
        }
        Iterator<Map.Entry<Integer, LayoutHelper>> it = this.oldHelpersSet.entrySet().iterator();
        while (it.hasNext()) {
            Integer key = it.next().getKey();
            if (this.newHelpersSet.containsKey(key)) {
                this.newHelpersSet.remove(key);
                it.remove();
            }
        }
        Iterator<LayoutHelper> it2 = this.oldHelpersSet.values().iterator();
        while (it2.hasNext()) {
            it2.next().clear(this);
        }
        if (!this.oldHelpersSet.isEmpty() || !this.newHelpersSet.isEmpty()) {
            this.mSpaceMeasured = false;
        }
        this.oldHelpersSet.clear();
        this.newHelpersSet.clear();
        requestLayout();
    }

    public static class InflateLayoutParams extends LayoutParams {
        public InflateLayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addChildView(View view, int i) {
        super.addView(view, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void moveView(int i, int i2) {
        super.moveView(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        super.scrollToPositionWithOffset(i, i2);
    }

    public VirtualLayoutManager(Context context, int i) {
        this(context, i, false);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addOffFlowView(View view, boolean z) {
        showView(view);
        addHiddenView(view, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new InflateLayoutParams(context, attributeSet);
    }

    public int obtainExtraMargin(View view, boolean z) {
        return obtainExtraMargin(view, z, true);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addBackgroundView(View view, boolean z) {
        int i;
        showView(view);
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        addView(view, i);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addChildView(LayoutStateWrapper layoutStateWrapper, View view) {
        int i;
        if (layoutStateWrapper.getItemDirection() == 1) {
            i = -1;
        } else {
            i = 0;
        }
        addChildView(layoutStateWrapper, view, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapView(View view, RecyclerView.Recycler recycler) {
        GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard = GraduallyRenderCardEx.tryGetGraduallyRenderCard(view);
        if (graduallyRenderCardTryGetGraduallyRenderCard != null) {
            graduallyRenderCardTryGetGraduallyRenderCard.detachAndScrapAttachedViews();
        }
        super.detachAndScrapView(view, recycler);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public boolean hasMore(ExposeLinearLayoutManagerEx.LayoutState layoutState, RecyclerView.State state) {
        if (tryGetRenderingItemViewFromLayoutDirection(layoutState) != null) {
            return true;
        }
        return layoutState.hasMore(state);
    }

    public void setNestedScrolling(boolean z, int i) {
        this.mNestedScrolling = z;
        this.mSpaceMeasured = false;
        this.mSpaceMeasuring = false;
        this.mMeasuredFullSpace = 0;
    }

    private void runPreLayout(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mNested == 0) {
            Iterator<LayoutHelper> it = this.mHelperFinder.reverse().iterator();
            while (it.hasNext()) {
                it.next().beforeLayout(recycler, state, this);
            }
        }
        this.mNested++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapViewAt(int i, RecyclerView.Recycler recycler) {
        View childAt = getChildAt(i);
        RecyclerView.ViewHolder childViewHolder = getChildViewHolder(childAt);
        if ((childViewHolder instanceof CacheViewHolder) && ((CacheViewHolder) childViewHolder).needCached()) {
            ExposeLinearLayoutManagerEx.ViewHolderWrapper.setFlags(childViewHolder, 0, 4);
        }
        GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard = GraduallyRenderCardEx.tryGetGraduallyRenderCard(childAt);
        if (graduallyRenderCardTryGetGraduallyRenderCard != null) {
            graduallyRenderCardTryGetGraduallyRenderCard.detachAndScrapAttachedViews();
        }
        super.detachAndScrapViewAt(i, recycler);
    }

    public LayoutHelper findNeighbourNonfixLayoutHelper(LayoutHelper layoutHelper, boolean z) {
        List<LayoutHelper> layoutHelpers;
        int iIndexOf;
        int i;
        LayoutHelper layoutHelper2;
        if (layoutHelper == null || (iIndexOf = (layoutHelpers = this.mHelperFinder.getLayoutHelpers()).indexOf(layoutHelper)) == -1) {
            return null;
        }
        if (z) {
            i = iIndexOf - 1;
        } else {
            i = iIndexOf + 1;
        }
        if (i < 0 || i >= layoutHelpers.size() || (layoutHelper2 = layoutHelpers.get(i)) == null || layoutHelper2.isFixLayout()) {
            return null;
        }
        return layoutHelper2;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().clear(this);
        }
        this.mRecyclerView = null;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void onAnchorReady(RecyclerView.State state, ExposeLinearLayoutManagerEx.AnchorInfo anchorInfo) {
        super.onAnchorReady(state, anchorInfo);
        boolean z = true;
        do {
            AnchorInfoWrapper anchorInfoWrapper = this.mTempAnchorInfoWrapper;
            int i = anchorInfo.mPosition;
            anchorInfoWrapper.position = i;
            anchorInfoWrapper.coordinate = anchorInfo.mCoordinate;
            anchorInfoWrapper.layoutFromEnd = anchorInfo.mLayoutFromEnd;
            LayoutHelper layoutHelper = this.mHelperFinder.getLayoutHelper(i);
            if (layoutHelper != null) {
                layoutHelper.checkAnchorInfo(state, this.mTempAnchorInfoWrapper, this);
            }
            AnchorInfoWrapper anchorInfoWrapper2 = this.mTempAnchorInfoWrapper;
            int i2 = anchorInfoWrapper2.position;
            if (i2 == anchorInfo.mPosition) {
                z = false;
            } else {
                anchorInfo.mPosition = i2;
            }
            anchorInfo.mCoordinate = anchorInfoWrapper2.coordinate;
            anchorInfoWrapper2.position = -1;
        } while (z);
        AnchorInfoWrapper anchorInfoWrapper3 = this.mTempAnchorInfoWrapper;
        anchorInfoWrapper3.position = anchorInfo.mPosition;
        anchorInfoWrapper3.coordinate = anchorInfo.mCoordinate;
        Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
        while (it.hasNext()) {
            it.next().onRefreshLayout(state, this.mTempAnchorInfoWrapper, this);
        }
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws Exception {
        Trace.beginSection("VLM onLayoutChildren");
        if (this.mNoScrolling && state.didStructureChange()) {
            this.mSpaceMeasured = false;
            this.mSpaceMeasuring = true;
        }
        runPreLayout(recycler, state);
        try {
            try {
                super.onLayoutChildren(recycler, state);
                runPostLayout(recycler, state, UserPublishActiveness.INVALID_VALUE);
                ArrayList<ILayoutChildrenChangeListener> arrayList = this.mLayoutChildrenChangeListeners;
                if (arrayList != null) {
                    Iterator<ILayoutChildrenChangeListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onLayoutChildrenChanged(this);
                    }
                }
                if ((this.mNestedScrolling || this.mNoScrolling) && this.mSpaceMeasuring) {
                    this.mSpaceMeasured = true;
                    View childAt = getChildAt(getChildCount() - 1);
                    if (childAt != null) {
                        this.mMeasuredFullSpace = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin + computeAlignOffset(childAt, true, false);
                        RecyclerView recyclerView = this.mRecyclerView;
                        if (recyclerView != null && this.mNestedScrolling) {
                            Object parent = recyclerView.getParent();
                            if (parent instanceof View) {
                                this.mMeasuredFullSpace = Math.min(this.mMeasuredFullSpace, ((View) parent).getMeasuredHeight());
                            }
                        }
                    } else {
                        this.mSpaceMeasuring = false;
                    }
                    this.mSpaceMeasuring = false;
                    if (this.mRecyclerView != null && getItemCount() > 0) {
                        TimonTransmit.android_view_View_post(this.mRecyclerView, new Runnable() { // from class: com.alibaba.android.vlayout.VirtualLayoutManager.2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                RecyclerView recyclerView2 = VirtualLayoutManager.this.mRecyclerView;
                                if (recyclerView2 != null) {
                                    recyclerView2.requestLayout();
                                }
                            }
                        });
                    }
                }
                Trace.endSection();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw e;
            }
        } catch (Throwable th) {
            runPostLayout(recycler, state, UserPublishActiveness.INVALID_VALUE);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public void measureChild(View view, int i, int i2) {
        measureChildWithDecorations(view, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public void measureChildWithMargins(View view, int i, int i2) {
        measureChildWithDecorationsAndMargin(view, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        super.smoothScrollToPosition(recyclerView, state, i);
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public int getChildMeasureSpec(int i, int i2, boolean z) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(i, 0, i2, z);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int computeAlignOffset(View view, boolean z, boolean z2) {
        return computeAlignOffset(getPosition(view), z, z2);
    }

    public int obtainExtraMargin(View view, boolean z, boolean z2) {
        if (view != null) {
            return computeAlignOffset(view, z, z2);
        }
        return 0;
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void addChildView(LayoutStateWrapper layoutStateWrapper, View view, int i) {
        showView(view);
        if (!layoutStateWrapper.hasScrapList()) {
            addView(view, i);
        } else {
            addDisappearingView(view, i);
        }
    }

    private boolean isInRange(LayoutHelper layoutHelper, int i, int i2) {
        int iIntValue = ((Integer) layoutHelper.mRange.getLower()).intValue();
        int i3 = (i2 + i) - 1;
        if (i <= ((Integer) layoutHelper.mRange.getUpper()).intValue() && i3 >= iIntValue) {
            return true;
        }
        return false;
    }

    private void runPostLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i) throws Exception {
        int i2 = this.mNested - 1;
        this.mNested = i2;
        if (i2 <= 0) {
            this.mNested = 0;
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
            Iterator<LayoutHelper> it = this.mHelperFinder.getLayoutHelpers().iterator();
            while (it.hasNext()) {
                try {
                    it.next().afterLayout(recycler, state, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, i, this);
                } catch (Exception e) {
                    if (sDebuggable) {
                        throw e;
                    }
                }
            }
            ViewLifeCycleHelper viewLifeCycleHelper = this.mViewLifeCycleHelper;
            if (viewLifeCycleHelper != null) {
                viewLifeCycleHelper.checkViewStatusInScreen();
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
        if ((View.MeasureSpec.getSize(i) - i2) - i3 < 0) {
            return View.MeasureSpec.makeMeasureSpec(0, mode);
        }
        return View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int computeAlignOffset(int i, boolean z, boolean z2) {
        LayoutHelper layoutHelper;
        if (i != -1 && (layoutHelper = this.mHelperFinder.getLayoutHelper(i)) != null) {
            return layoutHelper.computeAlignOffset(i - ((Integer) layoutHelper.getRange().getLower()).intValue(), z, z2, this);
        }
        return 0;
    }

    public VirtualLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.mMaxMeasureSize = -1;
        this.mLayoutChildrenChangeListeners = new ArrayList<>();
        this.mRangeComparator = new Comparator<Pair<Range<Integer>, Integer>>() { // from class: com.alibaba.android.vlayout.VirtualLayoutManager.1
            @Override // java.util.Comparator
            public int compare(Pair<Range<Integer>, Integer> pair, Pair<Range<Integer>, Integer> pair2) {
                if (pair == null) {
                    if (pair2 == null) {
                        return 0;
                    }
                    return -1;
                }
                if (pair2 == null) {
                    return 1;
                }
                return ((Integer) ((Range) pair.first).getLower()).intValue() - ((Integer) ((Range) pair2.first).getLower()).intValue();
            }
        };
        this.mFixAreaAdjustor = FixAreaAdjuster.mDefaultAdjuster;
        this.newHelpersSet = new HashMap<>();
        this.oldHelpersSet = new HashMap<>();
        this.mTempAnchorInfoWrapper = new AnchorInfoWrapper();
        this.mNested = 0;
        this.mTempLayoutStateWrapper = new LayoutStateWrapper();
        this.mRangeLengths = new ArrayList();
        this.mDefaultLayoutHelper = DEFAULT_LAYOUT_HELPER;
        this.mLayoutViewFatory = new LayoutViewFactory() { // from class: com.alibaba.android.vlayout.VirtualLayoutManager.3
            @Override // com.alibaba.android.vlayout.LayoutViewFactory
            public View generateLayoutView(Context context2) {
                return new LayoutView(context2);
            }
        };
        this.mDecorInsets = new Rect();
        this.mSpaceMeasured = false;
        this.mMeasuredFullSpace = 0;
        this.mSpaceMeasuring = false;
        this.mOrientationHelper = OrientationHelperEx.createOrientationHelper(this, i);
        this.mSecondaryOrientationHelper = OrientationHelperEx.createOrientationHelper(this, i != 1 ? 1 : 0);
        this.mCanScrollVertically = super.canScrollVertically();
        this.mCanScrollHorizontally = super.canScrollHorizontally();
        setHelperFinder(new RangeLayoutHelperFinder());
    }

    private void measureChildWithDecorations(View view, int i, int i2) {
        calculateItemDecorationsForChild(view, this.mDecorInsets);
        Rect rect = this.mDecorInsets;
        int iUpdateSpecWithExtra = updateSpecWithExtra(i, rect.left, rect.right);
        Rect rect2 = this.mDecorInsets;
        int iUpdateSpecWithExtra2 = updateSpecWithExtra(i2, rect2.top, rect2.bottom);
        PerformanceMonitor performanceMonitor = this.mPerformanceMonitor;
        if (performanceMonitor != null) {
            performanceMonitor.recordStart("measure", view);
        }
        ILayoutChildrenChangeListener iLayoutChildrenChangeListenerFindInterceptListener = findInterceptListener(view);
        if (iLayoutChildrenChangeListenerFindInterceptListener != null) {
            iUpdateSpecWithExtra2 = iLayoutChildrenChangeListenerFindInterceptListener.measureChildBefore(iUpdateSpecWithExtra2, view, getPosition(view), this);
        }
        view.measure(iUpdateSpecWithExtra, iUpdateSpecWithExtra2);
        if (iLayoutChildrenChangeListenerFindInterceptListener != null) {
            iLayoutChildrenChangeListenerFindInterceptListener.measureChildAfter(view, iUpdateSpecWithExtra, iUpdateSpecWithExtra2, getPosition(view));
        }
        PerformanceMonitor performanceMonitor2 = this.mPerformanceMonitor;
        if (performanceMonitor2 != null) {
            performanceMonitor2.recordEnd("measure", view);
        }
    }

    private void measureChildWithDecorationsAndMargin(View view, int i, int i2) {
        calculateItemDecorationsForChild(view, this.mDecorInsets);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (getOrientation() == 1) {
            int i3 = marginLayoutParams.leftMargin;
            Rect rect = this.mDecorInsets;
            i = updateSpecWithExtra(i, i3 + rect.left, marginLayoutParams.rightMargin + rect.right);
        }
        if (getOrientation() == 0) {
            Rect rect2 = this.mDecorInsets;
            i2 = updateSpecWithExtra(i2, rect2.top, rect2.bottom);
        }
        PerformanceMonitor performanceMonitor = this.mPerformanceMonitor;
        if (performanceMonitor != null) {
            performanceMonitor.recordStart("measure", view);
        }
        ILayoutChildrenChangeListener iLayoutChildrenChangeListenerFindInterceptListener = findInterceptListener(view);
        if (iLayoutChildrenChangeListenerFindInterceptListener != null) {
            i2 = iLayoutChildrenChangeListenerFindInterceptListener.measureChildBefore(i2, view, getPosition(view), this);
        }
        view.measure(i, i2);
        if (iLayoutChildrenChangeListenerFindInterceptListener != null) {
            iLayoutChildrenChangeListenerFindInterceptListener.measureChildAfter(view, i, i2, getPosition(view));
        }
        PerformanceMonitor performanceMonitor2 = this.mPerformanceMonitor;
        if (performanceMonitor2 != null) {
            performanceMonitor2.recordEnd("measure", view);
        }
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 > i) {
            View childAt = getChildAt(i2 - 1);
            int position = getPosition(getChildAt(i));
            int position2 = getPosition(childAt);
            int i3 = i;
            while (i < i2) {
                int position3 = getPosition(getChildAt(i3));
                if (position3 != -1) {
                    LayoutHelper layoutHelper = this.mHelperFinder.getLayoutHelper(position3);
                    if (layoutHelper != null && !layoutHelper.isRecyclable(position3, position, position2, this, true)) {
                        i3++;
                    } else {
                        removeAndRecycleViewAt(i3, recycler);
                    }
                } else {
                    removeAndRecycleViewAt(i3, recycler);
                }
                i++;
            }
            return;
        }
        View childAt2 = getChildAt(i);
        int position4 = getPosition(getChildAt(i2 + 1));
        int position5 = getPosition(childAt2);
        while (i > i2) {
            int position6 = getPosition(getChildAt(i));
            if (position6 != -1) {
                LayoutHelper layoutHelper2 = this.mHelperFinder.getLayoutHelper(position6);
                if (layoutHelper2 == null || layoutHelper2.isRecyclable(position6, position4, position5, this, false)) {
                    removeAndRecycleViewAt(i, recycler);
                }
            } else {
                removeAndRecycleViewAt(i, recycler);
            }
            i--;
        }
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int scrollInternalBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) throws Exception {
        int i2;
        Trace.beginSection("VLM scroll");
        runPreLayout(recycler, state);
        int i3 = 0;
        try {
            if (!this.mNoScrolling) {
                i = super.scrollInternalBy(i, recycler, state);
            } else if (getChildCount() != 0 && i != 0) {
                ((ExposeLinearLayoutManagerEx) this).mLayoutState.mRecycle = true;
                ensureLayoutStateExpose();
                if (i > 0) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                int iAbs = Math.abs(i);
                updateLayoutStateExpose(i2, iAbs, true, state);
                ExposeLinearLayoutManagerEx.LayoutState layoutState = ((ExposeLinearLayoutManagerEx) this).mLayoutState;
                int iFill = layoutState.mScrollingOffset + fill(recycler, layoutState, state, false);
                if (iFill < 0) {
                    runPostLayout(recycler, state, 0);
                    return 0;
                }
                if (iAbs > iFill) {
                    i = i2 * iFill;
                }
            } else {
                runPostLayout(recycler, state, 0);
                return 0;
            }
            i3 = i;
        } catch (Exception unused) {
        } catch (Throwable th) {
            runPostLayout(recycler, state, 0);
            throw th;
        }
        runPostLayout(recycler, state, i3);
        Trace.endSection();
        return i3;
    }

    public void resetLayoutHelperCache(int i, int i2, LayoutHelper.ItemChangeType itemChangeType) {
        int iIntValue;
        for (LayoutHelper layoutHelper : this.mHelperFinder.getLayoutHelpers()) {
            if (isInRange(layoutHelper, i, i2)) {
                if (i >= ((Integer) layoutHelper.mRange.getLower()).intValue()) {
                    iIntValue = i;
                } else {
                    iIntValue = ((Integer) layoutHelper.mRange.getLower()).intValue();
                }
                int iIntValue2 = (i + i2) - 1;
                if (iIntValue2 >= ((Integer) layoutHelper.mRange.getUpper()).intValue()) {
                    iIntValue2 = ((Integer) layoutHelper.mRange.getUpper()).intValue();
                }
                layoutHelper.onItemsChanged(this, iIntValue, (iIntValue2 - iIntValue) + 1, itemChangeType, false);
            } else {
                int i3 = AnonymousClass4.$SwitchMap$com$alibaba$android$vlayout$LayoutHelper$ItemChangeType[itemChangeType.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    if ((layoutHelper instanceof StaggeredGridLayoutHelper) && (i + i2) - 1 < ((Integer) layoutHelper.mRange.getLower()).intValue()) {
                        layoutHelper.onItemsChanged(this, i, i2, itemChangeType, true);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        onItemsChanged(recyclerView);
    }

    public void setFixOffset(int i, int i2, int i3, int i4) {
        this.mFixAreaAdjustor = new FixAreaAdjuster(i, i2, i3, i4);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, ExposeLinearLayoutManagerEx.LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int position;
        LayoutHelper layoutHelper;
        int i;
        View viewTryGetRenderingItemViewFromLayoutDirection = tryGetRenderingItemViewFromLayoutDirection(layoutState);
        if (viewTryGetRenderingItemViewFromLayoutDirection == null) {
            position = layoutState.mCurrentPosition;
        } else {
            position = getPosition(viewTryGetRenderingItemViewFromLayoutDirection);
        }
        this.mTempLayoutStateWrapper.mLayoutState = layoutState;
        LayoutHelperFinder layoutHelperFinder = this.mHelperFinder;
        if (layoutHelperFinder == null || (layoutHelper = layoutHelperFinder.getLayoutHelper(position)) == null) {
            layoutHelper = this.mDefaultLayoutHelper;
        }
        layoutHelper.doLayout(recycler, state, this.mTempLayoutStateWrapper, layoutChunkResult, this);
        this.mTempLayoutStateWrapper.mLayoutState = null;
        int i2 = layoutState.mCurrentPosition;
        if (i2 == position) {
            if (viewTryGetRenderingItemViewFromLayoutDirection == null || !layoutState.hasMore(state)) {
                layoutChunkResult.mFinished = true;
                return;
            }
            return;
        }
        int i3 = i2 - layoutState.mItemDirection;
        if (layoutChunkResult.mIgnoreConsumed) {
            i = 0;
        } else {
            i = layoutChunkResult.mConsumed;
        }
        Range<Integer> range = new Range<>(Integer.valueOf(Math.min(position, i3)), Integer.valueOf(Math.max(position, i3)));
        int iFindRangeLength = findRangeLength(range);
        if (iFindRangeLength >= 0) {
            Pair<Range<Integer>, Integer> pair = this.mRangeLengths.get(iFindRangeLength);
            if (pair != null && ((Range) pair.first).equals(range) && ((Integer) pair.second).intValue() == i) {
                return;
            } else {
                this.mRangeLengths.remove(iFindRangeLength);
            }
        }
        this.mRangeLengths.add(Pair.create(range, Integer.valueOf(i)));
        Collections.sort(this.mRangeLengths, this.mRangeComparator);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(androidx.recyclerview.widget.RecyclerView.Recycler r9, androidx.recyclerview.widget.RecyclerView.State r10, int r11, int r12) {
        /*
            r8 = this;
            boolean r0 = r8.mNoScrolling
            if (r0 != 0) goto Lc
            boolean r0 = r8.mNestedScrolling
            if (r0 != 0) goto Lc
            super.onMeasure(r9, r10, r11, r12)
            return
        Lc:
            androidx.recyclerview.widget.RecyclerView r1 = r8.mRecyclerView
            r7 = 134217727(0x7ffffff, float:3.8518597E-34)
            if (r1 == 0) goto L9b
            boolean r0 = r8.mNestedScrolling
            if (r0 == 0) goto L9b
            int r4 = r8.mMaxMeasureSize
            if (r4 > 0) goto L29
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L9b
            android.view.View r1 = (android.view.View) r1
            int r4 = r1.getMeasuredHeight()
        L29:
            boolean r1 = r8.mSpaceMeasured
            if (r1 == 0) goto L2f
            int r4 = r8.mMeasuredFullSpace
        L2f:
            boolean r0 = r8.mNoScrolling
            r3 = 1
            if (r0 == 0) goto L54
            r0 = r1 ^ 1
            r8.mSpaceMeasuring = r0
            int r0 = r8.getChildCount()
            r5 = 0
            if (r0 > 0) goto L64
            int r1 = r8.getChildCount()
            int r0 = r8.getItemCount()
            if (r1 != r0) goto L64
            int r0 = r8.getItemCount()
            if (r0 != 0) goto L54
            r8.mSpaceMeasured = r3
            r8.mSpaceMeasuring = r5
            r4 = 0
        L54:
            int r1 = r8.getOrientation()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r3) goto L9f
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r0)
            super.onMeasure(r9, r10, r11, r0)
            return
        L64:
            int r0 = r8.getChildCount()
            int r0 = r0 - r3
            android.view.View r6 = r8.getChildAt(r0)
            int r2 = r8.mMeasuredFullSpace
            if (r6 == 0) goto L83
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r8.getDecoratedBottom(r6)
            int r0 = r0.bottomMargin
            int r1 = r1 + r0
            int r2 = r8.computeAlignOffset(r6, r3, r5)
            int r2 = r2 + r1
        L83:
            int r1 = r8.getChildCount()
            int r0 = r8.getItemCount()
            if (r1 != r0) goto L93
            if (r6 == 0) goto L99
            int r0 = r8.mMeasuredFullSpace
            if (r2 == r0) goto L99
        L93:
            r8.mSpaceMeasured = r5
            r8.mSpaceMeasuring = r3
        L97:
            r4 = r7
            goto L54
        L99:
            r7 = r4
            goto L97
        L9b:
            r4 = 134217727(0x7ffffff, float:3.8518597E-34)
            goto L29
        L9f:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r0)
            super.onMeasure(r9, r10, r0, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.VirtualLayoutManager.onMeasure(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int, int):void");
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void layoutChild(View view, int i, int i2, int i3, int i4) {
        PerformanceMonitor performanceMonitor = this.mPerformanceMonitor;
        if (performanceMonitor != null) {
            performanceMonitor.recordStart("layout", view);
        }
        layoutDecorated(view, i, i2, i3, i4);
        PerformanceMonitor performanceMonitor2 = this.mPerformanceMonitor;
        if (performanceMonitor2 != null) {
            performanceMonitor2.recordEnd("layout", view);
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutManagerHelper
    public void layoutChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        PerformanceMonitor performanceMonitor = this.mPerformanceMonitor;
        if (performanceMonitor != null) {
            performanceMonitor.recordStart("layout", view);
        }
        layoutDecorated(view, i + marginLayoutParams.leftMargin, i2 + marginLayoutParams.topMargin, i3 - marginLayoutParams.rightMargin, i4 - marginLayoutParams.bottomMargin);
        PerformanceMonitor performanceMonitor2 = this.mPerformanceMonitor;
        if (performanceMonitor2 != null) {
            performanceMonitor2.recordEnd("layout", view);
        }
    }
}
