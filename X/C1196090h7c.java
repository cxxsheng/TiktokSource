package X;

import Y.AUListenerS23S0201000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeedbackEntranceIconStruct;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0h7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196090h7c extends LinearLayout implements ByteXGenericLifecycleObserver {
    public FeelGoodEntranceParams a;
    public final Keva b;
    public View c;
    public View d;
    public DmtTextView e;
    public CountDownTimer f;
    public CountDownTimer g;
    public CountDownTimer h;
    public float i;
    public AnimatorSet j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            reset();
        }
    }

    public final View getEntranceView() {
        return this.c;
    }

    public final FeelGoodEntranceParams getParams() {
        return this.a;
    }

    public int getEntranceViewInitWidth() {
        return getEntranceViewInitRadius() * 2;
    }

    public int getEntranceViewInitRadius() {
        int iconRadius;
        FeedbackEntranceIconStruct feedbackEntranceIconStruct;
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        if (feelGoodEntranceParams != null && (feedbackEntranceIconStruct = feelGoodEntranceParams.LJIIJ) != null) {
            iconRadius = feedbackEntranceIconStruct.getIconRadius();
        } else {
            iconRadius = 18;
        }
        return (int) C938603ev.LIZ(iconRadius);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void reset() {
        LIZ(true);
        animate().cancel();
        setVisibility(8);
        this.a = null;
    }

    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View view = this.c;
        if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.width = getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null) {
            layoutParams.width = 0;
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.requestLayout();
        }
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            dmtTextView3.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196090h7c.LIZIZ():void");
    }

    public final void setEntranceView(View view) {
        this.c = view;
    }

    public final void setParams(FeelGoodEntranceParams feelGoodEntranceParams) {
        this.a = feelGoodEntranceParams;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.ECSearchFeelGoodEntranceView", "com_ss_android_ugc_aweme_discover_widget_ECSearchFeelGoodEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        Integer numValueOf;
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        if (feelGoodEntranceParams != null && (numValueOf = Integer.valueOf(feelGoodEntranceParams.LJII)) != null) {
            if (numValueOf.intValue() == 0) {
                View view = this.d;
                if (view != null && view.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer = this.g;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                CountDownTimer countDownTimer2 = this.f;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                View view2 = this.d;
                if (view2 != null) {
                    if (z) {
                        view2.animate().cancel();
                        view2.setVisibility(8);
                        return;
                    } else {
                        view2.animate().cancel();
                        view2.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0h7f
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                View view3 = this.a.d;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            }
                        }).start();
                        return;
                    }
                }
                return;
            }
            if (numValueOf.intValue() == 1) {
                DmtTextView dmtTextView = this.e;
                if (dmtTextView != null && dmtTextView.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer3 = this.g;
                if (countDownTimer3 != null) {
                    countDownTimer3.cancel();
                }
                CountDownTimer countDownTimer4 = this.f;
                if (countDownTimer4 != null) {
                    countDownTimer4.cancel();
                }
                final DmtTextView dmtTextView2 = this.e;
                if (dmtTextView2 != null) {
                    if (z) {
                        AnimatorSet animatorSet = this.j;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        LIZJ();
                        return;
                    }
                    AnimatorSet animatorSet2 = this.j;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0h7d
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int width = dmtTextView2.getWidth();
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(this.e, "alpha", 1.0f, 0.0f).setDuration(400L);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.setStartDelay(100L);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            C1196090h7c c1196090h7c = this;
                            valueAnimatorOfFloat.setDuration(500L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS23S0201000_26(width, valueAnimatorOfFloat, c1196090h7c, 0));
                            animatorSet3.playTogether(duration, valueAnimatorOfFloat);
                            final C1196090h7c c1196090h7c2 = this;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0h7e
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationCancel(animation);
                                    c1196090h7c2.LIZJ();
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    c1196090h7c2.LIZJ();
                                }
                            });
                            animatorSet3.start();
                            this.getClass();
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1196090h7c(com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams r14, android.content.Context r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196090h7c.<init>(com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams, android.content.Context):void");
    }
}
