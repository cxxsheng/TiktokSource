package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.TouchEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EV9, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EV9 extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public OverScroller f;
    public VelocityTracker g;
    public int h;
    public int i;
    public double j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4817m;
    public boolean n;
    public float o;
    public float p;
    public final Lazy q;
    public TouchEvent r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4818t;

    public abstract void LIZ(boolean z);

    public abstract void LIZLLL(MotionEvent motionEvent);

    public abstract void LJ(double d, double d2);

    public abstract void LJFF();

    public void LJI() {
    }

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    public void LJIIJ() {
    }

    public abstract void LJIIJJI();

    public abstract void LJIIL();

    public abstract int getChildTotalWidth();

    public abstract int getScrollRange();

    public final void setScrolling(boolean z) {
    }

    public final boolean getCanHandleTouchEv() {
        return this.n;
    }

    public final boolean getIgNoScroll() {
        return this.f4818t;
    }

    public final int getLastMotionX() {
        return this.i;
    }

    public final boolean getSuperIgNo() {
        return this.s;
    }

    public final TouchEvent getTouchBlockEvent() {
        return this.r;
    }

    public final float getTrackX() {
        return this.o;
    }

    public final float getTrackY() {
        return this.p;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.f4818t = true;
    }

    public final ValueAnimator getAutoScrollAnimator() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final OverScroller getMScroller() {
        OverScroller overScroller = this.f;
        if (overScroller != null) {
            return overScroller;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScroller");
        return null;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!this.f4818t && !this.s) {
            LJIIJ();
        }
        if (getMScroller().computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = getMScroller().getCurrX();
            int currY = getMScroller().getCurrY();
            int scrollRange = getScrollRange();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                getOverScrollMode();
                overScrollBy(currX - scrollX, currY - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, scrollRange, 0, this.e, 0, false);
                onScrollChanged(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            }
        }
        this.f4818t = false;
        LJI();
    }

    public final void setCanHandleTouchEv(boolean z) {
        this.n = z;
    }

    public final void setIgNoScroll(boolean z) {
        this.f4818t = z;
    }

    public final void setSuperIgNo(boolean z) {
        this.s = z;
    }

    public final void setTrackX(float f) {
        this.o = f;
    }

    public final void setTrackY(float f) {
        this.p = f;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        this.f4818t = true;
    }

    public final void setMScroller(OverScroller overScroller) {
        Intrinsics.checkNotNullParameter(overScroller, "<set-?>");
        this.f = overScroller;
    }

    public final void setTouchBlockEvent(TouchEvent touchEvent) {
        Intrinsics.checkNotNullParameter(touchEvent, "<set-?>");
        this.r = touchEvent;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
        this.f4818t = true;
    }

    public final void LIZJ(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > getScrollRange()) {
            i = getScrollRange();
        }
        this.f4818t = true;
        scrollTo(i, 0);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.s = true;
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1EVA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setSuperIgNo(false);
                }
            }, 100L);
        }
    }

    public static double LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float fAbs = Math.abs(event.getX(0) - event.getX(1));
        float fAbs2 = Math.abs(event.getY(0) - event.getY(1));
        double dSqrt = Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        if (dSqrt < 200.0d) {
            return 200.0d;
        }
        return dSqrt;
    }

    public final void LJII(MotionEvent motionEvent) {
        int i;
        int action = (motionEvent.getAction() & 65280) >> 8;
        motionEvent.getPointerId(action);
        if (action == 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.i = (int) motionEvent.getX(i);
        this.h = motionEvent.getPointerId(i);
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            Intrinsics.checkNotNull(velocityTracker);
            velocityTracker.clear();
        }
    }

    public void setTouchBlock(TouchEvent.TouchBlock touchBlock) {
        Intrinsics.checkNotNullParameter(touchBlock, "touchBlock");
        this.r.LIZ = touchBlock;
        int i = C1EVC.LIZ[touchBlock.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            if (i == 5) {
                getAutoScrollAnimator().cancel();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        getAutoScrollAnimator().start();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EV9.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EV9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EV9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = -1;
        this.n = true;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 208));
        this.r = new TouchEvent(TouchEvent.TouchBlock.Null);
        setLayoutMode(1);
        setMScroller(new OverScroller(getContext()));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d = viewConfiguration.getScaledOverscrollDistance();
        this.e = viewConfiguration.getScaledOverflingDistance();
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!getMScroller().isFinished()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            setScrollX(i);
            setScrollY(i2);
            onScrollChanged(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            if (z) {
                getMScroller().springBack(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, getScrollRange(), 0, 0);
                return;
            }
            return;
        }
        super.scrollTo(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z) {
            this.f4818t = true;
        }
    }
}
