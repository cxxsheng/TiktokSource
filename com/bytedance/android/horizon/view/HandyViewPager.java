package com.bytedance.android.horizon.view;

import X.C1659240tAd;
import X.C1664120tIV;
import X.C2286811EWe;
import X.C2286831EWg;
import X.C2286841EWh;
import X.C2286851EWi;
import X.C2286861EWj;
import X.C2286871EWk;
import X.InterfaceC1661020tDV;
import X.InterfaceC1664830tJe;
import X.InterpolatorC2286881EWl;
import X.RunnableC2286821EWf;
import Y.AComparatorS98S0000000_49;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosFpsOptAB;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class HandyViewPager extends ViewGroup {
    public static final int[] C1 = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 H1 = new AComparatorS98S0000000_49(3);
    public static final InterpolatorC2286881EWl L1 = new Interpolator() { // from class: X.1EWl
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final C2286831EWg P1 = new Comparator<View>() { // from class: X.1EWg
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            C2286811EWe c2286811EWe = (C2286811EWe) view.getLayoutParams();
            C2286811EWe c2286811EWe2 = (C2286811EWe) view2.getLayoutParams();
            boolean z = c2286811EWe.LIZ;
            if (z != c2286811EWe2.LIZ) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return c2286811EWe.LJ - c2286811EWe2.LJ;
        }
    };
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public VelocityTracker H;
    public int H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f5550J;
    public int K;
    public int L;
    public ArrayList<View> L0;
    public boolean M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public EdgeEffect f5551O;
    public EdgeEffect P;
    public float P0;
    public boolean Q;
    public boolean R;
    public int S;
    public List<ViewPager.OnPageChangeListener> T;
    public ViewPager.OnPageChangeListener U;
    public InterfaceC1664830tJe V;
    public float V0;
    public int W;
    public int a;
    public final ArrayList<C2286841EWh> b;
    public float b1;
    public final C2286841EWh c;
    public final Rect d;
    public PagerAdapter e;
    public int f;
    public int g;
    public int g1;
    public Parcelable h;
    public ClassLoader i;
    public Scroller j;
    public boolean k;
    public C2286861EWj l;

    /* renamed from: m, reason: collision with root package name */
    public int f5552m;
    public Drawable n;
    public int o;
    public int p;
    public final RunnableC2286821EWf p1;
    public float q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5553t;
    public boolean u;
    public int u1;
    public boolean v;
    public C2286871EWk v1;
    public int w;
    public boolean x;
    public final List<InterfaceC1661020tDV> x1;
    public boolean y;
    public boolean y1;
    public int z;

    /* loaded from: classes43.dex */
    public @interface DecorView {
    }

    public final boolean LIZJ() {
        return this.M;
    }

    public PagerAdapter getAdapter() {
        return this.e;
    }

    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.f5552m;
    }

    public final void LJJ() throws Resources.NotFoundException {
        LJJI(this.f);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2286811EWe();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q = true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final boolean LJIJJ() {
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null && this.f < pagerAdapter.getCount() - 1) {
            LJJIIJZLJL(this.f + 1, true);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public View getCurrentView() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C2286841EWh c2286841EWhLJIILL = LJIILL(childAt);
            if (c2286841EWhLJIILL != null && c2286841EWhLJIILL.LIZIZ == this.f) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.p1);
        Scroller scroller = this.j;
        if (scroller != null && !scroller.isFinished()) {
            this.j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null) {
            savedState.b = pagerAdapter.saveState();
        }
        return savedState;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EKX
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new HandyViewPager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new HandyViewPager.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final HandyViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new HandyViewPager.SavedState(parcel, classLoader);
            }
        };
        public int a;
        public Parcelable b;
        public final ClassLoader c;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            sb.append(this.a);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EWl] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EWg] */
    static {
        try {
            PagerAdapter.class.getDeclaredField("mViewPagerObserver").setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hor.v.HandyViewPager", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    private boolean LJJIII() {
        this.G = -1;
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        this.f5551O.onRelease();
        this.P.onRelease();
        if (!this.f5551O.isFinished() && !this.P.isFinished()) {
            return false;
        }
        return true;
    }

    private void LJJIJIIJI() {
        if (this.H0 != 0) {
            ArrayList<View> arrayList = this.L0;
            if (arrayList == null) {
                this.L0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.L0.add(getChildAt(i));
            }
            Collections.sort(this.L0, P1);
        }
    }

    public final boolean LIZLLL() {
        if (this.x) {
            return false;
        }
        this.M = true;
        setScrollState(1);
        this.C = 0.0f;
        this.E = 0.0f;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker == null) {
            this.H = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.H.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.N = jUptimeMillis;
        return true;
    }

    public final void LJ() throws Resources.NotFoundException {
        if (this.M) {
            if (this.e != null) {
                VelocityTracker velocityTracker = this.H;
                velocityTracker.computeCurrentVelocity(1000, this.f5550J);
                int xVelocity = (int) velocityTracker.getXVelocity(this.G);
                this.v = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C2286841EWh c2286841EWhLJIILLIIL = LJIILLIIL();
                LJJIIZ(LJIIL(c2286841EWhLJIILLIIL.LIZIZ, ((scrollX / clientWidth) - c2286841EWhLJIILLIIL.LJ) / c2286841EWhLJIILLIIL.LIZLLL, xVelocity, (int) (this.C - this.E)), true, true, xVelocity);
            }
            this.x = false;
            this.y = false;
            VelocityTracker velocityTracker2 = this.H;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.H = null;
            }
            this.M = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final C2286841EWh LJIILLIIL() {
        float scrollX;
        float f;
        int i;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
            f = this.f5552m / clientWidth;
        } else {
            scrollX = 0.0f;
            f = 0.0f;
        }
        C2286841EWh c2286841EWh = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.b.size()) {
            C2286841EWh c2286841EWh2 = this.b.get(i2);
            if (!z && c2286841EWh2.LIZIZ != (i = i3 + 1)) {
                c2286841EWh2 = this.c;
                c2286841EWh2.LJ = f2 + f3 + f;
                c2286841EWh2.LIZIZ = i;
                c2286841EWh2.LIZLLL = this.e.getPageWidth(i);
                i2--;
            }
            f2 = c2286841EWh2.LJ;
            float f4 = c2286841EWh2.LIZLLL + f2 + f;
            if (!z && scrollX < f2) {
                return c2286841EWh;
            }
            if (scrollX >= f4 && i2 != this.b.size() - 1) {
                i3 = c2286841EWh2.LIZIZ;
                f3 = c2286841EWh2.LIZLLL;
                i2++;
                z = false;
                c2286841EWh = c2286841EWh2;
            } else {
                return c2286841EWh2;
            }
        }
        return c2286841EWh;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.k = true;
        if (!this.j.isFinished() && this.j.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.j.getCurrX();
            int currY = this.j.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIJJLI(currX)) {
                    this.j.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJIIJ(true);
    }

    public final void LJIIJJI() throws Resources.NotFoundException {
        boolean z;
        int count = this.e.getCount();
        this.a = count;
        if (this.b.size() < (this.w * 2) + 1 && this.b.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.f;
        int i = 0;
        boolean z2 = false;
        while (i < this.b.size()) {
            C2286841EWh c2286841EWh = this.b.get(i);
            int itemPosition = this.e.getItemPosition(c2286841EWh.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.b.remove(i);
                    i--;
                    if (!z2) {
                        this.e.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.e.destroyItem((ViewGroup) this, c2286841EWh.LIZIZ, c2286841EWh.LIZ);
                    int i2 = this.f;
                    if (i2 == c2286841EWh.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2286841EWh.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.f) {
                            iMax = itemPosition;
                        }
                        c2286841EWh.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.e.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.b, H1);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C2286811EWe c2286811EWe = (C2286811EWe) getChildAt(i4).getLayoutParams();
                if (!c2286811EWe.LIZ) {
                    c2286811EWe.LIZJ = 0.0f;
                }
            }
            LJJIIZ(iMax, false, true, 0);
            requestLayout();
        }
    }

    public void setIsOptOnPageChange(boolean z) {
        this.y1 = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.U = onPageChangeListener;
    }

    public void setScroller(Scroller scroller) {
        this.j = scroller;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setOffscreenPageLimitNoPopulate(int i) {
        if (i < 0) {
            return;
        }
        this.w = i;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C2286811EWe) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2286811EWe(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f5553t) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.v = false;
        LJJIIZ(i, !this.Q, false, 0);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.w) {
            this.w = i;
            LJJ();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f5552m;
        this.f5552m = i;
        int width = getWidth();
        LJJIFFI(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.n) {
            return false;
        }
        return true;
    }

    public final void LJII(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (this.T == null) {
            this.T = new ArrayList();
        }
        this.T.add(onPageChangeListener);
    }

    public final C2286841EWh LJIIZILJ(int i) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            C2286841EWh c2286841EWh = this.b.get(i2);
            if (c2286841EWh.LIZIZ == i) {
                return c2286841EWh;
            }
        }
        return null;
    }

    public final void LJJII(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener instanceof InterfaceC1661020tDV) {
            ((ArrayList) this.x1).remove(onPageChangeListener);
            return;
        }
        List<ViewPager.OnPageChangeListener> list = this.T;
        if (list == null) {
            return;
        }
        ((ArrayList) list).remove(onPageChangeListener);
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    private void LJIILIIL(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.U;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.T;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.T).get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i);
                }
            }
        }
    }

    private void LJIJI(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.C = motionEvent.getX(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final C2286841EWh LJIILL(View view) {
        for (int i = 0; i < this.b.size(); i++) {
            C2286841EWh c2286841EWh = this.b.get(i);
            if (this.e.isViewFromObject(view, c2286841EWh.LIZ)) {
                return c2286841EWh;
            }
        }
        return null;
    }

    public final void LJJIIZI(C1659240tAd c1659240tAd) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (c1659240tAd != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.V != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            z3 = false;
        }
        this.V = c1659240tAd;
        setChildrenDrawingOrderEnabled(z);
        if (z) {
            this.H0 = 2;
            this.W = 2;
        } else {
            this.H0 = 0;
        }
        if (z3) {
            LJJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C2286841EWh c2286841EWhLJIILL;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2286841EWhLJIILL = LJIILL(childAt)) != null && c2286841EWhLJIILL.LIZIZ == this.f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (clientWidth * this.q))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || scrollX >= ((int) (clientWidth * this.r))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2286841EWh c2286841EWhLJIILL;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2286841EWhLJIILL = LJIILL(childAt)) != null && c2286841EWhLJIILL.LIZIZ == this.f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJJIIZ(savedState.a, false, true, 0);
        } else {
            this.g = savedState.a;
            this.h = savedState.b;
            this.i = savedState.c;
        }
    }

    public void setScrollerGap(Long l) {
        if (l.longValue() <= 0) {
            return;
        }
        C2286871EWk c2286871EWk = this.v1;
        if (c2286871EWk == null) {
            this.v1 = new C2286871EWk(l.longValue());
        } else {
            c2286871EWk.LIZLLL = l.longValue();
        }
    }

    private void LJIIJ(boolean z) {
        boolean z2;
        if (this.u1 == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.j.isFinished()) {
                this.j.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int currX = this.j.getCurrX();
                int currY = this.j.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LJIJJLI(currX);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.v = false;
        for (int i = 0; i < this.b.size(); i++) {
            C2286841EWh c2286841EWh = this.b.get(i);
            if (c2286841EWh.LIZJ) {
                c2286841EWh.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.p1);
            } else {
                this.p1.run();
            }
        }
    }

    private boolean LJIJJLI(int i) {
        if (this.b.size() == 0) {
            if (this.Q) {
                return false;
            }
            this.R = false;
            LJIJ(0, 0.0f, 0);
            if (this.R) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2286841EWh c2286841EWhLJIILLIIL = LJIILLIIL();
        int clientWidth = getClientWidth();
        int i2 = this.f5552m;
        int i3 = clientWidth + i2;
        float f = i2;
        float f2 = clientWidth;
        int i4 = c2286841EWhLJIILLIIL.LIZIZ;
        float f3 = ((i / f2) - c2286841EWhLJIILLIIL.LJ) / (c2286841EWhLJIILLIIL.LIZLLL + (f / f2));
        this.R = false;
        LJIJ(i4, f3, (int) (i3 * f3));
        if (this.R) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zLJIIIIZZ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLJIIIIZZ = LJIIIIZZ(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLJIIIIZZ = LJIIIIZZ(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zLJIIIIZZ = LJIJJ();
                    } else {
                        zLJIIIIZZ = LJIIIIZZ(66);
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        int i = this.f;
                        if (i > 0) {
                            LJJIIJZLJL(i - 1, true);
                            return true;
                        }
                        return false;
                    }
                    zLJIIIIZZ = LJIIIIZZ(17);
                }
                if (!zLJIIIIZZ) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public void setScrollState(int i) {
        boolean z;
        int i2;
        if (this.u1 == i) {
            return;
        }
        this.u1 = i;
        if (this.V != null) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (z) {
                    i2 = this.W;
                } else {
                    i2 = 0;
                }
                getChildAt(i3).setLayerType(i2, null);
            }
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.U;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.T;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i4 = 0; i4 < size; i4++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.T).get(i4);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i);
                }
            }
        }
        if (this.x1 != null) {
            for (int i5 = 0; i5 < ((ArrayList) this.x1).size(); i5++) {
                ViewPager.OnPageChangeListener onPageChangeListener3 = (ViewPager.OnPageChangeListener) ((ArrayList) this.x1).get(i5);
                if (onPageChangeListener3 != null) {
                    onPageChangeListener3.onPageScrollStateChanged(i);
                }
            }
        }
    }

    public void setSlideParams(C2286851EWi c2286851EWi) {
        float f = c2286851EWi.LJI;
        if (f > 0.0f) {
            this.P0 = f;
        }
        float f2 = getContext().getResources().getDisplayMetrics().density;
        int i = c2286851EWi.LIZJ;
        if (i > 0) {
            this.I = (int) (i * f2);
        }
        int i2 = c2286851EWi.LIZLLL;
        if (i2 > 0) {
            this.K = (int) (i2 * f2);
        }
        float f3 = c2286851EWi.LJ;
        if (f3 > 0.0f) {
            this.b1 = f3;
        }
        float f4 = c2286851EWi.LJFF;
        if (f4 > 0.0f) {
            this.V0 = f4;
        }
        int i3 = c2286851EWi.LIZIZ;
        if (i3 > 0) {
            this.B = (int) (i3 * f2);
        }
    }

    private boolean LJIL(float f) {
        boolean z;
        boolean z2;
        float f2 = this.C - f;
        this.C = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.q * clientWidth;
        float f4 = this.r * clientWidth;
        boolean z3 = false;
        C2286841EWh c2286841EWh = this.b.get(0);
        ArrayList<C2286841EWh> arrayList = this.b;
        C2286841EWh c2286841EWh2 = arrayList.get(arrayList.size() - 1);
        if (c2286841EWh.LIZIZ != 0) {
            f3 = c2286841EWh.LJ * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c2286841EWh2.LIZIZ != this.e.getCount() - 1) {
            f4 = c2286841EWh2.LJ * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f5551O.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.P.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.C += scrollX - i;
        scrollTo(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        LJIJJLI(i);
        return z3;
    }

    public final void LIZIZ(float f) {
        if (this.M) {
            if (this.e == null) {
                return;
            }
            this.C += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.q * clientWidth;
            float f3 = this.r * clientWidth;
            C2286841EWh c2286841EWh = this.b.get(0);
            C2286841EWh c2286841EWh2 = this.b.get(r1.size() - 1);
            if (c2286841EWh.LIZIZ != 0) {
                f2 = c2286841EWh.LJ * clientWidth;
            }
            if (c2286841EWh2.LIZIZ != this.e.getCount() - 1) {
                f3 = c2286841EWh2.LJ * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.C += scrollX - i;
            scrollTo(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            LJIJJLI(i);
            MotionEvent motionEventObtain = MotionEvent.obtain(this.N, SystemClock.uptimeMillis(), 2, this.C, 0.0f, 0);
            this.H.addMovement(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(int r7) {
        /*
            r6 = this;
            android.view.View r3 = r6.findFocus()
            r5 = 1
            r2 = 0
            if (r3 == r6) goto L29
            if (r3 == 0) goto L2a
            android.view.ViewParent r1 = r3.getParent()
        Le:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            if (r1 == r6) goto L2a
            android.view.ViewParent r1 = r1.getParent()
            goto Le
        L19:
            android.view.ViewParent r1 = r3.getParent()
        L1d:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L29
            r1.getClass()
            android.view.ViewParent r1 = r1.getParent()
            goto L1d
        L29:
            r3 = 0
        L2a:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r4 = r0.findNextFocus(r6, r3, r7)
            r1 = 66
            r0 = 17
            if (r4 == 0) goto L88
            if (r4 == r3) goto L88
            if (r7 != r0) goto L68
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJIILJJIL(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJIILJJIL(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L63
            if (r1 < r0) goto L63
            int r0 = r6.f
            if (r0 <= 0) goto L9f
            int r0 = r0 - r5
            r6.LJJIIJZLJL(r0, r5)
        L58:
            r2 = r5
        L59:
            if (r2 == 0) goto L62
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L62:
            return r2
        L63:
            boolean r2 = r4.requestFocus()
            goto L59
        L68:
            if (r7 != r1) goto L62
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJIILJJIL(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJIILJJIL(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L83
            if (r1 > r0) goto L83
            boolean r2 = r6.LJIJJ()
            goto L59
        L83:
            boolean r2 = r4.requestFocus()
            goto L59
        L88:
            if (r7 == r0) goto L96
            if (r7 == r5) goto L96
            if (r7 == r1) goto L91
            r0 = 2
            if (r7 != r0) goto L62
        L91:
            boolean r2 = r6.LJIJJ()
            goto L59
        L96:
            int r0 = r6.f
            if (r0 <= 0) goto L9f
            int r0 = r0 - r5
            r6.LJJIIJZLJL(r0, r5)
            goto L58
        L9f:
            r5 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.LJIIIIZZ(int):boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hor.v.HandyViewPager", "dra", "java/lang/Exception", ProfileManager.VERSION);
            C1664120tIV.LIZIZ.LIZIZ("HandyViewPager", e.getMessage());
        }
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.e) != null && pagerAdapter.getCount() > 1)) {
            if (!this.f5551O.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.q * width);
                this.f5551O.setSize(height, width);
                zDraw = false | this.f5551O.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.P.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
                this.P.setSize(height2, width2);
                zDraw |= this.P.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.f5551O.finish();
        this.P.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.f5552m > 0 && this.n != null && this.b.size() > 0 && this.e != null) {
            int scrollX = getScrollX();
            float width = getWidth();
            float f2 = this.f5552m / width;
            int i2 = 0;
            C2286841EWh c2286841EWh = this.b.get(0);
            float f3 = c2286841EWh.LJ;
            int size = this.b.size();
            int i3 = this.b.get(size - 1).LIZIZ;
            for (int i4 = c2286841EWh.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2286841EWh.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2286841EWh = this.b.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2286841EWh.LJ;
                    float f5 = c2286841EWh.LIZLLL;
                    f = (f4 + f5) * width;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.e.getPageWidth(i4);
                    f = (f3 + pageWidth) * width;
                    f3 += pageWidth + f2;
                }
                if (this.f5552m + f > scrollX) {
                    this.n.setBounds(Math.round(f), this.o, Math.round(this.f5552m + f), this.p);
                    this.n.draw(canvas);
                }
                if (f > scrollX + r9) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1EWj] */
    public void setAdapter(PagerAdapter pagerAdapter) {
        if (PhotosFpsOptAB.LIZJ) {
            LJJII(JatoBoostLancet.pagerJatoListener);
            LJII(JatoBoostLancet.pagerJatoListener);
            if (JatoBoostLancet.isEnable("setHandyViewPagerAdapter")) {
                PlayerJatoHelper.onViewPagerSetAdapter("setAdapter");
            }
        }
        PagerAdapter pagerAdapter2 = this.e;
        if (pagerAdapter2 != null) {
            LJJIJ(pagerAdapter2, null);
            this.e.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.b.size(); i++) {
                C2286841EWh c2286841EWh = this.b.get(i);
                this.e.destroyItem((ViewGroup) this, c2286841EWh.LIZIZ, c2286841EWh.LIZ);
            }
            this.e.finishUpdate((ViewGroup) this);
            this.b.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C2286811EWe) getChildAt(i2).getLayoutParams()).LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                    i2--;
                }
                i2++;
            }
            this.f = 0;
            scrollTo(0, 0);
        }
        this.e = pagerAdapter;
        this.a = 0;
        if (pagerAdapter != null) {
            if (this.l == null) {
                this.l = new DataSetObserver() { // from class: X.1EWj
                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        this.LIZ.LJIIJJI();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJIIJJI();
                    }
                };
            }
            LJJIJ(this.e, this.l);
            this.v = false;
            boolean z = this.Q;
            this.Q = true;
            this.a = this.e.getCount();
            if (this.g >= 0) {
                this.e.restoreState(this.h, this.i);
                LJJIIZ(this.g, false, true, 0);
                this.g = -1;
                this.h = null;
                this.i = null;
                return;
            }
            if (!z) {
                LJJ();
            } else {
                requestLayout();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00db A[PHI: r2 r11 r14
      0x00db: PHI (r2v15 int) = (r2v14 int), (r2v8 int), (r2v17 int) binds: [B:54:0x00d0, B:51:0x00ba, B:44:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r11v11 int) = (r11v1 int), (r11v10 int), (r11v13 int) binds: [B:54:0x00d0, B:51:0x00ba, B:44:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r14v4 float) = (r14v2 float), (r14v3 float), (r14v1 float) binds: [B:54:0x00d0, B:51:0x00ba, B:44:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0182 A[PHI: r3 r4
      0x0182: PHI (r3v34 float) = (r3v32 float), (r3v33 float), (r3v31 float) binds: [B:91:0x0177, B:88:0x015d, B:81:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0182: PHI (r4v28 int) = (r4v26 int), (r4v27 int), (r4v25 int) binds: [B:91:0x0177, B:88:0x015d, B:81:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.LJJI(int):void");
    }

    public final void LJJIIJZLJL(int i, boolean z) {
        this.v = false;
        LJJIIZ(i, z, false, 0);
    }

    public static void LJJIJ(PagerAdapter pagerAdapter, C2286861EWj c2286861EWj) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = PagerAdapter.class.getDeclaredMethod("setViewPagerObserver", DataSetObserver.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, pagerAdapter, new Object[]{c2286861EWj});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hor.v.HandyViewPager", "setViewPagerObserver", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final C2286841EWh LJI(int i, int i2) {
        C2286841EWh c2286841EWh = new C2286841EWh();
        c2286841EWh.LIZIZ = i;
        c2286841EWh.LIZ = this.e.instantiateItem((ViewGroup) this, i);
        c2286841EWh.LIZLLL = this.e.getPageWidth(i);
        if (i2 >= 0 && i2 < this.b.size()) {
            this.b.add(i2, c2286841EWh);
            return c2286841EWh;
        }
        this.b.add(c2286841EWh);
        return c2286841EWh;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        try {
            if (this.H0 == 2) {
                i2 = (i - 1) - i2;
            }
            return ((C2286811EWe) this.L0.get(i2).getLayoutParams()).LJFF;
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hor.v.HandyViewPager", "gchi1dra3ord", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2286841EWh c2286841EWhLJIILL;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            childCount = -1;
            i3 = -1;
        }
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (c2286841EWhLJIILL = LJIILL(childAt)) != null && c2286841EWhLJIILL.LIZIZ == this.f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    private Rect LJIILJJIL(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        Object parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            View view2 = (View) parent;
            rect.left += view2.getLeft();
            rect.right += view2.getRight();
            rect.top += view2.getTop();
            rect.bottom += view2.getBottom();
            parent = view2.getParent();
        }
        return rect;
    }

    public HandyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        this.c = new C2286841EWh();
        this.d = new Rect();
        this.g = -1;
        this.h = null;
        this.i = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.Q = true;
        this.P0 = 0.5f;
        this.V0 = 0.4f;
        this.b1 = 0.6f;
        this.g1 = 0;
        this.p1 = new RunnableC2286821EWf(this);
        this.u1 = 0;
        this.v1 = null;
        this.x1 = new ArrayList();
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.j = new Scroller(context2, L1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.B = viewConfiguration.getScaledPagingTouchSlop();
        this.I = (int) (400.0f * f);
        this.f5550J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f5551O = new EdgeEffect(context2);
        this.P = new EdgeEffect(context2);
        this.K = (int) (25.0f * f);
        this.L = (int) (2.0f * f);
        this.z = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWZ
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
                PagerAdapter pagerAdapter = this.a.e;
                if (pagerAdapter != null && pagerAdapter.getCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfoCompat.setScrollable(z);
                if (this.a.canScrollHorizontally(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (this.a.canScrollHorizontally(-1)) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
                /*
                    r2 = this;
                    super.onInitializeAccessibilityEvent(r3, r4)
                    java.lang.Class<androidx.viewpager.widget.ViewPager> r0 = androidx.viewpager.widget.ViewPager.class
                    java.lang.String r0 = r0.getName()
                    r4.setClassName(r0)
                    com.bytedance.android.horizon.view.HandyViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L40
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L40
                L19:
                    r4.setScrollable(r0)
                    int r1 = r4.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L3f
                    com.bytedance.android.horizon.view.HandyViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L3f
                    int r0 = r0.getCount()
                    r4.setItemCount(r0)
                    com.bytedance.android.horizon.view.HandyViewPager r0 = r2.a
                    int r0 = r0.f
                    r4.setFromIndex(r0)
                    com.bytedance.android.horizon.view.HandyViewPager r0 = r2.a
                    int r0 = r0.f
                    r4.setToIndex(r0)
                L3f:
                    return
                L40:
                    r0 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWZ.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i != 8192 || !this.a.canScrollHorizontally(-1)) {
                        return false;
                    }
                    HandyViewPager handyViewPager = this.a;
                    handyViewPager.setCurrentItem(handyViewPager.f - 1);
                    return true;
                }
                if (!this.a.canScrollHorizontally(1)) {
                    return false;
                }
                HandyViewPager handyViewPager2 = this.a;
                handyViewPager2.setCurrentItem(handyViewPager2.f + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLY
            public final Rect a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
                if (windowInsetsCompatOnApplyWindowInsets.isConsumed()) {
                    return windowInsetsCompatOnApplyWindowInsets;
                }
                Rect rect = this.a;
                rect.left = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetLeft();
                rect.top = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetTop();
                rect.right = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetRight();
                rect.bottom = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetBottom();
                int childCount = this.b.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(this.b.getChildAt(i), windowInsetsCompatOnApplyWindowInsets);
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C2286811EWe c2286811EWe;
        C2286811EWe c2286811EWe2;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.A = Math.min(measuredWidth / 10, this.z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c2286811EWe2 = (C2286811EWe) childAt.getLayoutParams()) != null && c2286811EWe2.LIZ) {
                int i6 = c2286811EWe2.LIZIZ;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                if (i8 != 48 && i8 != 80) {
                    z = false;
                } else {
                    z = true;
                }
                if (i7 != 3 && i7 != 5) {
                    z2 = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else if (z2) {
                    i3 = 1073741824;
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c2286811EWe2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c2286811EWe2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = measuredHeight;
                    }
                } else {
                    i11 = measuredHeight;
                    i5 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.s = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f5553t = true;
        LJJ();
        this.f5553t = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c2286811EWe = (C2286811EWe) childAt2.getLayoutParams()) == null || !c2286811EWe.LIZ)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c2286811EWe.LIZJ), 1073741824), this.s);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C2286811EWe c2286811EWe = (C2286811EWe) layoutParams;
        boolean z2 = c2286811EWe.LIZ;
        if (view.getClass().getAnnotation(DecorView.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z2 | z;
        c2286811EWe.LIZ = z3;
        if (this.f5553t) {
            if (!z3) {
                c2286811EWe.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2286841EWh c2286841EWhLJIILL;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c2286841EWhLJIILL = LJIILL(childAt)) != null && c2286841EWhLJIILL.LIZIZ == this.f) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (!isFocusable()) {
            return;
        }
        if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(int r12, float r13, int r14) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.LJIJ(int, float, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f5552m;
            LJJIFFI(i, i3, i5, i5);
        }
    }

    private int LJIIL(int i, float f, int i2, int i3) {
        float f2;
        if (Math.abs(i3) > this.K && Math.abs(i2) > this.I) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            if (i >= this.f) {
                f2 = this.V0;
            } else {
                f2 = this.b1;
            }
            i += (int) (f + f2);
        }
        if (this.b.size() > 0) {
            return Math.max(this.b.get(0).LIZIZ, Math.min(i, this.b.get(r1.size() - 1).LIZIZ));
        }
        return i;
    }

    private void LJJIFFI(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.b.isEmpty()) {
            if (!this.j.isFinished()) {
                this.j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            return;
        }
        C2286841EWh c2286841EWhLJIIZILJ = LJIIZILJ(this.f);
        if (c2286841EWhLJIIZILJ != null) {
            fMin = Math.min(c2286841EWhLJIIZILJ.LJ, this.r);
        } else {
            fMin = 0.0f;
        }
        int paddingLeft = (int) (fMin * ((i - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft == getScrollX()) {
            return;
        }
        LJIIJ(false);
        scrollTo(paddingLeft, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    public final void LJJIIZ(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.f == i && this.b.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.e.getCount()) {
                i = this.e.getCount() - 1;
            }
            int i3 = this.w;
            int i4 = this.f;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    this.b.get(i5).LIZJ = true;
                }
            }
            if (this.f == i) {
                z3 = false;
            }
            if (this.Q) {
                this.f = i;
                if (z3) {
                    LJIILIIL(i);
                    if (this.x1 != null) {
                        for (int i6 = 0; i6 < ((ArrayList) this.x1).size(); i6++) {
                            InterfaceC1661020tDV interfaceC1661020tDV = (InterfaceC1661020tDV) ((ArrayList) this.x1).get(i6);
                            if (interfaceC1661020tDV != null) {
                                if (this.y1) {
                                    interfaceC1661020tDV.LJLILLLLZI(i);
                                }
                                interfaceC1661020tDV.onPageSelected(i);
                            }
                        }
                    }
                }
                requestLayout();
                return;
            }
            LJJI(i);
            LJJIIJ(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    private void LJJIIJ(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int clientWidth;
        int scrollX;
        int iAbs;
        C2286841EWh c2286841EWhLJIIZILJ = LJIIZILJ(i);
        if (c2286841EWhLJIIZILJ != null) {
            clientWidth = (int) (getClientWidth() * Math.max(this.q, Math.min(c2286841EWhLJIIZILJ.LJ, this.r)));
        } else {
            clientWidth = 0;
        }
        if (z) {
            boolean z3 = true;
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.j;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.k) {
                        scrollX = this.j.getCurrX();
                    } else {
                        scrollX = this.j.getStartX();
                    }
                    this.j.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int i3 = clientWidth - scrollX;
                int i4 = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i3 == 0 && i4 == 0) {
                    LJIIJ(false);
                    LJJ();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth2 = getClientWidth();
                    float f = clientWidth2;
                    float f2 = clientWidth2 / 2;
                    float fSin = f2 + (((float) Math.sin((Math.min(1.0f, (Math.abs(i3) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2);
                    int iAbs2 = Math.abs(i2);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i3) / ((f * this.e.getPageWidth(this.f)) + this.f5552m)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, 600);
                    this.k = false;
                    this.j.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i3, i4, iMin);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2) {
                LJIILIIL(i);
                if (this.x1 != null) {
                    if (this.u1 != 2) {
                        z3 = false;
                    }
                    for (int i5 = 0; i5 < ((ArrayList) this.x1).size(); i5++) {
                        InterfaceC1661020tDV interfaceC1661020tDV = (InterfaceC1661020tDV) ((ArrayList) this.x1).get(i5);
                        if (interfaceC1661020tDV != null) {
                            if (!z3 && this.y1) {
                                interfaceC1661020tDV.LJLILLLLZI(i);
                                interfaceC1661020tDV.onPageSelected(i);
                            } else if (this.y1) {
                                interfaceC1661020tDV.LJLILLLLZI(i);
                            } else {
                                interfaceC1661020tDV.onPageSelected(i);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (z2) {
            LJIILIIL(i);
            if (this.x1 != null) {
                for (int i6 = 0; i6 < ((ArrayList) this.x1).size(); i6++) {
                    InterfaceC1661020tDV interfaceC1661020tDV2 = (InterfaceC1661020tDV) ((ArrayList) this.x1).get(i6);
                    if (interfaceC1661020tDV2 != null) {
                        if (this.y1) {
                            interfaceC1661020tDV2.LJLILLLLZI(i);
                        }
                        interfaceC1661020tDV2.onPageSelected(i);
                    }
                }
            }
            this.g1 = this.f;
        }
        LJIIJ(false);
        scrollTo(clientWidth, 0);
        LJIJJLI(clientWidth);
    }

    public final boolean LJIIIZ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= childAt.getTop() && i4 < childAt.getBottom() && LJIIIZ(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r16, int r17, int r18, int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HandyViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
