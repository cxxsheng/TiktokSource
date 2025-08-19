package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS196S0100000_11;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0JK8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JK8 extends ConstraintLayout {
    public long a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public boolean g;
    public RectF h;
    public final View i;
    public final View j;
    public final RoundedImageView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1624m;
    public boolean n;
    public final View o;
    public Function0<Unit> p;
    public Function0<Unit> q;
    public boolean r;
    public long s;

    public final void D1() {
        if (!this.f1624m) {
            return;
        }
        this.f1624m = false;
        this.s = -1L;
        if (this.n) {
            return;
        }
        E1();
    }

    public final void I1() {
        if (this.f1624m) {
            return;
        }
        this.f1624m = true;
        if (this.n) {
            return;
        }
        H1();
    }

    public final void E1() {
        Integer numValueOf;
        View view = this.i;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            View view2 = this.j;
            if (view2 != null) {
                int measuredWidth2 = view2.getMeasuredWidth();
                if (measuredWidth2 > 0) {
                    numValueOf = Integer.valueOf(measuredWidth2);
                } else {
                    View view3 = this.j;
                    if (view3 != null) {
                        view3.measure(0, 0);
                    }
                    View view4 = this.j;
                    if (view4 == null) {
                        return;
                    } else {
                        numValueOf = Integer.valueOf(view4.getMeasuredWidth());
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    this.n = true;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, measuredWidth - iIntValue);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS196S0100000_11(this, 1));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0JKA
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C0JK8 c0jk8 = this.a;
                            c0jk8.n = false;
                            c0jk8.getClass();
                            View view5 = this.a.i;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            View view6 = this.a.j;
                            if (view6 != null) {
                                view6.setVisibility(0);
                            }
                            C0JK8 c0jk82 = this.a;
                            if (c0jk82.f1624m) {
                                c0jk82.H1();
                            }
                        }
                    });
                    valueAnimatorOfFloat.start();
                }
            }
        }
    }

    public final void H1() {
        View view = this.i;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        View view2 = this.j;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.n = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getTranslationX(), 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 364));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0JK9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0JK8 c0jk8 = this.a;
                c0jk8.n = false;
                c0jk8.getClass();
                final C0JK8 c0jk82 = this.a;
                if (!c0jk82.f1624m) {
                    c0jk82.E1();
                } else {
                    final long jNanoTime = System.nanoTime();
                    c0jk82.s = jNanoTime;
                    TimonTransmit.android_view_View_postDelayed(c0jk82, new Runnable() { // from class: X.0JKB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0JK8 c0jk83 = c0jk82;
                            if (c0jk83.f1624m && c0jk83.s == jNanoTime) {
                                c0jk83.D1();
                            }
                        }
                    }, 5000L);
                }
                Function0<Unit> function0 = this.a.q;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void setEnableHorizontalMove(boolean z) {
        this.g = z;
    }

    public final void setEnableVerticalMove(boolean z) {
        this.f = z;
    }

    public final void setDraggableArea(RectF area) {
        Intrinsics.checkNotNullParameter(area, "area");
        this.h = area;
    }

    public final void setOnClickJumpListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.p = action;
    }

    public final void setOnExpandListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.q = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JK8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JK8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.g = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4480, this);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h2p);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxk);
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kxp);
        roundedImageView.setCornerRadius((int) C496360JRv.LIZJ(4.0f));
        this.k = roundedImageView;
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2bj_res_0x7f0ab848);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cjq);
        this.s = -1L;
    }
}
