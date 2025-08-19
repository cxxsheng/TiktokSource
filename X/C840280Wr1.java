package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0Wr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840280Wr1 extends AbstractC840270Wr0 implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f2398m;
    public ValueAnimator n;
    public int o;

    public int getFillColor() {
        throw null;
    }

    public int getPageColor() {
        throw null;
    }

    public float getRadius() {
        return this.j;
    }

    public final void LIZJ() {
        requestLayout();
        invalidate();
    }

    private int getInternalPaddingLeft() {
        return (int) (getPaddingLeft() + this.j);
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return (int) Math.max(super.getPaddingLeft(), this.k);
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return (int) Math.max(super.getPaddingRight(), this.k);
    }

    private int getInternalRisingCount() {
        int count = getCount();
        int i = this.f;
        int i2 = this.g;
        if (count < i + i2) {
            return getCount() - this.f;
        }
        return i2;
    }

    public final void LIZIZ() {
        int i = this.d;
        if (i > this.i) {
            this.i = i;
            this.h = i - (this.f - 1);
        } else {
            if (i >= this.h) {
                return;
            }
            this.h = i;
            this.i = i + (this.f - 1);
        }
    }

    @Override // X.AbstractC840270Wr0
    public int getCount() {
        ViewPager viewPager = this.e;
        if (viewPager != null && viewPager.getAdapter() != null) {
            return this.e.getAdapter().getCount();
        }
        return 0;
    }

    private int getInitialStartX() {
        int internalRisingCount;
        int internalPaddingLeft = getInternalPaddingLeft();
        if (getCount() <= this.f || (internalRisingCount = getInternalRisingCount()) == 0) {
            return internalPaddingLeft;
        }
        return (int) (internalPaddingLeft + (internalRisingCount * this.j * 2.0f) + ((internalRisingCount - 1) * this.k));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.l = i;
    }

    public void setFillColor(int i) {
        throw null;
    }

    public void setPageColor(int i) {
        throw null;
    }

    public void setMarginBetweenCircles(float f) {
        this.k = f;
        LIZJ();
    }

    public void setRadius(float f) {
        this.j = f;
        LIZJ();
    }

    public void setRisingCount(int i) {
        this.g = i;
        LIZJ();
    }

    public void setScaleRadiusCorrection(float f) {
        this.f2398m = f;
        LIZJ();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int count;
        super.onDraw(canvas);
        if (this.e != null && (count = getCount()) != 0 && count != 1) {
            getPaddingTop();
            throw null;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(final int i) {
        if (this.l == 0) {
            if (this.o == Integer.MIN_VALUE) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Wr4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZLLL(i);
                    }
                });
            } else {
                LIZLLL(i);
            }
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        if (this.e != null) {
            if (i >= 0 && i <= getCount()) {
                this.e.setCurrentItem(i);
                return;
            }
            return;
        }
        throw new IllegalStateException("ViewPager has not been bound.");
    }

    public final void LIZLLL(int i) {
        int i2;
        this.d = i;
        int i3 = this.h;
        int i4 = this.i;
        LIZIZ();
        int i5 = this.d;
        if (i5 < i3 || i5 > i4) {
            int i6 = this.o;
            if (i5 < i3) {
                i2 = (int) (i6 + ((i3 - i5) * (this.k + (this.j * 2.0f))));
            } else {
                i2 = (int) (i6 - ((i5 - i4) * (this.k + (this.j * 2.0f))));
            }
            this.o = i2;
        }
        invalidate();
    }

    @Override // X.AbstractC840270Wr0, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.ind1.bub8", "com_ss_android_ugc_aweme_feed_ui_indicator_BubblePageIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.e;
        if (viewPager2 != null) {
            viewPager2.removeOnPageChangeListener(this);
            this.e.removeOnAdapterChangeListener(this);
            try {
                this.e.getAdapter().unregisterDataSetObserver(null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.ind1.bub8", "sevpag1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (viewPager.getAdapter() != null) {
            this.e = viewPager;
            viewPager.getAdapter().registerDataSetObserver(null);
            this.e.addOnAdapterChangeListener(this);
            this.e.addOnPageChangeListener(this);
            LIZJ();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    public void setOnSurfaceCount(int i) {
        int initialStartX;
        this.f = i;
        if (i != (this.i - this.h) + 1) {
            this.h = this.d;
            this.i = (r0 + i) - 1;
        }
        if (getCount() != 0 && this.i > getCount() - 1) {
            int count = getCount();
            int i2 = this.f;
            if (count > i2) {
                int count2 = getCount() - 1;
                this.i = count2;
                this.h = count2 - (this.f - 1);
            } else {
                this.i = i2 - 1;
                this.h = 0;
            }
        }
        if (this.d >= getCount() && getCount() != 0) {
            this.d = getCount() - 1;
        }
        if (this.o != Integer.MIN_VALUE && this.o != (initialStartX = getInitialStartX())) {
            if (this.i > this.f - 1) {
                initialStartX = (int) (initialStartX - ((r3 - (r1 - 1)) * (this.k + (this.j * 2.0f))));
                if (getCount() - this.f <= 1) {
                    initialStartX = (int) (initialStartX - (this.k + (this.j * 2.0f)));
                }
            }
            this.o = initialStartX;
        }
        LIZJ();
    }

    public final void LIZ(final int i, final int i2) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.n.end();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        this.n = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.n.setInterpolator(new AccelerateDecelerateInterpolator());
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Wr2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                C840280Wr1 c840280Wr1 = this.c;
                c840280Wr1.getClass();
                c840280Wr1.o = iIntValue;
                c840280Wr1.invalidate();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(this.n, new C0WTC() { // from class: X.0Wr3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C840280Wr1 c840280Wr1 = this.b;
                c840280Wr1.getClass();
                c840280Wr1.o = i2;
                c840280Wr1.getClass();
                c840280Wr1.invalidate();
            }
        });
        this.n.start();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824 && this.e != null) {
            int iMin = Math.min(getCount(), this.f);
            int internalRisingCount = getInternalRisingCount();
            float paddingLeft = getPaddingLeft() + getPaddingRight();
            float f = this.j;
            float f2 = this.k;
            int initialStartX = (int) (paddingLeft + (iMin * 2 * f) + ((iMin - 1) * f2));
            if (internalRisingCount > 0) {
                initialStartX = (int) (initialStartX + (((((internalRisingCount * f) * 2.0f) + ((internalRisingCount - 1) * f2)) + getInitialStartX()) - getInternalPaddingLeft()));
            }
            size = mode == Integer.MIN_VALUE ? Math.min(initialStartX, size) : initialStartX;
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            int paddingTop = (int) (((this.j + this.f2398m) * 2.0f) + getPaddingTop() + getPaddingBottom());
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(paddingTop, size2);
            } else {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.o == Integer.MIN_VALUE) {
            this.o = getInitialStartX();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        this.o = Integer.MIN_VALUE;
        LIZJ();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (Math.abs(this.e.getCurrentItem() - i) > 1) {
            LIZLLL(this.e.getCurrentItem());
            return;
        }
        int i3 = this.d;
        if (i == i3) {
            if (f >= 0.5d && i3 + 1 < getCount()) {
                int i4 = this.d + 1;
                this.d = i4;
                if (i4 > this.i) {
                    LIZIZ();
                    invalidate();
                    int i5 = this.o;
                    LIZ(i5, (int) (i5 - (this.k + (this.j * 2.0f))));
                    return;
                }
                invalidate();
                return;
            }
            return;
        }
        if (i >= i3 || f > 0.5d) {
            return;
        }
        this.d = i;
        if (i < this.h) {
            LIZIZ();
            invalidate();
            int i6 = this.o;
            LIZ(i6, (int) (i6 + this.k + (this.j * 2.0f)));
            return;
        }
        invalidate();
    }
}
