package com.bytedance.android.livelite;

import X.C1EXF;
import X.C1EXH;
import X.C1EXI;
import X.C1EXJ;
import X.C1EXK;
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
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livelite.LiveVerticalViewPager;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LiveVerticalViewPager extends ViewGroup {
    public static final Field P0;
    public float A;
    public float B;
    public float C;
    public int D;
    public VelocityTracker E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6216J;
    public boolean K;
    public EdgeEffectCompat L;
    public EdgeEffectCompat M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6217O;
    public boolean P;
    public boolean Q;
    public int R;
    public ViewPager.OnPageChangeListener S;
    public Method T;
    public final C1EXI U;
    public int V;
    public int a;
    public final ArrayList<C1EXH> b;
    public final C1EXH c;
    public final Rect d;
    public PagerAdapter e;
    public int f;
    public int g;
    public Parcelable h;
    public ClassLoader i;
    public Scroller j;
    public boolean k;
    public C1EXJ l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f6218m;
    public float n;
    public float o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f6219t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public float z;
    public static final int[] W = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 H0 = new AComparatorS98S0000000_49(4);
    public static final C1EXK L0 = new Interpolator() { // from class: X.1EXK
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    public int getCurrentItem() {
        return this.f;
    }

    public final void LJIILJJIL() throws Resources.NotFoundException {
        LJIILL(this.f);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EXF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final boolean LJIILLIIL() {
        this.D = -1;
        this.u = false;
        this.v = false;
        VelocityTracker velocityTracker = this.E;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.E = null;
        }
        return this.L.onRelease() | this.M.onRelease();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6218m;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.U);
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

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKe
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final LiveVerticalViewPager.SavedState[] newArray(int i) {
                return new LiveVerticalViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final LiveVerticalViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new LiveVerticalViewPager.SavedState(parcel, classLoader);
            }
        });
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

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EXK] */
    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            P0 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv22", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EXH LJIIIIZZ() {
        /*
            r12 = this;
            int r1 = r12.getClientHeight()
            r7 = 0
            if (r1 <= 0) goto L67
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r12)
            float r6 = (float) r0
            float r0 = (float) r1
            float r6 = r6 / r0
            r0 = 0
            if (r1 <= 0) goto L68
            float r5 = (float) r0
            float r0 = (float) r1
            float r5 = r5 / r0
        L14:
            r11 = -1
            r10 = 1
            r9 = 0
            r4 = 0
            r8 = 1
            r0 = 0
        L1a:
            java.util.ArrayList<X.1EXH> r1 = r12.b
            int r1 = r1.size()
            if (r4 >= r1) goto L6b
            java.util.ArrayList<X.1EXH> r1 = r12.b
            java.lang.Object r3 = r1.get(r4)
            X.1EXH r3 = (X.C1EXH) r3
            if (r8 != 0) goto L44
            int r2 = r3.LIZIZ
            int r1 = r11 + 1
            if (r2 == r1) goto L44
            X.1EXH r3 = r12.c
            float r7 = r7 + r0
            float r7 = r7 + r5
            r3.LJ = r7
            r3.LIZIZ = r1
            androidx.viewpager.widget.PagerAdapter r0 = r12.e
            float r0 = r0.getPageWidth(r1)
            r3.LIZLLL = r0
            int r4 = r4 + (-1)
        L44:
            float r7 = r3.LJ
            float r1 = r3.LIZLLL
            float r1 = r1 + r7
            float r1 = r1 + r5
            if (r8 != 0) goto L51
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 >= 0) goto L51
            return r9
        L51:
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 < 0) goto L6a
            java.util.ArrayList<X.1EXH> r0 = r12.b
            int r0 = r0.size()
            int r0 = r0 - r10
            if (r4 == r0) goto L6a
            int r11 = r3.LIZIZ
            float r0 = r3.LIZLLL
            int r4 = r4 + 1
            r8 = 0
            r9 = r3
            goto L1a
        L67:
            r6 = 0
        L68:
            r5 = 0
            goto L14
        L6a:
            return r3
        L6b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.LJIIIIZZ():X.1EXH");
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
                if (!LJIIL(currY)) {
                    this.j.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LIZLLL(true);
    }

    public final void LJ() throws Resources.NotFoundException {
        boolean z;
        int count = this.e.getCount();
        this.a = count;
        if (this.b.size() < (this.f6219t * 2) + 1 && this.b.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.f;
        int i = 0;
        boolean z2 = false;
        while (i < this.b.size()) {
            C1EXH c1exh = this.b.get(i);
            int itemPosition = this.e.getItemPosition(c1exh.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.b.remove(i);
                    i--;
                    if (!z2) {
                        this.e.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.e.destroyItem((ViewGroup) this, c1exh.LIZIZ, c1exh.LIZ);
                    int i2 = this.f;
                    if (i2 == c1exh.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c1exh.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.f) {
                            iMax = itemPosition;
                        }
                        c1exh.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.e.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.b, H0);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EXF c1exf = (C1EXF) getChildAt(i4).getLayoutParams();
                if (!c1exf.LIZ) {
                    c1exf.LIZJ = 0.0f;
                }
            }
            LJIJ(iMax, false, true, 0);
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setCanScroll(boolean z) {
        this.f6216J = z;
    }

    public void setCanScrollByRecord(boolean z) {
        this.K = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.S = onPageChangeListener;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.r != z) {
            this.r = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setCurrentItemWithDefaultVelocity(int i) throws Resources.NotFoundException {
        this.s = false;
        LJIJ(i, true, true, 1);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EXF) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EXF(getContext(), attributeSet);
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.s = false;
        LJIJ(i, !this.P, false, 0);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.f6219t) {
            this.f6219t = i;
            LJIILJJIL();
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    public void setScrollState(int i) {
        if (this.V == i) {
            return;
        }
        this.V = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.S;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f6218m) {
            return false;
        }
        return true;
    }

    public final C1EXH LJIIIZ(int i) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            C1EXH c1exh = this.b.get(i2);
            if (c1exh.LIZIZ == i) {
                return c1exh;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getX();
        motionEvent.getY();
        motionEvent.getAction();
        if (motionEvent.getAction() != 3) {
            motionEvent.getAction();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        try {
            setAdapterInner(pagerAdapter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv22", "setAdapter", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.f6218m = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final C1EXH LJII(View view) {
        for (int i = 0; i < this.b.size(); i++) {
            C1EXH c1exh = this.b.get(i);
            if (this.e.isViewFromObject(view, c1exh.LIZ)) {
                return c1exh;
            }
        }
        return null;
    }

    public final void LJIIJJI(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.D) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.A = MotionEventCompat.getY(motionEvent, i);
            this.D = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.E;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C1EXH c1exhLJII;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c1exhLJII = LJII(childAt)) != null && c1exhLJII.LIZIZ == this.f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.e == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i < 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= ((int) (clientHeight * this.n))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= ((int) (clientHeight * this.o))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1EXH c1exhLJII;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c1exhLJII = LJII(childAt)) != null && c1exhLJII.LIZIZ == this.f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
            LJIJ(savedState.a, false, true, 0);
        } else {
            this.g = savedState.a;
            this.h = savedState.b;
            this.i = savedState.c;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        try {
            if (this.q) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
            } else {
                RemoveViewLancet.addHookInfoIfEnabled(this, view);
                super.removeView(view);
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv22", "remv", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.LIZIZ().e("LiveVerticalViewPager", e);
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.T == null) {
            try {
                this.T = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv22", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.T, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv12.liv22", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        if (this.V == 2) {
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
                    if (currY != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                        LJIIL(currY);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.s = false;
        for (int i = 0; i < this.b.size(); i++) {
            C1EXH c1exh = this.b.get(i);
            if (c1exh.LIZJ) {
                c1exh.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.U);
            } else {
                this.U.run();
            }
        }
    }

    public final boolean LJIIL(int i) {
        if (this.b.size() == 0) {
            if (this.P) {
                return false;
            }
            this.Q = false;
            LJIIJ(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C1EXH c1exhLJIIIIZZ = LJIIIIZZ();
        int clientHeight = getClientHeight();
        float f = clientHeight;
        int i2 = c1exhLJIIIIZZ.LIZIZ;
        float f2 = ((i / f) - c1exhLJIIIIZZ.LJ) / (c1exhLJIIIIZZ.LIZLLL + (0 / f));
        this.Q = false;
        LJIIJ(i2, f2, (int) (clientHeight * f2));
        if (this.Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) throws Resources.NotFoundException {
        boolean zLIZIZ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLIZIZ = LIZIZ(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLIZIZ = LIZIZ(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else {
                        zLIZIZ = LIZIZ(66);
                    }
                } else {
                    zLIZIZ = LIZIZ(17);
                }
                if (!zLIZIZ) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1EXJ] */
    private void setAdapterInner(PagerAdapter pagerAdapter) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.e;
        if (pagerAdapter2 != null) {
            try {
                P0.set(pagerAdapter2, null);
                this.e.startUpdate((ViewGroup) this);
                for (int i = 0; i < this.b.size(); i++) {
                    C1EXH c1exh = this.b.get(i);
                    this.e.destroyItem((ViewGroup) this, c1exh.LIZIZ, c1exh.LIZ);
                }
                this.e.finishUpdate((ViewGroup) this);
                this.b.clear();
                int i2 = 0;
                while (i2 < getChildCount()) {
                    if (!((C1EXF) getChildAt(i2).getLayoutParams()).LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                        i2--;
                    }
                    i2++;
                }
                this.f = 0;
                scrollTo(0, 0);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv12.liv22", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        this.e = pagerAdapter;
        this.a = 0;
        if (pagerAdapter != null) {
            if (this.l == null) {
                this.l = new DataSetObserver() { // from class: X.1EXJ
                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        this.LIZ.LJ();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJ();
                    }
                };
            }
            try {
                P0.set(this.e, this.l);
                this.s = false;
                boolean z = this.P;
                this.P = true;
                this.a = this.e.getCount();
                if (this.g >= 0) {
                    this.e.restoreState(this.h, this.i);
                    LJIJ(this.g, false, true, 0);
                    this.g = -1;
                    this.h = null;
                    this.i = null;
                    return;
                }
                if (!z) {
                    LJIILJJIL();
                } else {
                    requestLayout();
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.liv12.liv22", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r4 = r6.findFocus()
            r3 = 1
            r2 = 0
            if (r4 == r6) goto L29
            if (r4 == 0) goto L2a
            android.view.ViewParent r1 = r4.getParent()
        Le:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            if (r1 == r6) goto L2a
            android.view.ViewParent r1 = r1.getParent()
            goto Le
        L19:
            android.view.ViewParent r1 = r4.getParent()
        L1d:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L29
            r1.getClass()
            android.view.ViewParent r1 = r1.getParent()
            goto L1d
        L29:
            r4 = 0
        L2a:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r5 = r0.findNextFocus(r6, r4, r7)
            r1 = 130(0x82, float:1.82E-43)
            r0 = 33
            if (r5 == 0) goto L9c
            if (r5 == r4) goto L9c
            if (r7 != r0) goto L6a
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L65
            if (r1 < r0) goto L65
            int r0 = r6.f
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.s = r2
            r6.LJIJ(r0, r3, r2, r2)
        L5a:
            r2 = r3
        L5b:
            if (r2 == 0) goto L64
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L64:
            return r2
        L65:
            boolean r2 = r5.requestFocus()
            goto L5b
        L6a:
            if (r7 != r1) goto L64
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.bottom
            if (r4 == 0) goto L97
            if (r1 > r0) goto L97
            androidx.viewpager.widget.PagerAdapter r0 = r6.e
            if (r0 == 0) goto Lc7
            int r1 = r6.f
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lc7
            int r0 = r6.f
            int r0 = r0 + 1
            r6.s = r2
            r6.LJIJ(r0, r3, r2, r2)
            goto L5a
        L97:
            boolean r2 = r5.requestFocus()
            goto L5b
        L9c:
            if (r7 == r0) goto Lbc
            if (r7 == r3) goto Lbc
            if (r7 == r1) goto La5
            r0 = 2
            if (r7 != r0) goto L64
        La5:
            androidx.viewpager.widget.PagerAdapter r0 = r6.e
            if (r0 == 0) goto Lc7
            int r1 = r6.f
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lc7
            int r0 = r6.f
            int r0 = r0 + 1
            r6.s = r2
            r6.LJIJ(r0, r3, r2, r2)
            goto L5a
        Lbc:
            int r0 = r6.f
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.s = r2
            r6.LJIJ(r0, r3, r2, r2)
            goto L5a
        Lc7:
            r3 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.LIZIZ(int):boolean");
    }

    public final boolean LJIILIIL(float f) {
        boolean z;
        float f2 = this.A - f;
        this.A = f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + f2;
        float clientHeight = getClientHeight();
        float f3 = this.n * clientHeight;
        float f4 = this.o * clientHeight;
        boolean zOnPull = false;
        C1EXH c1exh = this.b.get(0);
        ArrayList<C1EXH> arrayList = this.b;
        boolean z2 = true;
        C1EXH c1exh2 = arrayList.get(arrayList.size() - 1);
        if (c1exh.LIZIZ != 0) {
            f3 = c1exh.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c1exh2.LIZIZ != this.e.getCount() - 1) {
            f4 = c1exh2.LJ * clientHeight;
            z2 = false;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f3) {
            if (z) {
                zOnPull = this.L.onPull(Math.abs(f3 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
        } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f4) {
            if (z2) {
                zOnPull = this.M.onPull(Math.abs(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f4) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f4;
        }
        int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        this.z += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
        scrollTo(getScrollX(), i);
        LJIIL(i);
        return zOnPull;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean zDraw;
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
            int overScrollMode = ViewCompat.getOverScrollMode(this);
            if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.e) != null && pagerAdapter.getCount() > 1)) {
                if (!this.L.isFinished()) {
                    int iSave = canvas.save();
                    int height = getHeight();
                    int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    canvas.translate(getPaddingLeft(), this.n * height);
                    this.L.setSize(width, height);
                    zDraw = this.L.draw(canvas);
                    canvas.restoreToCount(iSave);
                    if (!this.N) {
                        this.N = true;
                    }
                } else {
                    zDraw = false;
                }
                if (!this.M.isFinished()) {
                    int iSave2 = canvas.save();
                    int height2 = getHeight();
                    int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    canvas.rotate(180.0f);
                    canvas.translate((-width2) - getPaddingLeft(), (-(this.o + 1.0f)) * height2);
                    this.M.setSize(width2, height2);
                    zDraw |= this.M.draw(canvas);
                    canvas.restoreToCount(iSave2);
                    if (!this.f6217O) {
                        this.f6217O = true;
                    }
                }
                if (zDraw) {
                    ViewCompat.postInvalidateOnAnimation(this);
                    return;
                }
            } else {
                this.L.finish();
                this.M.finish();
            }
            if (this.N) {
                this.N = false;
            }
            if (this.f6217O) {
                this.f6217O = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.liv22", "dra", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.LIZIZ().e("LiveVerticalViewPager", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7 A[Catch: IllegalArgumentException -> 0x0175, TryCatch #1 {IllegalArgumentException -> 0x0175, blocks: (B:9:0x0014, B:11:0x001a, B:14:0x0022, B:16:0x0026, B:18:0x002c, B:20:0x0030, B:21:0x0036, B:32:0x0051, B:33:0x0062, B:34:0x0074, B:36:0x0078, B:63:0x0148, B:37:0x0083, B:39:0x0087, B:41:0x0090, B:42:0x0096, B:46:0x00b9, B:48:0x00c1, B:49:0x00c4, B:51:0x00cc, B:52:0x00d0, B:54:0x00e0, B:58:0x00f7, B:55:0x00e3, B:57:0x00e7, B:59:0x00fc, B:61:0x0100, B:64:0x014c), top: B:84:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0148 A[Catch: IllegalArgumentException -> 0x0175, TryCatch #1 {IllegalArgumentException -> 0x0175, blocks: (B:9:0x0014, B:11:0x001a, B:14:0x0022, B:16:0x0026, B:18:0x002c, B:20:0x0030, B:21:0x0036, B:32:0x0051, B:33:0x0062, B:34:0x0074, B:36:0x0078, B:63:0x0148, B:37:0x0083, B:39:0x0087, B:41:0x0090, B:42:0x0096, B:46:0x00b9, B:48:0x00c1, B:49:0x00c4, B:51:0x00cc, B:52:0x00d0, B:54:0x00e0, B:58:0x00f7, B:55:0x00e3, B:57:0x00e7, B:59:0x00fc, B:61:0x0100, B:64:0x014c), top: B:84:0x0014 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0344 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9 A[PHI: r2 r12 r15
      0x00d9: PHI (r2v15 int) = (r2v14 int), (r2v9 int), (r2v17 int) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r12v16 int) = (r12v1 int), (r12v15 int), (r12v18 int) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r15v4 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0182 A[PHI: r3 r11
      0x0182: PHI (r3v16 float) = (r3v14 float), (r3v15 float), (r3v13 float) binds: [B:92:0x0177, B:89:0x015d, B:82:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0182: PHI (r11v9 int) = (r11v7 int), (r11v8 int), (r11v6 int) binds: [B:92:0x0177, B:89:0x015d, B:82:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.LJIILL(int):void");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final C1EXH LIZ(int i, int i2) {
        C1EXH c1exh = new C1EXH();
        c1exh.LIZIZ = i;
        c1exh.LIZ = this.e.instantiateItem((ViewGroup) this, i);
        c1exh.LIZLLL = this.e.getPageWidth(i);
        if (i2 >= 0 && i2 < this.b.size()) {
            this.b.add(i2, c1exh);
            return c1exh;
        }
        this.b.add(c1exh);
        return c1exh;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1EXH c1exhLJII;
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
            if (childAt.getVisibility() == 0 && (c1exhLJII = LJII(childAt)) != null && c1exhLJII.LIZIZ == this.f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJI(Rect rect, View view) {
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

    public LiveVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        this.c = new C1EXH();
        this.d = new Rect();
        this.g = -1;
        this.h = null;
        this.i = null;
        this.n = -3.4028235E38f;
        this.o = Float.MAX_VALUE;
        this.f6219t = 1;
        this.D = -1;
        this.f6216J = true;
        this.K = true;
        this.N = false;
        this.f6217O = false;
        this.P = true;
        this.U = new C1EXI(this);
        this.V = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.j = new Scroller(context2, L0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.y = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.F = (int) (400.0f * f);
        this.G = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L = new EdgeEffectCompat(context2);
        this.M = new EdgeEffectCompat(context2);
        this.H = (int) (25.0f * f);
        this.I = (int) (2.0f * f);
        this.w = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWO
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
                if (this.a.canScrollVertically(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (this.a.canScrollVertically(-1)) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onInitializeAccessibilityEvent(android.view.View r4, android.view.accessibility.AccessibilityEvent r5) {
                /*
                    r3 = this;
                    super.onInitializeAccessibilityEvent(r4, r5)
                    java.lang.Class<androidx.viewpager.widget.ViewPager> r0 = androidx.viewpager.widget.ViewPager.class
                    java.lang.String r0 = r0.getName()
                    r5.setClassName(r0)
                    androidx.core.view.accessibility.AccessibilityRecordCompat r2 = androidx.core.view.accessibility.AccessibilityRecordCompat.obtain()
                    com.bytedance.android.livelite.LiveVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L44
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L44
                L1d:
                    r2.setScrollable(r0)
                    int r1 = r5.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L43
                    com.bytedance.android.livelite.LiveVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.bytedance.android.livelite.LiveVerticalViewPager r0 = r3.a
                    int r0 = r0.f
                    r2.setFromIndex(r0)
                    com.bytedance.android.livelite.LiveVerticalViewPager r0 = r3.a
                    int r0 = r0.f
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWO.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i != 8192 || !this.a.canScrollVertically(-1)) {
                        return false;
                    }
                    LiveVerticalViewPager liveVerticalViewPager = this.a;
                    liveVerticalViewPager.setCurrentItem(liveVerticalViewPager.f - 1);
                    return true;
                }
                if (!this.a.canScrollVertically(1)) {
                    return false;
                }
                LiveVerticalViewPager liveVerticalViewPager2 = this.a;
                liveVerticalViewPager2.setCurrentItem(liveVerticalViewPager2.f + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLZ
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
        C1EXF c1exf;
        C1EXF c1exf2;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.x = Math.min(measuredHeight / 10, this.w);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c1exf2 = (C1EXF) childAt.getLayoutParams()) != null && c1exf2.LIZ) {
                int i6 = c1exf2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1exf2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1exf2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingTop;
                    }
                } else {
                    i11 = paddingTop;
                    i5 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    paddingTop -= childAt.getMeasuredHeight();
                } else if (z2) {
                    measuredWidth -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.p = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.q = true;
        LJIILJJIL();
        this.q = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c1exf = (C1EXF) childAt2.getLayoutParams()) == null || !c1exf.LIZ)) {
                childAt2.measure(this.p, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1exf.LIZJ), 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EXF c1exf = (C1EXF) layoutParams;
        boolean z = c1exf.LIZ;
        c1exf.LIZ = z;
        if (this.q) {
            if (!z) {
                c1exf.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r10, float r11, int r12) {
        /*
            r9 = this;
            int r0 = r9.R
            if (r0 <= 0) goto L6b
            int r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            int r5 = r9.getPaddingTop()
            int r7 = r9.getPaddingBottom()
            int r6 = r9.getHeight()
            int r4 = r9.getChildCount()
            r3 = 0
        L19:
            if (r3 >= r4) goto L6b
            android.view.View r2 = r9.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            X.1EXF r1 = (X.C1EXF) r1
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L46
            int r0 = r1.LIZIZ
            r1 = r0 & 112(0x70, float:1.57E-43)
            r0 = 16
            if (r1 == r0) goto L4f
            r0 = 48
            if (r1 == r0) goto L49
            r0 = 80
            if (r1 == r0) goto L5c
            r0 = r5
        L3a:
            int r5 = r5 + r8
            int r1 = r2.getTop()
            int r5 = r5 - r1
            if (r5 == 0) goto L45
            r2.offsetTopAndBottom(r5)
        L45:
            r5 = r0
        L46:
            int r3 = r3 + 1
            goto L19
        L49:
            int r0 = r2.getHeight()
            int r0 = r0 + r5
            goto L3a
        L4f:
            int r0 = r2.getMeasuredHeight()
            int r0 = r6 - r0
            int r0 = r0 / 2
            int r1 = java.lang.Math.max(r0, r5)
            goto L68
        L5c:
            int r1 = r6 - r7
            int r0 = r2.getMeasuredHeight()
            int r1 = r1 - r0
            int r0 = r2.getMeasuredHeight()
            int r7 = r7 + r0
        L68:
            r0 = r5
            r5 = r1
            goto L3a
        L6b:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r9.S
            if (r0 == 0) goto L72
            r0.onPageScrolled(r10, r11, r12)
        L72:
            r0 = 1
            r9.Q = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.LJIIJ(int, float, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1EXH c1exhLJII;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c1exhLJII = LJII(childAt)) != null && c1exhLJII.LIZIZ == this.f) {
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

    public final int LJFF(int i, float f, int i2, int i3) {
        float f2;
        if (Math.abs(i3) > this.H && Math.abs(i2) > this.F) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            if (i >= this.f) {
                f2 = 0.6f;
            } else {
                f2 = 0.4f;
            }
            i = (int) (i + f + f2);
        }
        if (this.b.size() > 0) {
            return Math.max(this.b.get(0).LIZIZ, Math.min(i, this.b.get(r1.size() - 1).LIZIZ));
        }
        return i;
    }

    public final void LJIJ(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        ViewPager.OnPageChangeListener onPageChangeListener;
        PagerAdapter pagerAdapter = this.e;
        boolean z3 = false;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.f == i && this.b.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.e.getCount()) {
                i = this.e.getCount() - 1;
            }
            int i3 = this.f6219t;
            int i4 = this.f;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    this.b.get(i5).LIZJ = true;
                }
            }
            if (this.f != i) {
                z3 = true;
            }
            if (this.P) {
                this.f = i;
                if (z3 && (onPageChangeListener = this.S) != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                requestLayout();
                return;
            }
            LJIILL(i);
            LJIIZILJ(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float fMin;
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            if (i4 > 0 && !this.b.isEmpty()) {
                if (!this.j.isFinished()) {
                    this.j.setFinalY(getCurrentItem() * getClientHeight());
                    return;
                }
                scrollTo(getScrollX(), (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / ((i4 - getPaddingTop()) - getPaddingBottom())) * ((i2 - getPaddingTop()) - getPaddingBottom())));
                return;
            }
            C1EXH c1exhLJIIIZ = LJIIIZ(this.f);
            if (c1exhLJIIIZ != null) {
                fMin = Math.min(c1exhLJIIIZ.LJ, this.o);
            } else {
                fMin = 0.0f;
            }
            int paddingTop = (int) (fMin * ((i2 - getPaddingTop()) - getPaddingBottom()));
            if (paddingTop == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
                return;
            }
            LIZLLL(false);
            scrollTo(getScrollX(), paddingTop);
        }
    }

    public final void LJIIZILJ(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int clientHeight;
        ViewPager.OnPageChangeListener onPageChangeListener;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int iAbs;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        C1EXH c1exhLJIIIZ = LJIIIZ(i);
        if (c1exhLJIIIZ != null) {
            clientHeight = (int) (getClientHeight() * Math.max(this.n, Math.min(c1exhLJIIIZ.LJ, this.o)));
        } else {
            clientHeight = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.j;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.k) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.j.getCurrY();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.j.getStartY();
                    }
                    this.j.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                }
                int scrollX = getScrollX();
                int i3 = -scrollX;
                int i4 = clientHeight - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i3 == 0 && i4 == 0) {
                    LIZLLL(false);
                    LJIILJJIL();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientHeight2 = getClientHeight();
                    float f = clientHeight2;
                    float f2 = clientHeight2 / 2;
                    float fSin = f2 + (((float) Math.sin((float) ((Math.min(1.0f, (Math.abs(i3) * 1.0f) / f) - 0.5f) * 0.4712389167638204d))) * f2);
                    int iAbs2 = Math.abs(i2);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i3) / ((f * this.e.getPageWidth(this.f)) + 0)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, 600);
                    this.k = false;
                    this.j.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i3, i4, iMin);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2 && (onPageChangeListener2 = this.S) != null) {
                onPageChangeListener2.onPageSelected(i);
                return;
            }
            return;
        }
        if (z2 && (onPageChangeListener = this.S) != null) {
            onPageChangeListener.onPageSelected(i);
        }
        LIZLLL(false);
        scrollTo(0, clientHeight);
        LJIIL(clientHeight);
    }

    public static boolean LIZJ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i5 >= childAt.getTop() && i5 < childAt.getBottom() && (i4 = i2 + scrollX) >= childAt.getLeft() && i4 < childAt.getRight() && LIZJ(childAt, true, i, i4 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && ViewCompat.canScrollVertically(view, -i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r16, int r17, int r18, int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livelite.LiveVerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
