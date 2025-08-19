package com.alibaba.android.vlayout;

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
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCardEx;
import com.alibaba.android.vlayout.layout.LayoutChunkResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes46.dex */
public class ExposeLinearLayoutManagerEx extends LinearLayoutManager {
    public static boolean setFix2;
    public static Field vhField;
    public static Method vhSetFlags;
    public Object[] emptyArgs;
    public boolean interceptLayoutChildrenOnce;
    public LayoutChunkResult layoutChunkResultCache;
    public SparseArray<CardLayoutInfo> layoutInfoList;
    public final AnchorInfo mAnchorInfo;
    public final ChildHelperWrapper mChildHelperWrapper;
    public Bundle mCurrentPendingSavedState;
    public int mCurrentPendingScrollPosition;
    public final Method mEnsureLayoutStateMethod;
    public boolean mLastStackFromEnd;
    public LayoutState mLayoutState;
    public OrientationHelperEx mOrientationHelper;
    public int mPendingScrollPositionOffset;
    public RecyclerView mRecyclerView;
    public int[] mReusableIntPair;
    public boolean mShouldReverseLayoutExpose;

    public int computeAlignOffset(int i, boolean z, boolean z2) {
        return 0;
    }

    public int computeAlignOffset(View view, boolean z, boolean z2) {
        return 0;
    }

    public boolean isEnableMarginOverLap() {
        return false;
    }

    public void onAnchorReady(RecyclerView.State state, AnchorInfo anchorInfo) {
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(this, i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(this, i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ensureLayoutStateExpose();
        return super.findFirstVisibleItemPosition();
    }

    public class AnchorInfo {
        public int mCoordinate;
        public boolean mLayoutFromEnd;
        public int mPosition;

        public void reset() {
            this.mPosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            this.mLayoutFromEnd = false;
        }

        public void assignCoordinateFromPadding() {
            int startAfterPadding;
            if (this.mLayoutFromEnd) {
                startAfterPadding = ExposeLinearLayoutManagerEx.this.mOrientationHelper.getEndAfterPadding();
            } else {
                startAfterPadding = ExposeLinearLayoutManagerEx.this.mOrientationHelper.getStartAfterPadding();
            }
            this.mCoordinate = startAfterPadding;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorInfo{mPosition=");
            sb.append(this.mPosition);
            sb.append(", mCoordinate=");
            sb.append(this.mCoordinate);
            sb.append(", mLayoutFromEnd=");
            sb.append(this.mLayoutFromEnd);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public AnchorInfo() {
        }

        public void assignFromView(View view) {
            if (this.mLayoutFromEnd) {
                this.mCoordinate = ExposeLinearLayoutManagerEx.this.mOrientationHelper.getDecoratedEnd(view) + ExposeLinearLayoutManagerEx.this.computeAlignOffset(view, this.mLayoutFromEnd, true) + ExposeLinearLayoutManagerEx.this.mOrientationHelper.getTotalSpaceChange();
            } else {
                this.mCoordinate = ExposeLinearLayoutManagerEx.this.mOrientationHelper.getDecoratedStart(view) + ExposeLinearLayoutManagerEx.this.computeAlignOffset(view, this.mLayoutFromEnd, true);
            }
            this.mPosition = ExposeLinearLayoutManagerEx.this.getPosition(view);
        }

        public boolean assignFromViewIfValid(View view, RecyclerView.State state) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.isItemRemoved() && layoutParams.getViewPosition() >= 0 && layoutParams.getViewPosition() < state.getItemCount()) {
                assignFromView(view);
                return true;
            }
            return false;
        }
    }

    public static class CardLayoutInfo {
        public int bottom;
        public boolean init;
        public int left;
        public int right;
        public int top;

        public void reset() {
            this.top = 0;
            this.left = 0;
            this.right = 0;
            this.bottom = 0;
            this.init = false;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastVisibleItemPosition() throws Exception {
        ensureLayoutStateExpose();
        try {
            return super.findLastVisibleItemPosition();
        } catch (Exception e) {
            throw e;
        }
    }

    public void logChildren() {
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.mCurrentPendingSavedState == null && this.mLastStackFromEnd == getStackFromEnd()) {
            return true;
        }
        return false;
    }

    /* loaded from: classes7.dex */
    public static class ViewHolderWrapper {
        public static Method mIsChanged;
        public static Method mIsInvalid;
        public static Method mIsRemoved;
        public static Method mSetFlags;
        public static Method mShouldIgnore;
        public RecyclerView.ViewHolder mHolder;

        public boolean isChanged() {
            Method method = mIsChanged;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.mHolder, new Object[0])).booleanValue();
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return true;
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        }

        public boolean isInvalid() {
            Method method = mIsInvalid;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.mHolder, new Object[0])).booleanValue();
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return true;
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        }

        public boolean isRemoved() {
            Method method = mIsRemoved;
            if (method == null) {
                return true;
            }
            try {
                return ((Boolean) method.invoke(this.mHolder, new Object[0])).booleanValue();
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return true;
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        }

        public boolean requireUpdated() {
            if (!isInvalid() && !isRemoved() && !isChanged()) {
                return false;
            }
            return true;
        }

        static {
            try {
                Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("shouldIgnore", new Class[0]);
                mShouldIgnore = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = RecyclerView.ViewHolder.class.getDeclaredMethod("isInvalid", new Class[0]);
                mIsInvalid = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = RecyclerView.ViewHolder.class.getDeclaredMethod("isRemoved", new Class[0]);
                mIsRemoved = declaredMethod3;
                declaredMethod3.setAccessible(true);
                Class cls = Integer.TYPE;
                Method declaredMethod4 = RecyclerView.ViewHolder.class.getDeclaredMethod("setFlags", cls, cls);
                mSetFlags = declaredMethod4;
                declaredMethod4.setAccessible(true);
                try {
                    mIsChanged = RecyclerView.ViewHolder.class.getDeclaredMethod("isChanged", new Class[0]);
                } catch (NoSuchMethodException unused) {
                    mIsChanged = RecyclerView.ViewHolder.class.getDeclaredMethod("isUpdated", new Class[0]);
                }
                mIsChanged.setAccessible(true);
            } catch (NoSuchMethodException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public ViewHolderWrapper(RecyclerView.ViewHolder viewHolder) {
            this.mHolder = viewHolder;
        }

        public void setFlags(int i, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                mSetFlags.invoke(this.mHolder, Integer.valueOf(i), Integer.valueOf(i2));
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }

        public static void setFlags(RecyclerView.ViewHolder viewHolder, int i, int i2) {
            try {
                mSetFlags.invoke(viewHolder, Integer.valueOf(i), Integer.valueOf(i2));
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    private View getChildClosestToEndExpose() {
        int childCount;
        if (this.mShouldReverseLayoutExpose) {
            childCount = 0;
        } else {
            childCount = getChildCount() - 1;
        }
        return getChildAt(childCount);
    }

    private View getChildClosestToStartExpose() {
        int childCount;
        if (this.mShouldReverseLayoutExpose) {
            childCount = getChildCount() - 1;
        } else {
            childCount = 0;
        }
        return getChildAt(childCount);
    }

    private void myResolveShouldLayoutReverse() {
        if (getOrientation() != 1 && isLayoutRTL()) {
            this.mShouldReverseLayoutExpose = !getReverseLayout();
        } else {
            this.mShouldReverseLayoutExpose = getReverseLayout();
        }
    }

    public void resetLayoutInfo() {
        for (int i = 0; i < this.layoutInfoList.size(); i++) {
            CardLayoutInfo cardLayoutInfo = this.layoutInfoList.get(i);
            if (cardLayoutInfo != null) {
                cardLayoutInfo.reset();
            }
        }
    }

    /* loaded from: classes7.dex */
    public static class LayoutState {
        public int mAvailable;
        public int mCurrentPosition;
        public int mExtra;
        public int mFixOffset;
        public boolean mIsPreLayout;
        public int mItemDirection;
        public int mLayoutDirection;
        public int mNoRecycleSpace;
        public int mOffset;
        public boolean mOnRefresLayout;
        public boolean mRecycle = true;
        public int mRemainingSpace;
        public List<RecyclerView.ViewHolder> mScrapList;
        public int mScrollingOffset;
        public Method vhIsRemoved;

        public void log() {
        }

        public LayoutState() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("isRemoved", new Class[0]);
                this.vhIsRemoved = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw new RuntimeException(e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x004d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private android.view.View nextFromLimitedList() {
            /*
                r9 = this;
                java.util.List<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r9.mScrapList
                int r7 = r0.size()
                r8 = 0
                r6 = 2147483647(0x7fffffff, float:NaN)
                r5 = 0
                r4 = r8
                r3 = 0
            Ld:
                if (r3 >= r7) goto L50
                java.util.List<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r9.mScrapList
                java.lang.Object r2 = r0.get(r3)
                androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r2
                boolean r0 = r9.mIsPreLayout
                if (r0 != 0) goto L2f
                java.lang.reflect.Method r1 = r9.vhIsRemoved     // Catch: java.lang.reflect.InvocationTargetException -> L2a java.lang.IllegalAccessException -> L42
                java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.reflect.InvocationTargetException -> L2a java.lang.IllegalAccessException -> L42
                java.lang.Object r0 = r1.invoke(r2, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L2a java.lang.IllegalAccessException -> L42
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.reflect.InvocationTargetException -> L2a java.lang.IllegalAccessException -> L42
                boolean r1 = r0.booleanValue()     // Catch: java.lang.reflect.InvocationTargetException -> L2a java.lang.IllegalAccessException -> L42
                goto L47
            L2a:
                r0 = move-exception
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                goto L46
            L2f:
                int r1 = r2.getPosition()
                int r0 = r9.mCurrentPosition
                int r1 = r1 - r0
                int r0 = r9.mItemDirection
                int r1 = r1 * r0
                if (r1 < 0) goto L4d
                if (r1 >= r6) goto L4d
                r4 = r2
                if (r1 == 0) goto L50
                r6 = r1
                goto L4d
            L42:
                r0 = move-exception
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            L46:
                r1 = 0
            L47:
                boolean r0 = r9.mIsPreLayout
                if (r0 != 0) goto L2f
                if (r1 == 0) goto L2f
            L4d:
                int r3 = r3 + 1
                goto Ld
            L50:
                if (r4 == 0) goto L5e
                int r1 = r4.getPosition()
                int r0 = r9.mItemDirection
                int r1 = r1 + r0
                r9.mCurrentPosition = r1
                android.view.View r0 = r4.itemView
                return r0
            L5e:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx.LayoutState.nextFromLimitedList():android.view.View");
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LayoutState{vhIsRemoved=");
            sb.append(this.vhIsRemoved);
            sb.append(", mOnRefresLayout=");
            sb.append(this.mOnRefresLayout);
            sb.append(", mRecycle=");
            sb.append(this.mRecycle);
            sb.append(", mOffset=");
            sb.append(this.mOffset);
            sb.append(", mAvailable=");
            sb.append(this.mAvailable);
            sb.append(", mCurrentPosition=");
            sb.append(this.mCurrentPosition);
            sb.append(", mItemDirection=");
            sb.append(this.mItemDirection);
            sb.append(", mLayoutDirection=");
            sb.append(this.mLayoutDirection);
            sb.append(", mScrollingOffset=");
            sb.append(this.mScrollingOffset);
            sb.append(", mExtra=");
            sb.append(this.mExtra);
            sb.append(", mFixOffset=");
            sb.append(this.mFixOffset);
            sb.append(", mIsPreLayout=");
            sb.append(this.mIsPreLayout);
            sb.append(", mScrapList=");
            sb.append(this.mScrapList);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public boolean hasMore(RecyclerView.State state) {
            int i = this.mCurrentPosition;
            if (i >= 0 && i < state.getItemCount()) {
                return true;
            }
            return false;
        }

        public View next(RecyclerView.Recycler recycler) {
            if (this.mScrapList != null) {
                return nextFromLimitedList();
            }
            View viewForPosition = recycler.getViewForPosition(this.mCurrentPosition);
            this.mCurrentPosition += this.mItemDirection;
            return viewForPosition;
        }
    }

    public void ensureLayoutStateExpose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mLayoutState == null) {
            this.mLayoutState = new LayoutState();
        }
        if (this.mOrientationHelper == null) {
            this.mOrientationHelper = OrientationHelperEx.createOrientationHelper(this, getOrientation());
        }
        try {
            this.mEnsureLayoutStateMethod.invoke(this, this.emptyArgs);
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InvocationTargetException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public int getScrollDy() {
        if (getItemCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        CardLayoutInfo cardLayoutInfo = this.layoutInfoList.get(getPosition(childAt));
        if (cardLayoutInfo == null) {
            return 0;
        }
        int decoratedTop = getDecoratedTop(childAt);
        if (childAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            decoratedTop -= ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
        }
        return decoratedTop - cardLayoutInfo.top;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mCurrentPendingSavedState != null) {
            return new Bundle(this.mCurrentPendingSavedState);
        }
        Bundle bundle = new Bundle();
        if (getChildCount() > 0) {
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayoutExpose;
            bundle.putBoolean("AnchorLayoutFromEnd", z);
            if (z) {
                View childClosestToEndExpose = getChildClosestToEndExpose();
                bundle.putInt("AnchorOffset", this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(childClosestToEndExpose));
                bundle.putInt("AnchorPosition", getPosition(childClosestToEndExpose));
                return bundle;
            }
            View childClosestToStartExpose = getChildClosestToStartExpose();
            bundle.putInt("AnchorPosition", getPosition(childClosestToStartExpose));
            bundle.putInt("AnchorOffset", this.mOrientationHelper.getDecoratedStart(childClosestToStartExpose) - this.mOrientationHelper.getStartAfterPadding());
            return bundle;
        }
        bundle.putInt("AnchorPosition", -1);
        return bundle;
    }

    /* loaded from: classes7.dex */
    public class ChildHelperWrapper {
        public Object[] args = new Object[1];
        public Field mChildHelperField;
        public Method mClearMethod;
        public Method mFindHiddenNonRemovedViewMethod;
        public Method mFindHiddenNonRemovedViewMethod25;
        public Field mHiddenViewField;
        public Method mHideMethod;
        public Object mInnerBucket;
        public Object mInnerChildHelper;
        public List mInnerHiddenView;
        public Method mIsHideMethod;
        public RecyclerView.LayoutManager mLayoutManager;

        public void ensureChildHelper() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
            try {
                if (this.mInnerChildHelper == null) {
                    Object obj = this.mChildHelperField.get(this.mLayoutManager);
                    this.mInnerChildHelper = obj;
                    if (obj == null) {
                        return;
                    }
                    Class<?> cls = obj.getClass();
                    Method declaredMethod = cls.getDeclaredMethod("hide", View.class);
                    this.mHideMethod = declaredMethod;
                    declaredMethod.setAccessible(true);
                    try {
                        Class<?> cls2 = Integer.TYPE;
                        Method declaredMethod2 = cls.getDeclaredMethod("findHiddenNonRemovedView", cls2, cls2);
                        this.mFindHiddenNonRemovedViewMethod = declaredMethod2;
                        declaredMethod2.setAccessible(true);
                    } catch (NoSuchMethodException unused) {
                        Method declaredMethod3 = cls.getDeclaredMethod("findHiddenNonRemovedView", Integer.TYPE);
                        this.mFindHiddenNonRemovedViewMethod25 = declaredMethod3;
                        declaredMethod3.setAccessible(true);
                    }
                    Method declaredMethod4 = cls.getDeclaredMethod("isHidden", View.class);
                    this.mIsHideMethod = declaredMethod4;
                    declaredMethod4.setAccessible(true);
                    Field declaredField = cls.getDeclaredField("mBucket");
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(this.mInnerChildHelper);
                    this.mInnerBucket = obj2;
                    Method declaredMethod5 = obj2.getClass().getDeclaredMethod("clear", Integer.TYPE);
                    this.mClearMethod = declaredMethod5;
                    declaredMethod5.setAccessible(true);
                    Field declaredField2 = cls.getDeclaredField("mHiddenViews");
                    this.mHiddenViewField = declaredField2;
                    declaredField2.setAccessible(true);
                    this.mInnerHiddenView = (List) this.mHiddenViewField.get(this.mInnerChildHelper);
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public void hide(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                ensureChildHelper();
                if (this.mInnerHiddenView.indexOf(view) < 0) {
                    Object[] objArr = this.args;
                    objArr[0] = view;
                    this.mHideMethod.invoke(this.mInnerChildHelper, objArr);
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public boolean isHidden(View view) {
            try {
                ensureChildHelper();
                Object[] objArr = this.args;
                objArr[0] = view;
                return ((Boolean) this.mIsHideMethod.invoke(this.mInnerChildHelper, objArr)).booleanValue();
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            } catch (Exception e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return false;
            }
        }

        public void show(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                ensureChildHelper();
                this.args[0] = Integer.valueOf(ExposeLinearLayoutManagerEx.this.mRecyclerView.indexOfChild(view));
                this.mClearMethod.invoke(this.mInnerBucket, this.args);
                List list = this.mInnerHiddenView;
                if (list != null) {
                    list.remove(view);
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public ChildHelperWrapper(RecyclerView.LayoutManager layoutManager) throws NoSuchFieldException, SecurityException {
            this.mLayoutManager = layoutManager;
            try {
                Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mChildHelper");
                this.mChildHelperField = declaredField;
                declaredField.setAccessible(true);
                ensureChildHelper();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public View findHiddenNonRemovedView(int i, int i2) {
            try {
                ensureChildHelper();
                Method method = this.mFindHiddenNonRemovedViewMethod;
                if (method != null) {
                    return (View) method.invoke(this.mInnerChildHelper, Integer.valueOf(i), -1);
                }
                Method method2 = this.mFindHiddenNonRemovedViewMethod25;
                if (method2 != null) {
                    return (View) method2.invoke(this.mInnerChildHelper, Integer.valueOf(i));
                }
                return null;
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (InvocationTargetException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            } catch (Exception e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            }
        }
    }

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

    private void updateCardLayoutInfo() {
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
            CardLayoutInfo cardLayoutInfo = this.layoutInfoList.get(i2);
            if (position != 0 && (cardLayoutInfo == null || !cardLayoutInfo.init)) {
                for (int i3 = 0; i3 < position; i3++) {
                    CardLayoutInfo cardLayoutInfo2 = this.layoutInfoList.get(i3);
                    if (cardLayoutInfo2 == null || !cardLayoutInfo2.init) {
                        cardLayoutInfo2 = new CardLayoutInfo();
                        cardLayoutInfo2.init = true;
                        this.layoutInfoList.put(i3, cardLayoutInfo2);
                    }
                    int i4 = sparseIntArray.get(cardLayoutInfo2.left);
                    int i5 = cardLayoutInfo2.bottom - cardLayoutInfo2.top;
                    cardLayoutInfo2.top = i4;
                    int i6 = i5 + i4;
                    cardLayoutInfo2.bottom = i6;
                    if (i6 > i4) {
                        sparseIntArray.put(cardLayoutInfo2.left, i6);
                    }
                }
            }
            CardLayoutInfo cardLayoutInfo3 = this.layoutInfoList.get(i2);
            if (cardLayoutInfo3 != null) {
                i = cardLayoutInfo3.bottom;
            } else {
                i = 0;
            }
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            int position2 = 0;
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt2 = getChildAt(i7);
                position2 = getPosition(childAt2);
                int decoratedTop2 = getDecoratedTop(childAt2);
                int decoratedLeft = getDecoratedLeft(childAt2);
                int decoratedRight = getDecoratedRight(childAt2);
                int decoratedBottom = getDecoratedBottom(childAt2);
                if (childAt2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    decoratedTop2 -= ((ViewGroup.MarginLayoutParams) childAt2.getLayoutParams()).topMargin;
                    decoratedBottom += ((ViewGroup.MarginLayoutParams) childAt2.getLayoutParams()).bottomMargin;
                }
                CardLayoutInfo cardLayoutInfo4 = this.layoutInfoList.get(position2);
                if (cardLayoutInfo4 == null) {
                    cardLayoutInfo4 = new CardLayoutInfo();
                    cardLayoutInfo4.init = true;
                    this.layoutInfoList.put(position2, cardLayoutInfo4);
                }
                int i8 = decoratedBottom - decoratedTop2;
                int i9 = (decoratedTop2 - decoratedTop) + i;
                int i10 = i9 + i8;
                if (cardLayoutInfo4.bottom != i10 && sparseIntArray.get(decoratedLeft) < decoratedBottom) {
                    sparseIntArray2.put(decoratedLeft, i10 - cardLayoutInfo4.bottom);
                }
                if (sparseIntArray.get(decoratedLeft) < decoratedBottom) {
                    sparseIntArray.put(decoratedLeft, decoratedBottom);
                }
                cardLayoutInfo4.top = i9;
                cardLayoutInfo4.bottom = i9 + i8;
                cardLayoutInfo4.left = decoratedLeft;
                cardLayoutInfo4.right = decoratedRight;
                cardLayoutInfo4.init = true;
            }
            if (sparseIntArray2.size() == 0) {
                return;
            }
            int i11 = position2 + 1;
            CardLayoutInfo cardLayoutInfo5 = this.layoutInfoList.get(i11);
            while (cardLayoutInfo5 != null) {
                int i12 = sparseIntArray2.get(cardLayoutInfo5.left, -1);
                if (i12 != -1) {
                    cardLayoutInfo5.top += i12;
                    cardLayoutInfo5.bottom += i12;
                }
                i11++;
                cardLayoutInfo5 = this.layoutInfoList.get(i11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void removeViewAt(int i) {
        super.removeViewAt(i);
    }

    public ExposeLinearLayoutManagerEx(Context context) {
        this(context, 1, false);
    }

    private void updateLayoutStateToFillEndExpose(AnchorInfo anchorInfo) {
        updateLayoutStateToFillEndExpose(anchorInfo.mPosition, anchorInfo.mCoordinate);
    }

    private void updateLayoutStateToFillStartExpose(AnchorInfo anchorInfo) {
        updateLayoutStateToFillStartExpose(anchorInfo.mPosition, anchorInfo.mCoordinate);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mCurrentPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public View findHiddenView(int i) {
        return this.mChildHelperWrapper.findHiddenNonRemovedView(i, -1);
    }

    public void hideView(View view) {
        this.mChildHelperWrapper.hide(view);
    }

    public boolean isHidden(View view) {
        return this.mChildHelperWrapper.isHidden(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        updateCardLayoutInfo();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i) {
        super.setOrientation(i);
        this.mOrientationHelper = null;
    }

    public void showView(View view) {
        this.mChildHelperWrapper.show(view);
    }

    public static boolean isViewHolderUpdated(RecyclerView.ViewHolder viewHolder) {
        return new ViewHolderWrapper(viewHolder).requireUpdated();
    }

    private View myFindFirstReferenceChild(int i) {
        return findReferenceChildInternal(0, getChildCount(), i);
    }

    private View myFindLastReferenceChild(int i) {
        return findReferenceChildInternal(getChildCount() - 1, -1, i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            this.mCurrentPendingSavedState = (Bundle) parcelable;
            requestLayout();
        }
    }

    private View myFindReferenceChildClosestToEnd(RecyclerView.State state) {
        boolean z = this.mShouldReverseLayoutExpose;
        int itemCount = state.getItemCount();
        if (z) {
            return myFindFirstReferenceChild(itemCount);
        }
        return myFindLastReferenceChild(itemCount);
    }

    private View myFindReferenceChildClosestToStart(RecyclerView.State state) {
        boolean z = this.mShouldReverseLayoutExpose;
        int itemCount = state.getItemCount();
        if (z) {
            return myFindLastReferenceChild(itemCount);
        }
        return myFindFirstReferenceChild(itemCount);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.mCurrentPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    private int convertFocusDirectionToLayoutDirectionExpose(int i) {
        int orientation = getOrientation();
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 1;
        }
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i == 130 && orientation == 1) {
                        return 1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (orientation == 0) {
                    return 1;
                }
                return Integer.MIN_VALUE;
            }
            if (orientation == 1) {
                return -1;
            }
            return Integer.MIN_VALUE;
        }
        if (orientation == 0) {
            return -1;
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < getPosition(getChildAt(0))) {
            z = true;
        }
        if (z != this.mShouldReverseLayoutExpose) {
            i2 = -1;
        }
        if (getOrientation() == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    public boolean hasMore(LayoutState layoutState, RecyclerView.State state) {
        return layoutState.hasMore(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        this.mRecyclerView = null;
    }

    public void addHiddenView(View view, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        addView(view, i);
        this.mChildHelperWrapper.hide(view);
    }

    private void recycleByLayoutStateExpose(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.mRecycle) {
            return;
        }
        int i = layoutState.mNoRecycleSpace;
        if (layoutState.mLayoutDirection == -1) {
            recycleViewsFromEndExpose(recycler, layoutState.mScrollingOffset, i);
        } else {
            recycleViewsFromStartExpose(recycler, layoutState.mScrollingOffset, i);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        this.mCurrentPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = i2;
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null) {
            bundle.putInt("AnchorPosition", -1);
        }
        requestLayout();
    }

    private void updateAnchorInfoForLayoutExpose(RecyclerView.State state, AnchorInfo anchorInfo) {
        int itemCount;
        if (updateAnchorFromPendingDataExpose(state, anchorInfo) || updateAnchorFromChildrenExpose(state, anchorInfo)) {
            return;
        }
        anchorInfo.assignCoordinateFromPadding();
        if (getStackFromEnd()) {
            itemCount = state.getItemCount() - 1;
        } else {
            itemCount = 0;
        }
        anchorInfo.mPosition = itemCount;
    }

    private void updateLayoutStateToFillEndExpose(int i, int i2) {
        int i3;
        this.mLayoutState.mAvailable = this.mOrientationHelper.getEndAfterPadding() - i2;
        LayoutState layoutState = this.mLayoutState;
        if (this.mShouldReverseLayoutExpose) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        layoutState.mItemDirection = i3;
        layoutState.mCurrentPosition = i;
        layoutState.mLayoutDirection = 1;
        layoutState.mOffset = i2;
        layoutState.mScrollingOffset = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStartExpose(int i, int i2) {
        int i3;
        this.mLayoutState.mAvailable = i2 - this.mOrientationHelper.getStartAfterPadding();
        LayoutState layoutState = this.mLayoutState;
        layoutState.mCurrentPosition = i;
        if (this.mShouldReverseLayoutExpose) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        layoutState.mItemDirection = i3;
        layoutState.mLayoutDirection = -1;
        layoutState.mOffset = i2;
        layoutState.mScrollingOffset = Integer.MIN_VALUE;
    }

    public int getCardDistance(int i, int i2) {
        if (getItemCount() == 0 || i == i2 || this.layoutInfoList.get(i) == null || this.layoutInfoList.get(i2) == null) {
            return 0;
        }
        return this.layoutInfoList.get(i2).bottom - this.layoutInfoList.get(i).top;
    }

    public void recycleChildrenIfNeed(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        recycleViewsFromStartExpose(recycler, 0, iMax);
        recycleViewsFromEndExpose(recycler, 0, iMax2);
    }

    public static void attachViewHolder(RecyclerView.LayoutParams layoutParams, RecyclerView.ViewHolder viewHolder) {
        try {
            if (vhField == null) {
                vhField = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
            }
            vhField.setAccessible(true);
            vhField.set(layoutParams, viewHolder);
            if (vhSetFlags == null) {
                Class cls = Integer.TYPE;
                Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("setFlags", cls, cls);
                vhSetFlags = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            vhSetFlags.invoke(viewHolder, 4, 4);
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (NoSuchMethodException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (InvocationTargetException e4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    private boolean updateAnchorFromChildrenExpose(RecyclerView.State state, AnchorInfo anchorInfo) {
        View viewMyFindReferenceChildClosestToStart;
        int startAfterPadding;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && anchorInfo.assignFromViewIfValid(focusedChild, state)) {
            return true;
        }
        if (this.mLastStackFromEnd != getStackFromEnd()) {
            return false;
        }
        myFindReferenceChildClosestToEnd(state);
        myFindReferenceChildClosestToStart(state);
        if (anchorInfo.mLayoutFromEnd) {
            viewMyFindReferenceChildClosestToStart = myFindReferenceChildClosestToEnd(state);
        } else {
            viewMyFindReferenceChildClosestToStart = myFindReferenceChildClosestToStart(state);
        }
        if (viewMyFindReferenceChildClosestToStart == null) {
            return false;
        }
        anchorInfo.assignFromView(viewMyFindReferenceChildClosestToStart);
        if (!state.isPreLayout() && supportsPredictiveItemAnimations() && (this.mOrientationHelper.getDecoratedStart(viewMyFindReferenceChildClosestToStart) >= this.mOrientationHelper.getEndAfterPadding() || this.mOrientationHelper.getDecoratedEnd(viewMyFindReferenceChildClosestToStart) < this.mOrientationHelper.getStartAfterPadding())) {
            if (anchorInfo.mLayoutFromEnd) {
                startAfterPadding = this.mOrientationHelper.getEndAfterPadding();
            } else {
                startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
            }
            anchorInfo.mCoordinate = startAfterPadding;
        }
        return true;
    }

    private boolean updateAnchorFromPendingDataExpose(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i;
        boolean z;
        int decoratedStart;
        boolean z2 = false;
        if (!state.isPreLayout() && (i = this.mCurrentPendingScrollPosition) != -1) {
            if (i >= 0 && i < state.getItemCount()) {
                anchorInfo.mPosition = this.mCurrentPendingScrollPosition;
                Bundle bundle = this.mCurrentPendingSavedState;
                if (bundle != null && bundle.getInt("AnchorPosition") >= 0) {
                    boolean z3 = this.mCurrentPendingSavedState.getBoolean("AnchorLayoutFromEnd");
                    anchorInfo.mLayoutFromEnd = z3;
                    if (z3) {
                        anchorInfo.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - this.mCurrentPendingSavedState.getInt("AnchorOffset");
                        return true;
                    }
                    anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mCurrentPendingSavedState.getInt("AnchorOffset");
                    return true;
                }
                if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View viewFindViewByPosition = findViewByPosition(this.mCurrentPendingScrollPosition);
                    if (viewFindViewByPosition != null) {
                        if (this.mOrientationHelper.getDecoratedMeasurement(viewFindViewByPosition) > this.mOrientationHelper.getTotalSpace()) {
                            anchorInfo.assignCoordinateFromPadding();
                            return true;
                        }
                        if (this.mOrientationHelper.getDecoratedStart(viewFindViewByPosition) - this.mOrientationHelper.getStartAfterPadding() < 0) {
                            anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding();
                            anchorInfo.mLayoutFromEnd = false;
                            return true;
                        }
                        if (this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(viewFindViewByPosition) < 0) {
                            anchorInfo.mCoordinate = this.mOrientationHelper.getEndAfterPadding();
                            anchorInfo.mLayoutFromEnd = true;
                            return true;
                        }
                        if (anchorInfo.mLayoutFromEnd) {
                            decoratedStart = this.mOrientationHelper.getDecoratedEnd(viewFindViewByPosition) + this.mOrientationHelper.getTotalSpaceChange();
                        } else {
                            decoratedStart = this.mOrientationHelper.getDecoratedStart(viewFindViewByPosition);
                        }
                        anchorInfo.mCoordinate = decoratedStart;
                        return true;
                    }
                    if (getChildCount() > 0) {
                        if (this.mCurrentPendingScrollPosition < getPosition(getChildAt(0))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z == this.mShouldReverseLayoutExpose) {
                            z2 = true;
                        }
                        anchorInfo.mLayoutFromEnd = z2;
                    }
                    anchorInfo.assignCoordinateFromPadding();
                    return true;
                }
                boolean z4 = this.mShouldReverseLayoutExpose;
                anchorInfo.mLayoutFromEnd = z4;
                if (z4) {
                    anchorInfo.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - this.mPendingScrollPositionOffset;
                    return true;
                }
                anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mPendingScrollPositionOffset;
                return true;
            }
            this.mCurrentPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        int iMax;
        int startAfterPadding;
        int endPadding;
        int i;
        int i2;
        int i3;
        int i4;
        int iFixLayoutEndGapExpose;
        int i5;
        View viewFindViewByPosition;
        int decoratedStart;
        int endAfterPadding;
        if (this.interceptLayoutChildrenOnce && state.isPreLayout()) {
            this.interceptLayoutChildrenOnce = false;
            return;
        }
        Bundle bundle = this.mCurrentPendingSavedState;
        if (bundle != null && bundle.getInt("AnchorPosition") >= 0) {
            this.mCurrentPendingScrollPosition = this.mCurrentPendingSavedState.getInt("AnchorPosition");
        }
        ensureLayoutStateExpose();
        this.mLayoutState.mRecycle = false;
        myResolveShouldLayoutReverse();
        this.mAnchorInfo.reset();
        this.mAnchorInfo.mLayoutFromEnd = this.mShouldReverseLayoutExpose ^ getStackFromEnd();
        updateAnchorInfoForLayoutExpose(state, this.mAnchorInfo);
        if (CachalotLayoutHelperCodeAB.runNewCode) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            calculateExtraLayoutSpace(state, iArr);
            startAfterPadding = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.getStartAfterPadding();
            iMax = Math.max(0, this.mReusableIntPair[1]);
            endPadding = this.mOrientationHelper.getEndPadding();
        } else {
            int extraLayoutSpace = getExtraLayoutSpace(state);
            if (state.getTargetScrollPosition() < this.mAnchorInfo.mPosition) {
                z = true;
            } else {
                z = false;
            }
            if (z == this.mShouldReverseLayoutExpose) {
                iMax = extraLayoutSpace;
                extraLayoutSpace = 0;
            } else {
                iMax = 0;
            }
            startAfterPadding = extraLayoutSpace + this.mOrientationHelper.getStartAfterPadding();
            endPadding = this.mOrientationHelper.getEndPadding();
        }
        int i6 = iMax + endPadding;
        if (state.isPreLayout() && (i5 = this.mCurrentPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i5)) != null) {
            if (this.mShouldReverseLayoutExpose) {
                endAfterPadding = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(viewFindViewByPosition);
                decoratedStart = this.mPendingScrollPositionOffset;
            } else {
                decoratedStart = this.mOrientationHelper.getDecoratedStart(viewFindViewByPosition) - this.mOrientationHelper.getStartAfterPadding();
                endAfterPadding = this.mPendingScrollPositionOffset;
            }
            int i7 = endAfterPadding - decoratedStart;
            if (i7 > 0) {
                startAfterPadding += i7;
            } else {
                i6 -= i7;
            }
        }
        onAnchorReady(state, this.mAnchorInfo);
        detachAndScrapAttachedViews(recycler);
        this.mLayoutState.mIsPreLayout = state.isPreLayout();
        LayoutState layoutState = this.mLayoutState;
        layoutState.mOnRefresLayout = true;
        layoutState.mNoRecycleSpace = 0;
        AnchorInfo anchorInfo = this.mAnchorInfo;
        if (anchorInfo.mLayoutFromEnd) {
            updateLayoutStateToFillStartExpose(anchorInfo);
            LayoutState layoutState2 = this.mLayoutState;
            layoutState2.mExtra = startAfterPadding;
            fill(recycler, layoutState2, state, false);
            LayoutState layoutState3 = this.mLayoutState;
            i2 = layoutState3.mOffset;
            int i8 = layoutState3.mAvailable;
            if (i8 > 0) {
                i6 += i8;
            }
            updateLayoutStateToFillEndExpose(this.mAnchorInfo);
            LayoutState layoutState4 = this.mLayoutState;
            layoutState4.mExtra = i6;
            layoutState4.mCurrentPosition += layoutState4.mItemDirection;
            fill(recycler, layoutState4, state, false);
            i = this.mLayoutState.mOffset;
        } else {
            updateLayoutStateToFillEndExpose(anchorInfo);
            LayoutState layoutState5 = this.mLayoutState;
            layoutState5.mExtra = i6;
            fill(recycler, layoutState5, state, false);
            LayoutState layoutState6 = this.mLayoutState;
            i = layoutState6.mOffset;
            int i9 = layoutState6.mAvailable;
            if (i9 > 0) {
                startAfterPadding += i9;
            }
            updateLayoutStateToFillStartExpose(this.mAnchorInfo);
            LayoutState layoutState7 = this.mLayoutState;
            layoutState7.mExtra = startAfterPadding;
            layoutState7.mCurrentPosition += layoutState7.mItemDirection;
            fill(recycler, layoutState7, state, false);
            i2 = this.mLayoutState.mOffset;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayoutExpose ^ getStackFromEnd()) {
                int iFixLayoutEndGapExpose2 = fixLayoutEndGapExpose(i, recycler, state, true);
                i3 = i2 + iFixLayoutEndGapExpose2;
                i4 = i + iFixLayoutEndGapExpose2;
                iFixLayoutEndGapExpose = fixLayoutStartGapExpose(i3, recycler, state, false);
            } else {
                int iFixLayoutStartGapExpose = fixLayoutStartGapExpose(i2, recycler, state, true);
                i3 = i2 + iFixLayoutStartGapExpose;
                i4 = i + iFixLayoutStartGapExpose;
                iFixLayoutEndGapExpose = fixLayoutEndGapExpose(i4, recycler, state, false);
            }
            i2 = i3 + iFixLayoutEndGapExpose;
            i = i4 + iFixLayoutEndGapExpose;
        }
        layoutForPredictiveAnimationsExpose(recycler, state, i2, i);
        if (!state.isPreLayout()) {
            this.mCurrentPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            this.mOrientationHelper.onLayoutComplete();
        }
        this.mLastStackFromEnd = getStackFromEnd();
        this.mCurrentPendingSavedState = null;
    }

    public int com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx__scrollHorizontallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getOrientation() == 1) {
            return 0;
        }
        return scrollInternalBy(i, recycler, state);
    }

    public int com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx__scrollVerticallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getOrientation() == 0) {
            return 0;
        }
        return scrollInternalBy(i, recycler, state);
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

    private void recycleViewsFromStartExpose(RecyclerView.Recycler recycler, int i, int i2) {
        if (i < 0) {
            return;
        }
        int childCount = getChildCount();
        if (this.mShouldReverseLayoutExpose) {
            int i3 = childCount - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                if (this.mOrientationHelper.getDecoratedEnd(getChildAt(i4)) + i2 > i) {
                    recycleChildren(recycler, i3, i4);
                    return;
                }
            }
            return;
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            if (this.mOrientationHelper.getDecoratedEnd(getChildAt(i5)) + i2 > i) {
                recycleChildren(recycler, 0, i5);
                return;
            }
        }
    }

    public int scrollInternalBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        this.mLayoutState.mRecycle = true;
        ensureLayoutStateExpose();
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        updateLayoutStateExpose(i2, iAbs, true, state);
        LayoutState layoutState = this.mLayoutState;
        int i3 = layoutState.mScrollingOffset;
        layoutState.mOnRefresLayout = false;
        int iFill = i3 + fill(recycler, layoutState, state, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i = i2 * iFill;
        }
        this.mOrientationHelper.offsetChildren(-i);
        return i;
    }

    public ExposeLinearLayoutManagerEx(Context context, int i, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, i, z);
        this.mCurrentPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mReusableIntPair = new int[2];
        this.layoutInfoList = new SparseArray<>(20);
        this.emptyArgs = new Object[0];
        this.layoutChunkResultCache = new LayoutChunkResult();
        this.mAnchorInfo = new AnchorInfo();
        setOrientation(i);
        setReverseLayout(z);
        this.mChildHelperWrapper = new ChildHelperWrapper(this);
        try {
            Method declaredMethod = LinearLayoutManager.class.getDeclaredMethod("ensureLayoutState", new Class[0]);
            this.mEnsureLayoutStateMethod = declaredMethod;
            declaredMethod.setAccessible(true);
            try {
                Method declaredMethod2 = RecyclerView.LayoutManager.class.getDeclaredMethod("setItemPrefetchEnabled", Boolean.TYPE);
                if (declaredMethod2 != null) {
                    declaredMethod2.invoke(this, Boolean.FALSE);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } catch (NoSuchMethodException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new RuntimeException(e);
        }
    }

    private View findReferenceChildInternal(int i, int i2, int i3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i4;
        ensureLayoutStateExpose();
        int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
        int endAfterPadding = this.mOrientationHelper.getEndAfterPadding();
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
                    if (this.mOrientationHelper.getDecoratedStart(childAt) < endAfterPadding && this.mOrientationHelper.getDecoratedEnd(childAt) >= startAfterPadding) {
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

    private void recycleViewsFromEndExpose(RecyclerView.Recycler recycler, int i, int i2) {
        int childCount = getChildCount();
        if (i < 0) {
            return;
        }
        int end = (this.mOrientationHelper.getEnd() - i) + i2;
        if (this.mShouldReverseLayoutExpose) {
            for (int i3 = 0; i3 < childCount; i3++) {
                if (this.mOrientationHelper.getDecoratedStart(getChildAt(i3)) < end) {
                    recycleChildren(recycler, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = childCount - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            if (this.mOrientationHelper.getDecoratedStart(getChildAt(i5)) < end) {
                recycleChildren(recycler, i4, i5);
                return;
            }
        }
    }

    public static int com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return exposeLinearLayoutManagerEx.com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx__scrollHorizontallyBy$___twin___(i, recycler, state);
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public static int com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return exposeLinearLayoutManagerEx.com_alibaba_android_vlayout_ExposeLinearLayoutManagerEx__scrollVerticallyBy$___twin___(i, recycler, state);
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    private int fixLayoutEndGapExpose(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int endAfterPadding;
        int endAfterPadding2 = this.mOrientationHelper.getEndAfterPadding() - i;
        if (endAfterPadding2 > 0) {
            int i2 = -scrollInternalBy(-endAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (endAfterPadding = this.mOrientationHelper.getEndAfterPadding() - i3) > 0) {
                this.mOrientationHelper.offsetChildren(endAfterPadding);
                return endAfterPadding + i2;
            }
            return i2;
        }
        return 0;
    }

    private int fixLayoutStartGapExpose(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int startAfterPadding;
        int startAfterPadding2 = i - this.mOrientationHelper.getStartAfterPadding();
        if (startAfterPadding2 > 0) {
            int i2 = -scrollInternalBy(startAfterPadding2, recycler, state);
            int i3 = i + i2;
            if (z && (startAfterPadding = i3 - this.mOrientationHelper.getStartAfterPadding()) > 0) {
                this.mOrientationHelper.offsetChildren(-startAfterPadding);
                return i2 - startAfterPadding;
            }
            return i2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iConvertFocusDirectionToLayoutDirectionExpose;
        View viewMyFindReferenceChildClosestToEnd;
        View childClosestToEndExpose;
        myResolveShouldLayoutReverse();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirectionExpose = convertFocusDirectionToLayoutDirectionExpose(i)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirectionExpose == -1) {
            viewMyFindReferenceChildClosestToEnd = myFindReferenceChildClosestToStart(state);
        } else {
            viewMyFindReferenceChildClosestToEnd = myFindReferenceChildClosestToEnd(state);
        }
        if (viewMyFindReferenceChildClosestToEnd == null) {
            return null;
        }
        ensureLayoutStateExpose();
        updateLayoutStateExpose(iConvertFocusDirectionToLayoutDirectionExpose, (int) (this.mOrientationHelper.getTotalSpace() * 0.33f), false, state);
        LayoutState layoutState = this.mLayoutState;
        layoutState.mScrollingOffset = Integer.MIN_VALUE;
        layoutState.mRecycle = false;
        layoutState.mOnRefresLayout = false;
        fill(recycler, layoutState, state, true);
        if (iConvertFocusDirectionToLayoutDirectionExpose == -1) {
            childClosestToEndExpose = getChildClosestToStartExpose();
        } else {
            childClosestToEndExpose = getChildClosestToEndExpose();
        }
        if (childClosestToEndExpose == viewMyFindReferenceChildClosestToEnd || !childClosestToEndExpose.isFocusable()) {
            return null;
        }
        return childClosestToEndExpose;
    }

    private void layoutForPredictiveAnimationsExpose(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        if (state.willRunPredictiveAnimations() && getChildCount() != 0 && !state.isPreLayout() && supportsPredictiveItemAnimations()) {
            List<RecyclerView.ViewHolder> scrapList = recycler.getScrapList();
            int size = scrapList.size();
            int position = getPosition(getChildAt(0));
            int i5 = 0;
            int decoratedMeasurement = 0;
            int decoratedMeasurement2 = 0;
            while (true) {
                i3 = -1;
                if (i5 >= size) {
                    break;
                }
                RecyclerView.ViewHolder viewHolder = scrapList.get(i5);
                if (viewHolder.getPosition() < position) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.mShouldReverseLayoutExpose) {
                    decoratedMeasurement += this.mOrientationHelper.getDecoratedMeasurement(viewHolder.itemView);
                } else {
                    decoratedMeasurement2 += this.mOrientationHelper.getDecoratedMeasurement(viewHolder.itemView);
                }
                i5++;
            }
            this.mLayoutState.mScrapList = scrapList;
            if (decoratedMeasurement > 0) {
                updateLayoutStateToFillStartExpose(getPosition(getChildClosestToStartExpose()), i);
                LayoutState layoutState = this.mLayoutState;
                layoutState.mExtra = decoratedMeasurement;
                layoutState.mAvailable = 0;
                int i6 = layoutState.mCurrentPosition;
                if (this.mShouldReverseLayoutExpose) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                layoutState.mCurrentPosition = i6 + i4;
                layoutState.mOnRefresLayout = true;
                fill(recycler, layoutState, state, false);
            }
            if (decoratedMeasurement2 > 0) {
                updateLayoutStateToFillEndExpose(getPosition(getChildClosestToEndExpose()), i2);
                LayoutState layoutState2 = this.mLayoutState;
                layoutState2.mExtra = decoratedMeasurement2;
                layoutState2.mAvailable = 0;
                int i7 = layoutState2.mCurrentPosition;
                if (!this.mShouldReverseLayoutExpose) {
                    i3 = 1;
                }
                layoutState2.mCurrentPosition = i7 + i3;
                layoutState2.mOnRefresLayout = true;
                fill(recycler, layoutState2, state, false);
            }
            this.mLayoutState.mScrapList = null;
        }
    }

    public int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z) {
        int i = layoutState.mAvailable;
        int i2 = layoutState.mScrollingOffset;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                layoutState.mScrollingOffset = i2 + i;
            }
            recycleByLayoutStateExpose(recycler, layoutState);
        }
        int i3 = layoutState.mAvailable + layoutState.mExtra;
        layoutState.mRemainingSpace = i3;
        boolean z2 = false;
        while (i3 > 0 && hasMore(layoutState, state)) {
            this.layoutChunkResultCache.resetInternal();
            layoutState.mRemainingSpace = i3;
            layoutChunk(recycler, state, layoutState, this.layoutChunkResultCache);
            LayoutChunkResult layoutChunkResult = this.layoutChunkResultCache;
            if (!layoutChunkResult.mFinished) {
                layoutState.mOffset += layoutChunkResult.mConsumed * layoutState.mLayoutDirection;
                if (!layoutChunkResult.mIgnoreConsumed || this.mLayoutState.mScrapList != null || !state.isPreLayout()) {
                    int i4 = layoutState.mAvailable;
                    int i5 = this.layoutChunkResultCache.mConsumed;
                    layoutState.mAvailable = i4 - i5;
                    i3 -= i5;
                }
                int i6 = layoutState.mScrollingOffset;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + this.layoutChunkResultCache.mConsumed;
                    layoutState.mScrollingOffset = i7;
                    int i8 = layoutState.mAvailable;
                    if (i8 < 0) {
                        layoutState.mScrollingOffset = i7 + i8;
                    }
                    recycleByLayoutStateExpose(recycler, layoutState);
                }
                if (z && this.layoutChunkResultCache.mFocusable) {
                    break;
                }
                z2 = true;
            } else {
                break;
            }
        }
        if (z2) {
            updateCardLayoutInfo();
        }
        layoutState.mRemainingSpace = 0;
        return i - layoutState.mAvailable;
    }

    public void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        boolean z;
        int paddingTop;
        int decoratedMeasurementInOther;
        int paddingLeft;
        int decoratedMeasurementInOther2;
        boolean z2;
        View next = layoutState.next(recycler);
        if (next == null) {
            layoutChunkResult.mFinished = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) next.getLayoutParams();
        if (layoutState.mScrapList == null) {
            boolean z3 = this.mShouldReverseLayoutExpose;
            if (layoutState.mLayoutDirection == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3 == z2) {
                addView(next);
            } else {
                addView(next, 0);
            }
        } else {
            boolean z4 = this.mShouldReverseLayoutExpose;
            if (layoutState.mLayoutDirection == -1) {
                z = true;
            } else {
                z = false;
            }
            if (z4 == z) {
                addDisappearingView(next);
            } else {
                addDisappearingView(next, 0);
            }
        }
        measureChildWithMargins(next, 0, 0);
        layoutChunkResult.mConsumed = this.mOrientationHelper.getDecoratedMeasurement(next);
        if (getOrientation() == 1) {
            if (isLayoutRTL()) {
                decoratedMeasurementInOther2 = getWidth() - getPaddingRight();
                paddingLeft = decoratedMeasurementInOther2 - this.mOrientationHelper.getDecoratedMeasurementInOther(next);
            } else {
                paddingLeft = getPaddingLeft();
                decoratedMeasurementInOther2 = this.mOrientationHelper.getDecoratedMeasurementInOther(next) + paddingLeft;
            }
            if (layoutState.mLayoutDirection == -1) {
                decoratedMeasurementInOther = layoutState.mOffset;
                paddingTop = decoratedMeasurementInOther - layoutChunkResult.mConsumed;
            } else {
                paddingTop = layoutState.mOffset;
                decoratedMeasurementInOther = layoutChunkResult.mConsumed + paddingTop;
            }
        } else {
            paddingTop = getPaddingTop();
            decoratedMeasurementInOther = this.mOrientationHelper.getDecoratedMeasurementInOther(next) + paddingTop;
            if (layoutState.mLayoutDirection == -1) {
                decoratedMeasurementInOther2 = layoutState.mOffset;
                paddingLeft = decoratedMeasurementInOther2 - layoutChunkResult.mConsumed;
            } else {
                paddingLeft = layoutState.mOffset;
                decoratedMeasurementInOther2 = layoutChunkResult.mConsumed + paddingLeft;
            }
        }
        layoutDecorated(next, paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop, decoratedMeasurementInOther2 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, decoratedMeasurementInOther - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            layoutChunkResult.mIgnoreConsumed = true;
        }
        layoutChunkResult.mFocusable = next.isFocusable();
    }

    public void updateLayoutStateExpose(int i, int i2, boolean z, RecyclerView.State state) {
        int startAfterPadding;
        int clipScrollSpaceToGraduallyLayoutDirection;
        boolean z2;
        int i3;
        int i4 = 1;
        if (CachalotLayoutHelperCodeAB.runNewCode) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            calculateExtraLayoutSpace(state, iArr);
            int iMax = Math.max(0, this.mReusableIntPair[0]);
            int iMax2 = Math.max(0, this.mReusableIntPair[1]);
            if (i == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            LayoutState layoutState = this.mLayoutState;
            if (z2) {
                i3 = iMax2;
            } else {
                i3 = iMax;
            }
            layoutState.mExtra = i3;
            if (!z2) {
                iMax = iMax2;
            }
            layoutState.mNoRecycleSpace = iMax;
        } else {
            this.mLayoutState.mExtra = getExtraLayoutSpace(state);
        }
        LayoutState layoutState2 = this.mLayoutState;
        layoutState2.mLayoutDirection = i;
        int i5 = -1;
        if (i == 1) {
            layoutState2.mExtra += this.mOrientationHelper.getEndPadding();
            View childClosestToEndExpose = getChildClosestToEndExpose();
            LayoutState layoutState3 = this.mLayoutState;
            if (!this.mShouldReverseLayoutExpose) {
                i5 = 1;
            }
            layoutState3.mItemDirection = i5;
            int position = getPosition(childClosestToEndExpose);
            LayoutState layoutState4 = this.mLayoutState;
            layoutState3.mCurrentPosition = position + layoutState4.mItemDirection;
            layoutState4.mOffset = this.mOrientationHelper.getDecoratedEnd(childClosestToEndExpose) + computeAlignOffset(childClosestToEndExpose, true, false);
            startAfterPadding = this.mLayoutState.mOffset - this.mOrientationHelper.getEndAfterPadding();
            GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard = GraduallyRenderCardEx.tryGetGraduallyRenderCard(childClosestToEndExpose);
            if (graduallyRenderCardTryGetGraduallyRenderCard != null) {
                clipScrollSpaceToGraduallyLayoutDirection = graduallyRenderCardTryGetGraduallyRenderCard.getClipScrollSpaceToGraduallyLayoutDirection();
                startAfterPadding -= clipScrollSpaceToGraduallyLayoutDirection;
            }
        } else {
            View childClosestToStartExpose = getChildClosestToStartExpose();
            this.mLayoutState.mExtra += this.mOrientationHelper.getStartAfterPadding();
            LayoutState layoutState5 = this.mLayoutState;
            if (!this.mShouldReverseLayoutExpose) {
                i4 = -1;
            }
            layoutState5.mItemDirection = i4;
            int position2 = getPosition(childClosestToStartExpose);
            LayoutState layoutState6 = this.mLayoutState;
            layoutState5.mCurrentPosition = position2 + layoutState6.mItemDirection;
            layoutState6.mOffset = this.mOrientationHelper.getDecoratedStart(childClosestToStartExpose) + computeAlignOffset(childClosestToStartExpose, false, false);
            startAfterPadding = (-this.mLayoutState.mOffset) + this.mOrientationHelper.getStartAfterPadding();
            GraduallyRenderCard graduallyRenderCardTryGetGraduallyRenderCard2 = GraduallyRenderCardEx.tryGetGraduallyRenderCard(childClosestToStartExpose);
            if (graduallyRenderCardTryGetGraduallyRenderCard2 != null) {
                clipScrollSpaceToGraduallyLayoutDirection = graduallyRenderCardTryGetGraduallyRenderCard2.getClipScrollSpaceToGraduallyLayoutDirection();
                startAfterPadding -= clipScrollSpaceToGraduallyLayoutDirection;
            }
        }
        LayoutState layoutState7 = this.mLayoutState;
        layoutState7.mAvailable = i2;
        if (z) {
            layoutState7.mAvailable = i2 - startAfterPadding;
        }
        layoutState7.mScrollingOffset = startAfterPadding;
    }
}
