package androidx.viewpager2.widget;

import X.AbstractC2277061Dxl;
import X.AbstractC2281091EAe;
import X.C0XN6;
import X.C0XNL;
import X.C1075680dzP;
import X.C1EAS;
import X.C1EAT;
import X.C2281111EAg;
import X.C2281131EAi;
import X.C2281161EAl;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.StatefulAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class ViewPager2 extends ViewGroup {
    public static boolean sFeatureEnhancedA11yEnabled = true;
    public AbstractC2281091EAe mAccessibilityProvider;
    public int mCurrentItem;
    public RecyclerView.AdapterDataObserver mCurrentItemDataSetChangeObserver;
    public boolean mCurrentItemDirty;
    public C0XN6 mExternalPageChangeCallbacks;
    public C2281111EAg mFakeDragger;
    public LinearLayoutManager mLayoutManager;
    public int mOffscreenPageLimit;
    public C0XN6 mPageChangeEventDispatcher;
    public C1075680dzP mPageTransformerAdapter;
    public PagerSnapHelper mPagerSnapHelper;
    public Parcelable mPendingAdapterState;
    public int mPendingCurrentItem;
    public RecyclerView mRecyclerView;
    public RecyclerView.ItemAnimator mSavedItemAnimator;
    public boolean mSavedItemAnimatorPresent;
    public C1EAS mScrollEventAdapter;
    public final Rect mTmpChildRect;
    public final Rect mTmpContainerRect;
    public boolean mUserInputEnabled;

    /* loaded from: classes6.dex */
    public static abstract class OnPageChangeCallback {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
        }
    }

    /* loaded from: classes18.dex */
    public interface PageTransformer {
        void transformPage(View view, float f);
    }

    public static void androidx_recyclerview_widget_RecyclerView_fork_by_sceneContext_setId(RecyclerView recyclerView, int i) {
        recyclerView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "androidx.viewpager2.widget.ViewPager2.initialize()");
    }

    public boolean androidx_viewpager2_widget_ViewPager2__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_viewpager2_widget_ViewPager2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getCurrentItem() {
        return this.mCurrentItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public boolean isUserInputEnabled() {
        return this.mUserInputEnabled;
    }

    private RecyclerView.OnChildAttachStateChangeListener enforceChildFillListener() {
        return new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0B7A
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (marginLayoutParams.width == -1 && marginLayoutParams.height == -1) {
                } else {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        };
    }

    public RecyclerView.Adapter getAdapter() {
        return this.mRecyclerView.getAdapter();
    }

    public int getItemDecorationCount() {
        return this.mRecyclerView.getItemDecorationCount();
    }

    public int getOrientation() {
        return this.mLayoutManager.getOrientation();
    }

    public int getScrollState() {
        return this.mScrollEventAdapter.f;
    }

    public void invalidateItemDecorations() {
        this.mRecyclerView.invalidateItemDecorations();
    }

    public boolean isFakeDragging() {
        return this.mFakeDragger.LIZIZ.f4770m;
    }

    public boolean isRtl() {
        if (this.mLayoutManager.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public class RecyclerViewImpl extends RecyclerView {
        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            AbstractC2281091EAe abstractC2281091EAe = ViewPager2.this.mAccessibilityProvider;
            abstractC2281091EAe.getClass();
            if (abstractC2281091EAe instanceof C2281131EAi) {
                return ViewPager2.this.mAccessibilityProvider.LJIIJJI();
            }
            return super.getAccessibilityClassName();
        }

        public boolean androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
            if (ViewPager2.this.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }

        public boolean androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl__onTouchEvent$___twin___(MotionEvent motionEvent) {
            if (ViewPager2.this.isUserInputEnabled() && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.mCurrentItem);
            accessibilityEvent.setToIndex(ViewPager2.this.mCurrentItem);
            ViewPager2.this.mAccessibilityProvider.onRvInitializeAccessibilityEvent(accessibilityEvent);
        }

        public RecyclerViewImpl(Context context) {
            super(context);
        }

        public static boolean androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(RecyclerViewImpl recyclerViewImpl, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(recyclerViewImpl.androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl__onInterceptTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZIZ(zBooleanValue, motionEvent, recyclerViewImpl);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public static boolean androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RecyclerViewImpl recyclerViewImpl, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(recyclerViewImpl.androidx_viewpager2_widget_ViewPager2$RecyclerViewImpl__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, recyclerViewImpl);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        AbstractC2281091EAe abstractC2281091EAe = this.mAccessibilityProvider;
        abstractC2281091EAe.getClass();
        if (abstractC2281091EAe instanceof C2281161EAl) {
            return this.mAccessibilityProvider.LJ();
        }
        return super.getAccessibilityClassName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void restorePendingState() {
        RecyclerView.Adapter adapter;
        if (this.mPendingCurrentItem == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).restoreState(parcelable);
            }
            this.mPendingAdapterState = null;
        }
        int iMax = Math.max(0, Math.min(this.mPendingCurrentItem, adapter.getItemCount() - 1));
        this.mCurrentItem = iMax;
        this.mPendingCurrentItem = -1;
        this.mRecyclerView.scrollToPosition(iMax);
        this.mAccessibilityProvider.LJIIJ();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.mRecyclerView;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.mRecyclerView.getId();
        int i = this.mPendingCurrentItem;
        if (i == -1) {
            i = this.mCurrentItem;
        }
        savedState.b = i;
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            savedState.c = parcelable;
        } else {
            Object adapter = this.mRecyclerView.getAdapter();
            if (adapter instanceof StatefulAdapter) {
                savedState.c = ((StatefulAdapter) adapter).saveState();
                return savedState;
            }
        }
        return savedState;
    }

    public void requestTransform() {
        if (this.mPageTransformerAdapter.b == null) {
            return;
        }
        C1EAS c1eas = this.mScrollEventAdapter;
        c1eas.LLJJJJLIIL();
        C1EAT c1eat = c1eas.g;
        double d = c1eat.LIZ + c1eat.LIZIZ;
        int i = (int) d;
        float f = (float) (d - i);
        this.mPageTransformerAdapter.onPageScrolled(i, f, Math.round(getPageSize() * f));
    }

    public void snapToPage() {
        View viewFindSnapView = this.mPagerSnapHelper.findSnapView(this.mLayoutManager);
        if (viewFindSnapView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.mPagerSnapHelper.calculateDistanceToFinalSnap(this.mLayoutManager, viewFindSnapView);
        int i = iArrCalculateDistanceToFinalSnap[0];
        if (i != 0 || iArrCalculateDistanceToFinalSnap[1] != 0) {
            this.mRecyclerView.smoothScrollBy(i, iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    public void updateCurrentItem() {
        PagerSnapHelper pagerSnapHelper = this.mPagerSnapHelper;
        if (pagerSnapHelper != null) {
            View viewFindSnapView = pagerSnapHelper.findSnapView(this.mLayoutManager);
            if (viewFindSnapView == null) {
                return;
            }
            int position = this.mLayoutManager.getPosition(viewFindSnapView);
            if (position != this.mCurrentItem && getScrollState() == 0) {
                this.mPageChangeEventDispatcher.onPageSelected(position);
            }
            this.mCurrentItemDirty = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public boolean beginFakeDrag() {
        C2281111EAg c2281111EAg = this.mFakeDragger;
        if (c2281111EAg.LIZIZ.f == 1) {
            return false;
        }
        c2281111EAg.LJI = 0;
        c2281111EAg.LJFF = 0;
        c2281111EAg.LJII = SystemClock.uptimeMillis();
        VelocityTracker velocityTracker = c2281111EAg.LIZLLL;
        if (velocityTracker == null) {
            c2281111EAg.LIZLLL = VelocityTracker.obtain();
            c2281111EAg.LJ = ViewConfiguration.get(c2281111EAg.LIZ.getContext()).getScaledMaximumFlingVelocity();
        } else {
            velocityTracker.clear();
        }
        C1EAS c1eas = c2281111EAg.LIZIZ;
        c1eas.e = 4;
        c1eas.LLJJJJJIL(true);
        if (c2281111EAg.LIZIZ.f != 0) {
            c2281111EAg.LIZJ.stopScroll();
        }
        long j = c2281111EAg.LJII;
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 0, 0.0f, 0.0f, 0);
        c2281111EAg.LIZLLL.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public boolean endFakeDrag() {
        C2281111EAg c2281111EAg = this.mFakeDragger;
        C1EAS c1eas = c2281111EAg.LIZIZ;
        if (!c1eas.f4770m) {
            return false;
        }
        int i = c1eas.f;
        c1eas.f4770m = false;
        c1eas.LLJJJJLIIL();
        C1EAT c1eat = c1eas.g;
        if (c1eat.LIZJ == 0) {
            int i2 = c1eat.LIZ;
            if (i2 != c1eas.h) {
                c1eas.LLJJIJIL(i2);
            }
            c1eas.LLJJJIL(0);
            c1eas.LLJJJJ();
        } else {
            c1eas.LLJJJIL(2);
        }
        VelocityTracker velocityTracker = c2281111EAg.LIZLLL;
        velocityTracker.computeCurrentVelocity(1000, c2281111EAg.LJ);
        if (!c2281111EAg.LIZJ.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            c2281111EAg.LIZ.snapToPage();
        }
        return true;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EAu
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new ViewPager2.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new ViewPager2.SavedState(parcel, null);
                }
                return new ViewPager2.SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final ViewPager2.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new ViewPager2.SavedState(parcel, classLoader);
                }
                return new ViewPager2.SavedState(parcel);
            }
        };
        public int a;
        public int b;
        public Parcelable c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readParcelable(null);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.c, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readParcelable(classLoader);
        }
    }

    private void registerCurrentItemDataSetTracker(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    private void unregisterCurrentItemDataSetTracker(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    public void addItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.addItemDecoration(itemDecoration);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.mRecyclerView.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.mRecyclerView.canScrollVertically(i);
    }

    public RecyclerView.ItemDecoration getItemDecorationAt(int i) {
        return this.mRecyclerView.getItemDecorationAt(i);
    }

    public void removeItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.removeItemDecoration(itemDecoration);
    }

    public void removeItemDecorationAt(int i) {
        this.mRecyclerView.removeItemDecorationAt(i);
    }

    public void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    public void setUserInputEnabled(boolean z) {
        this.mUserInputEnabled = z;
        this.mAccessibilityProvider.LJIILL();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.mAccessibilityProvider.LJI(accessibilityNodeInfo);
    }

    public void registerOnPageChangeCallback(OnPageChangeCallback onPageChangeCallback) {
        ((ArrayList) this.mExternalPageChangeCallbacks.a).add(onPageChangeCallback);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.mAccessibilityProvider.LJIIL();
    }

    public void setOrientation(int i) {
        this.mLayoutManager.setOrientation(i);
        this.mAccessibilityProvider.LJIILJJIL();
    }

    public void unregisterOnPageChangeCallback(OnPageChangeCallback onPageChangeCallback) {
        ((ArrayList) this.mExternalPageChangeCallbacks.a).remove(onPageChangeCallback);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mPendingCurrentItem = savedState.b;
        this.mPendingAdapterState = savedState.c;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPager2");
        sb.append(" does not support direct child views");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.mOffscreenPageLimit = i;
        this.mRecyclerView.requestLayout();
    }

    public ViewPager2(Context context) {
        super(context);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new C0XN6();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AbstractC2277061Dxl() { // from class: X.1EAU
            @Override // X.AbstractC2277061Dxl, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                ViewPager2 viewPager2 = this.LIZ;
                viewPager2.mCurrentItemDirty = true;
                viewPager2.mScrollEventAdapter.l = true;
            }

            {
                super(0);
            }
        };
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).a;
            sparseArray.put(this.mRecyclerView.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        restorePendingState();
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.mRecyclerView.getAdapter();
        this.mAccessibilityProvider.LIZLLL(adapter2);
        unregisterCurrentItemDataSetTracker(adapter2);
        this.mRecyclerView.setAdapter(adapter);
        this.mCurrentItem = 0;
        restorePendingState();
        this.mAccessibilityProvider.LIZJ(adapter);
        registerCurrentItemDataSetTracker(adapter);
    }

    public void setPageTransformer(PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.mSavedItemAnimatorPresent) {
                this.mSavedItemAnimator = this.mRecyclerView.getItemAnimator();
                this.mSavedItemAnimatorPresent = true;
            }
            this.mRecyclerView.setItemAnimator(null);
        } else if (this.mSavedItemAnimatorPresent) {
            this.mRecyclerView.setItemAnimator(this.mSavedItemAnimator);
            this.mSavedItemAnimator = null;
            this.mSavedItemAnimatorPresent = false;
        }
        C1075680dzP c1075680dzP = this.mPageTransformerAdapter;
        if (pageTransformer == c1075680dzP.b) {
            return;
        }
        c1075680dzP.b = pageTransformer;
        requestTransform();
    }

    public boolean fakeDragBy(float f) {
        boolean z;
        int i;
        float f2;
        C2281111EAg c2281111EAg = this.mFakeDragger;
        int i2 = 0;
        if (!c2281111EAg.LIZIZ.f4770m) {
            return false;
        }
        float f3 = c2281111EAg.LJFF - f;
        c2281111EAg.LJFF = f3;
        int iRound = Math.round(f3 - c2281111EAg.LJI);
        c2281111EAg.LJI += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c2281111EAg.LIZ.getOrientation() == 0) {
            z = true;
            i = iRound;
        } else {
            z = false;
            i = 0;
            i2 = iRound;
        }
        float f4 = 0.0f;
        if (z) {
            f2 = c2281111EAg.LJFF;
        } else {
            f2 = 0.0f;
            f4 = c2281111EAg.LJFF;
        }
        c2281111EAg.LIZJ.scrollBy(i, i2);
        MotionEvent motionEventObtain = MotionEvent.obtain(c2281111EAg.LJII, jUptimeMillis, 2, f2, f4, 0);
        c2281111EAg.LIZLLL.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void addItemDecoration(RecyclerView.ItemDecoration itemDecoration, int i) {
        this.mRecyclerView.addItemDecoration(itemDecoration, i);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (this.mAccessibilityProvider.LIZIZ(i)) {
            return this.mAccessibilityProvider.LJIIIZ(i, bundle);
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setCurrentItem(int i, boolean z) {
        if (!isFakeDragging()) {
            setCurrentItemInternal(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    public static boolean androidx_viewpager2_widget_ViewPager2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewPager2 viewPager2, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewPager2.androidx_viewpager2_widget_ViewPager2__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewPager2);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setOrientation(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation});
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, new int[]{R.attr.orientation}, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new C0XN6();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AbstractC2277061Dxl() { // from class: X.1EAU
            @Override // X.AbstractC2277061Dxl, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                ViewPager2 viewPager2 = this.LIZ;
                viewPager2.mCurrentItemDirty = true;
                viewPager2.mScrollEventAdapter.l = true;
            }

            {
                super(0);
            }
        };
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.mRecyclerView, i, i2);
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        int measuredState = this.mRecyclerView.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    private void initialize(final Context context, AttributeSet attributeSet) {
        AbstractC2281091EAe c2281161EAl;
        if (sFeatureEnhancedA11yEnabled) {
            c2281161EAl = new C2281161EAl(this);
        } else {
            c2281161EAl = new AbstractC2281091EAe() { // from class: X.1EAi
                @Override // X.AbstractC2281091EAe
                public final CharSequence LJIIJJI() {
                    return "androidx.viewpager.widget.ViewPager";
                }

                @Override // X.AbstractC2281091EAe
                public final boolean LJIIIIZZ(int i) {
                    if (LIZ(i)) {
                        return false;
                    }
                    throw new IllegalStateException();
                }

                @Override // X.AbstractC2281091EAe
                public final boolean LIZ(int i) {
                    if ((i == 8192 || i == 4096) && !this.LIZ.isUserInputEnabled()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC2281091EAe
                public final void LJII(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    if (!this.LIZ.isUserInputEnabled()) {
                        accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                        accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                        accessibilityNodeInfoCompat.setScrollable(false);
                    }
                }
            };
        }
        this.mAccessibilityProvider = c2281161EAl;
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.mRecyclerView = recyclerViewImpl;
        androidx_recyclerview_widget_RecyclerView_fork_by_sceneContext_setId(recyclerViewImpl, ViewCompat.generateViewId());
        this.mRecyclerView.setDescendantFocusability(131072);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: X.1EAf
            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                int offscreenPageLimit = this.a.getOffscreenPageLimit();
                if (offscreenPageLimit == -1) {
                    super.calculateExtraLayoutSpace(state, iArr);
                    return;
                }
                int pageSize = this.a.getPageSize() * offscreenPageLimit;
                iArr[0] = pageSize;
                iArr[1] = pageSize;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
                this.a.mAccessibilityProvider.LJII(accessibilityNodeInfoCompat);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i, Bundle bundle) {
                if (this.a.mAccessibilityProvider.LIZ(i)) {
                    return this.a.mAccessibilityProvider.LJIIIIZZ(i);
                }
                return super.performAccessibilityAction(recycler, state, i, bundle);
            }
        };
        this.mLayoutManager = linearLayoutManager;
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
        this.mRecyclerView.setScrollingTouchSlop(1);
        setOrientation(context, attributeSet);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRecyclerView, new ViewGroup.LayoutParams(-1, -1));
        this.mRecyclerView.addOnChildAttachStateChangeListener(enforceChildFillListener());
        C1EAS c1eas = new C1EAS(this);
        this.mScrollEventAdapter = c1eas;
        this.mFakeDragger = new C2281111EAg(this, c1eas, this.mRecyclerView);
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper() { // from class: X.13vc
            @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                if (this.LIZ.isFakeDragging()) {
                    return null;
                }
                return super.findSnapView(layoutManager);
            }
        };
        this.mPagerSnapHelper = pagerSnapHelper;
        pagerSnapHelper.attachToRecyclerView(this.mRecyclerView);
        this.mRecyclerView.addOnScrollListener(this.mScrollEventAdapter);
        C0XN6 c0xn6 = new C0XN6();
        this.mPageChangeEventDispatcher = c0xn6;
        this.mScrollEventAdapter.a = c0xn6;
        OnPageChangeCallback onPageChangeCallback = new OnPageChangeCallback() { // from class: X.1EAh
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    this.a.updateCurrentItem();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                ViewPager2 viewPager2 = this.a;
                if (viewPager2.mCurrentItem != i) {
                    viewPager2.mCurrentItem = i;
                    viewPager2.mAccessibilityProvider.LJIILIIL();
                }
            }
        };
        OnPageChangeCallback onPageChangeCallback2 = new OnPageChangeCallback() { // from class: X.1EAj
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                this.a.clearFocus();
                if (this.a.hasFocus()) {
                    this.a.mRecyclerView.requestFocus(2);
                }
            }
        };
        ((ArrayList) this.mPageChangeEventDispatcher.a).add(onPageChangeCallback);
        ((ArrayList) this.mPageChangeEventDispatcher.a).add(onPageChangeCallback2);
        this.mAccessibilityProvider.LJFF(this.mRecyclerView);
        C0XN6 c0xn62 = this.mPageChangeEventDispatcher;
        ((ArrayList) c0xn62.a).add(this.mExternalPageChangeCallbacks);
        C1075680dzP c1075680dzP = new C1075680dzP(this.mLayoutManager);
        this.mPageTransformerAdapter = c1075680dzP;
        ((ArrayList) this.mPageChangeEventDispatcher.a).add(c1075680dzP);
        RecyclerView recyclerView = this.mRecyclerView;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public void setCurrentItemInternal(int i, boolean z) {
        int i2;
        int i3;
        RecyclerView.Adapter adapter = getAdapter();
        boolean z2 = false;
        if (adapter == null) {
            if (this.mPendingCurrentItem != -1) {
                this.mPendingCurrentItem = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        final int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i4 = this.mCurrentItem;
        if (iMin == i4 && this.mScrollEventAdapter.f == 0) {
            return;
        }
        if (iMin == i4 && z) {
            return;
        }
        double d = i4;
        this.mCurrentItem = iMin;
        this.mAccessibilityProvider.LJIILIIL();
        C1EAS c1eas = this.mScrollEventAdapter;
        if (c1eas.f != 0) {
            c1eas.LLJJJJLIIL();
            C1EAT c1eat = c1eas.g;
            d = c1eat.LIZ + c1eat.LIZIZ;
        }
        C1EAS c1eas2 = this.mScrollEventAdapter;
        c1eas2.getClass();
        if (z) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        c1eas2.e = i2;
        c1eas2.f4770m = false;
        if (c1eas2.i != iMin) {
            z2 = true;
        }
        c1eas2.i = iMin;
        c1eas2.LLJJJIL(2);
        if (z2) {
            c1eas2.LLJJIJIL(iMin);
        }
        if (!z) {
            this.mRecyclerView.scrollToPosition(iMin);
            return;
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) > 3.0d) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (d2 > d) {
                i3 = iMin - 3;
            } else {
                i3 = iMin + 3;
            }
            recyclerView.scrollToPosition(i3);
            final RecyclerView recyclerView2 = this.mRecyclerView;
            TimonTransmit.android_view_View_post(recyclerView2, new Runnable(recyclerView2, iMin) { // from class: X.10Db
                public CallbackRunnable _d_p;
                public final int a;
                public final RecyclerView b;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.smoothScrollToPosition(this.a);
                }

                {
                    this.a = iMin;
                    this.b = recyclerView2;
                }
            });
            return;
        }
        this.mRecyclerView.smoothScrollToPosition(iMin);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new C0XN6();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AbstractC2277061Dxl() { // from class: X.1EAU
            @Override // X.AbstractC2277061Dxl, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                ViewPager2 viewPager2 = this.LIZ;
                viewPager2.mCurrentItemDirty = true;
                viewPager2.mScrollEventAdapter.l = true;
            }

            {
                super(0);
            }
        };
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new C0XN6();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AbstractC2277061Dxl() { // from class: X.1EAU
            @Override // X.AbstractC2277061Dxl, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                ViewPager2 viewPager2 = this.LIZ;
                viewPager2.mCurrentItemDirty = true;
                viewPager2.mScrollEventAdapter.l = true;
            }

            {
                super(0);
            }
        };
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        this.mTmpContainerRect.left = getPaddingLeft();
        this.mTmpContainerRect.right = (i3 - i) - getPaddingRight();
        this.mTmpContainerRect.top = getPaddingTop();
        this.mTmpContainerRect.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.mTmpContainerRect, this.mTmpChildRect);
        RecyclerView recyclerView = this.mRecyclerView;
        Rect rect = this.mTmpChildRect;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.mCurrentItemDirty) {
            updateCurrentItem();
        }
    }
}
