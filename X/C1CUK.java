package X;

import Y.AUListenerS1S0104000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1CUK, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CUK extends LinearLayout {
    public int a;
    public int b;
    public final Paint c;
    public int d;
    public float e;
    public int f;
    public int g;
    public ValueAnimator h;
    public int i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4640m;
    public boolean n;
    public Paint o;
    public boolean p;
    public final /* synthetic */ DuxTabLayout q;

    public final void LIZIZ() {
        int right;
        View childAt = getChildAt(this.d);
        int left = -1;
        if (childAt != null && childAt.getWidth() > 0) {
            left = childAt.getLeft();
            right = childAt.getRight();
            if (this.e > 0.0f && this.d < getChildCount() - 1) {
                View childAt2 = getChildAt(this.d + 1);
                float left2 = this.e * childAt2.getLeft();
                float f = this.e;
                left = (int) (left2 + ((1.0f - f) * left));
                right = (int) ((f * childAt2.getRight()) + ((1.0f - this.e) * right));
            }
        } else {
            right = -1;
        }
        if (left != this.f || right != this.g) {
            this.f = left;
            this.g = right;
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tab3.DuxTabLayout$SlidingTabStrip", "com_bytedance_dux_tabs_DuxTabLayout$SlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CUK.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CUK(DuxTabLayout duxTabLayout, Context context) {
        super(context);
        this.q = duxTabLayout;
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.i = UserPublishActiveness.INVALID_VALUE;
        setWillNotDraw(false);
        this.c = new Paint();
    }

    public final void LIZ(final int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.h.cancel();
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z = true;
        } else {
            z = false;
        }
        View childAt = getChildAt(i);
        if (childAt == null) {
            LIZIZ();
            return;
        }
        int left = childAt.getLeft();
        int right = childAt.getRight();
        if (Math.abs(i - this.d) <= 1) {
            i4 = this.f;
            i3 = this.g;
        } else {
            int iLJIIIIZZ = this.q.LJIIIIZZ(24);
            if (i >= this.d ? !z : z) {
                i3 = left - iLJIIIIZZ;
            } else {
                i3 = iLJIIIIZZ + right;
            }
            i4 = i3;
        }
        if (i4 != left || i3 != right) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.h = valueAnimator2;
            valueAnimator2.setInterpolator(DuxTabLayout.K);
            valueAnimator2.setDuration(i2);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new AUListenerS1S0104000_47(this, i4, left, i3, right, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1CUM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C1CUK c1cuk = this.b;
                    c1cuk.d = i;
                    c1cuk.e = 0.0f;
                }
            });
            valueAnimator2.start();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        boolean z;
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
                this.i = Math.min(this.i, childAt.getMeasuredWidth());
            }
        }
        DuxTabLayout duxTabLayout = this.q;
        int i5 = duxTabLayout.f7519t;
        if (i5 == 1) {
            if (duxTabLayout.s != 1 || iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (duxTabLayout.LJIIIIZZ(16) * 2)) {
                boolean z2 = false;
                while (i3 < childCount) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i3).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z2 = true;
                    }
                    i3++;
                }
                if (!z2) {
                    return;
                }
            } else {
                DuxTabLayout duxTabLayout2 = this.q;
                duxTabLayout2.s = 0;
                duxTabLayout2.LJIJJ(false);
            }
            super.onMeasure(i, i2);
            return;
        }
        if (i5 != 0 || !duxTabLayout.v || duxTabLayout.f7517J != getResources().getConfiguration().orientation || iMax <= 0) {
            return;
        }
        int measuredWidth2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2.getVisibility() != 8) {
                measuredWidth2 += childAt2.getMeasuredWidth();
            }
        }
        if (measuredWidth2 > 0 && measuredWidth2 < (measuredWidth = (this.q.getMeasuredWidth() - this.q.c.getPaddingLeft()) - this.q.c.getPaddingRight())) {
            if (iMax * childCount < measuredWidth) {
                z = false;
                for (int i7 = 0; i7 < childCount; i7++) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getChildAt(i7).getLayoutParams();
                    if (layoutParams2.width != 0 || layoutParams2.weight != 1.0f) {
                        layoutParams2.width = 0;
                        layoutParams2.weight = 1.0f;
                        z = true;
                    }
                }
            } else {
                int i8 = (measuredWidth - measuredWidth2) / (childCount * 2);
                z = false;
                while (i3 < childCount) {
                    if (getChildAt(i3).getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) getChildAt(i3).getLayoutParams();
                        layoutParams3.leftMargin = i8;
                        layoutParams3.rightMargin = i8;
                        z = true;
                    }
                    i3++;
                }
            }
            if (z) {
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.h.cancel();
            LIZ(this.d, Math.round((1.0f - this.h.getAnimatedFraction()) * this.h.getDuration()));
            return;
        }
        LIZIZ();
    }
}
