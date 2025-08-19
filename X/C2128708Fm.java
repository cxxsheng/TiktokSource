package X;

import Y.AUListenerS0S0107002_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2128708Fm implements InterfaceC1277160jEN {
    public final FrameLayout A;
    public final C1311990k8Y a;
    public final InterfaceC2129208Fr b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public AnimatorSet i;
    public CountDownTimer j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final GradientDrawable f1279m;
    public final FrameLayout n;
    public final SmartImageView o;
    public final FrameLayout p;
    public final FrameLayout q;
    public final ConstraintLayout r;
    public final ProgressBar s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f1280t;
    public final DmtTextView u;
    public final LinearLayout v;
    public final LinearLayout w;
    public final FrameLayout x;
    public final ImageView y;
    public final LinearLayout z;

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null && countDownTimer.isPaused()) {
            CountDownTimer countDownTimer2 = this.j;
            if (countDownTimer2 != null) {
                countDownTimer2.resume();
            }
            C1311970k8W c1311970k8W = C1311970k8W.a;
            C1311970k8W.LJFF("enter_from_background");
        }
    }

    public final Animator LIZ() {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(417L);
        valueAnimatorOfFloat.setDuration(330L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 173));
        return valueAnimatorOfFloat;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null && countDownTimer.isRunning()) {
            CountDownTimer countDownTimer2 = this.j;
            if (countDownTimer2 != null) {
                countDownTimer2.pause();
            }
            C1311970k8W c1311970k8W = C1311970k8W.a;
            C1311970k8W.LJ((20 - this.k) - this.l, "enter_background");
            this.l = 20 - this.k;
        }
    }

    public final Animator LIZIZ() {
        int iDip2Px;
        int iDip2Px2;
        this.g = this.o.getHeight();
        this.h = this.o.getWidth();
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(830L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            iDip2Px = frameLayout.getHeight();
        } else {
            iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 270.0f);
        }
        FrameLayout frameLayout2 = this.p;
        if (frameLayout2 != null) {
            iDip2Px2 = frameLayout2.getWidth();
        } else {
            iDip2Px2 = (int) UIUtils.dip2Px(this.a.getContext(), 200.0f);
        }
        int width = this.z.getWidth();
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0107002_4(this, iDip2Px, iDip2Px2, width - iDip2Px2, this.z.getHeight() - iDip2Px, (int) this.n.getTranslationY(), UIUtils.dip2Px(this.a.getContext(), 6.0f), UIUtils.dip2Px(this.a.getContext(), 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF"), 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08Fq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.b.nt();
            }
        });
        return valueAnimatorOfFloat;
    }

    public final void LIZJ(boolean z) {
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(67L);
            valueAnimatorOfFloat.setStartDelay(150L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 176));
            ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(130L);
            valueAnimatorOfFloat2.setStartDelay(133L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(this, 177));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08Fl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ().start();
                    this.a.LIZIZ().start();
                    this.a.x.setVisibility(8);
                }
            });
            ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(150L);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS192S0100000_4(this, 178));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            animatorSet.start();
        } else {
            ValueAnimator valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.setDuration(317L);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS192S0100000_4(this, 179));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new Animator.AnimatorListener() { // from class: X.08Fk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ().start();
                    this.a.LIZIZ().start();
                    this.a.u.setVisibility(8);
                    this.a.x.setVisibility(8);
                }
            });
            valueAnimatorOfFloat4.start();
        }
        ValueAnimator valueAnimatorOfFloat5 = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat5.setStartDelay(160L);
        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS192S0100000_4(this, 180));
        valueAnimatorOfFloat5.start();
    }

    public C2128708Fm(C1311990k8Y fragment, InterfaceC2129208Fr animControlListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(animControlListener, "animControlListener");
        this.a = fragment;
        this.b = animControlListener;
        UIUtils.getScreenWidth(fragment.getContext());
        UIUtils.getScreenHeight(fragment.getContext());
        this.k = 20;
        this.f1279m = new GradientDrawable();
        this.n = (FrameLayout) fragment._$_findCachedViewById(R.id.wun);
        this.o = (SmartImageView) fragment._$_findCachedViewById(R.id.vy8);
        this.p = (FrameLayout) fragment._$_findCachedViewById(R.id.wuo);
        this.q = (FrameLayout) fragment._$_findCachedViewById(R.id.bw7);
        this.r = (ConstraintLayout) fragment._$_findCachedViewById(R.id._0ap_res_0x7f0aab7f);
        this.s = (ProgressBar) fragment._$_findCachedViewById(R.id.progress_bar);
        this.f1280t = (DmtTextView) fragment._$_findCachedViewById(R.id.e8);
        this.u = (DmtTextView) fragment._$_findCachedViewById(R.id.de_);
        this.v = (LinearLayout) fragment._$_findCachedViewById(R.id.vx9);
        this.w = (LinearLayout) fragment._$_findCachedViewById(R.id.vg7);
        this.x = (FrameLayout) fragment._$_findCachedViewById(R.id.k93);
        this.y = (ImageView) fragment._$_findCachedViewById(R.id.r2f);
        this.z = (LinearLayout) fragment._$_findCachedViewById(R.id.ljo);
        this.A = (FrameLayout) fragment._$_findCachedViewById(R.id.u2k);
    }
}
