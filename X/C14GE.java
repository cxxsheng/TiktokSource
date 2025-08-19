package X;

import O.O;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14GE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14GE implements InterfaceC202449143g {
    public final View LIZ;
    public final View LIZIZ;
    public final DoubleColorBallAnimationView LIZJ;
    public final View LIZLLL;
    public long LJ;
    public float LJFF;

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        onRefreshStartManually();
        ALog.i("FollowSwipeHelper", "onReleaseAndRefresh");
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        float translationY = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.LJFF, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 63));
        View view = this.LIZ;
        if (view != null) {
            translationY = view.getTranslationY();
        }
        valueAnimatorOfFloat.setDuration((long) (translationY * 10));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onRefreshFinish();
                ALog.i("FollowSwipeHelper", "onReleaseAndScrollBack animation cacel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onRefreshFinish();
                ALog.i("FollowSwipeHelper", "onReleaseAndScrollBack animation end");
            }
        });
        valueAnimatorOfFloat.start();
        ALog.i("FollowSwipeHelper", "onReleaseAndScrollBack");
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        View view = this.LIZ;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.LIZ;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        View view4 = this.LIZLLL;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.LIZIZ;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.LIZIZ;
        if (view6 != null) {
            view6.setAlpha(1.0f);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZJ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZJ;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.stopAnimate();
        }
        ALog.i("FollowSwipeHelper", "onRefreshFinish");
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        View view = this.LIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        View view3 = this.LIZ;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        View view4 = this.LIZLLL;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.LIZIZ;
        if (view5 != null) {
            view5.setAlpha(0.0f);
        }
        View view6 = this.LIZIZ;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZJ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZJ;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
        ALog.i("FollowSwipeHelper", "onRefreshStartManually");
    }

    public final void LIZIZ(float f) {
        View view;
        View view2;
        View view3;
        View view4 = this.LIZ;
        if ((view4 == null || view4.getVisibility() != 0) && (view = this.LIZ) != null) {
            view.setVisibility(0);
        }
        View view5 = this.LIZ;
        if (view5 != null) {
            view5.setAlpha(C14GH.LIZIZ(f));
        }
        View view6 = this.LIZ;
        if (view6 != null) {
            view6.setTranslationY(view6.getHeight() * 0.3f * f);
        }
        View view7 = this.LIZLLL;
        if ((view7 == null || view7.getVisibility() != 0) && (view2 = this.LIZLLL) != null) {
            view2.setVisibility(0);
        }
        View view8 = this.LIZIZ;
        if ((view8 == null || view8.getVisibility() != 0) && (view3 = this.LIZIZ) != null) {
            view3.setVisibility(0);
        }
        View view9 = this.LIZIZ;
        if (view9 != null) {
            view9.setTranslationY(view9.getHeight() * 0.3f * (f - 1));
        }
        View view10 = this.LIZIZ;
        if (view10 != null) {
            view10.setAlpha(C14GH.LIZ(f));
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        LIZIZ(f2);
        if (f2 >= 1.0f && this.LJFF < 1.0f) {
            try {
                if (System.currentTimeMillis() - this.LJ > 550.0f) {
                    this.LJ = System.currentTimeMillis();
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                        Window window = topActivity.getWindow();
                        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                        }
                        Window window2 = topActivity.getWindow();
                        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pio.com3.fol39", "trivib1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, O.C("FollowSwipeHelper triggerVibrator error: ", e.getMessage()));
            }
        }
        this.LJFF = f2;
    }

    public C14GE(View view, View view2, DoubleColorBallAnimationView doubleColorBallAnimationView, View view3) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = doubleColorBallAnimationView;
        this.LIZLLL = view3;
    }
}
