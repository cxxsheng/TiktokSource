package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C040M;
import X.C0XNL;
import Y.ARunnableS168S0200000_37;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.GroupWaveAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class LiveGiftGroupComboViewNew extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public LottieAnimationView a;
    public int b;
    public AnimatorSet c;
    public Animator.AnimatorListener d;
    public LottieAnimationView e;
    public GroupWaveAnimationView f;

    public final void LIZ() {
        Animator.AnimatorListener animatorListener;
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.c.removeAllListeners();
            this.c.cancel();
        }
        this.c = null;
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null && (animatorListener = this.d) != null) {
            lottieAnimationView.removeAnimatorListener(animatorListener);
            this.d = null;
        }
    }

    public final void LIZJ(final Runnable runnable) {
        LIZ();
        this.b = 2;
        this.a.setSpeed(1.0f);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0zUS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.b.b = 0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                runnable.run();
                GroupWaveAnimationView groupWaveAnimationView = this.b.f;
                groupWaveAnimationView.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(groupWaveAnimationView);
                this.b.b = 0;
            }
        };
        this.d = animatorListener;
        this.a.addAnimatorListener(animatorListener);
        this.a.playAnimation();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.LiveGiftGroupComboViewNew", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_LiveGiftGroupComboViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final Runnable runnable) {
        this.a.setVisibility(0);
        if (this.b == 0) {
            LIZ();
            this.b = 1;
            this.c = new AnimatorSet();
            this.c.playTogether(ObjectAnimator.ofFloat(this, "scaleX", 0.9f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this, "scaleY", 0.9f, 1.1f, 1.0f));
            this.c.setDuration(300L);
            this.c.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(this.c, new C040M() { // from class: X.0zUR
                public DelegateAnimatorListener _d_p;

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.b.LIZJ(runnable);
                }
            });
            this.c.start();
            this.f.LIZ();
            LottieAnimationView lottieAnimationView = this.e;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                this.e.playAnimation();
                return;
            }
            return;
        }
        final ARunnableS168S0200000_37 aRunnableS168S0200000_37 = new ARunnableS168S0200000_37(this, runnable, 0);
        LIZ();
        this.b = 1;
        this.c = new AnimatorSet();
        this.c.playTogether(ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.95f, 1.0f));
        this.c.setDuration(200L);
        this.c.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(this.c, new C040M() { // from class: X.0zUQ
            public DelegateAnimatorListener _d_p;

            @Override // X.C040M, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                aRunnableS168S0200000_37.run();
            }
        });
        this.c.start();
        this.a.setSpeed(-20.0f);
        this.d = new Animator.AnimatorListener() { // from class: X.0vm0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        };
        this.f.LIZ();
        this.a.addAnimatorListener(this.d);
    }

    public LiveGiftGroupComboViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View.inflate(context, R.layout.__res_0x7f0d3818, this);
        this.a = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8v);
        this.e = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gaa);
        this.f = (GroupWaveAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._49k_res_0x7f0aca47);
        this.a.setImageAssetsFolder("images");
        this.a.setAnimation("ttlive_gift_group_combo_button.json");
        this.e.setAnimation("ttlive_gift_group_dot.json");
        this.a.loop(false);
        this.e.loop(true);
    }
}
