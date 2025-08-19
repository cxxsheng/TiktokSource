package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Zps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C916010Zps implements InterfaceC916050Zpw {
    public final View LIZ;

    @Override // X.InterfaceC916050Zpw
    public int LIZ() {
        return 3;
    }

    public C916010Zps(View view) throws Resources.NotFoundException {
        Resources resources;
        this.LIZ = view;
        int i = C14HE.LJIIL;
        int dimensionPixelSize = 0;
        if (!C920003bv.LIZ.LJIIIIZZ && view != null) {
            try {
                Context context = view.getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f07072c);
                }
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee2.fee163", "<i", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            }
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            UIUtils.updateLayoutMargin(view2, -3, -3, -3, dimensionPixelSize + C915890Zpg.LIZIZ(12));
        }
    }

    public final void LIZLLL(View view, View view2) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!LivePreviewDialogOpt.LIZ() && view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ug2)) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03bE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(100L);
                    objectAnimatorOfFloat.start();
                }
            });
        }
    }

    public final void LIZJ(final View view, View view2) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator startDelay;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        if (LivePreviewDialogOpt.LIZ()) {
            View view3 = this.LIZ;
            if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (startDelay = viewPropertyAnimatorAnimate.setStartDelay(200L)) != null && (duration = startDelay.setDuration(200L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
                viewPropertyAnimatorAlpha.withStartAction(new Runnable() { // from class: X.0Zpu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.setVisibility(0);
                    }
                });
                return;
            }
            return;
        }
        if (view == null || view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uic)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ug2)) == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.03aI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat3.setDuration(200L);
                AnimatorSet animatorSet = new AnimatorSet();
                final View view4 = view;
                final View view5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03aJ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        view4.setVisibility(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation, boolean z) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation, z);
                        view5.setVisibility(4);
                    }
                });
                animatorSet.start();
            }
        }, 200L);
    }

    public final void LIZIZ(final View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        if (LivePreviewDialogOpt.LIZ()) {
            View view3 = this.LIZ;
            if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                duration.withEndAction(new Runnable() { // from class: X.0Zpt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.setVisibility(8);
                    }
                });
                return;
            }
            return;
        }
        if (view == null || view2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uic)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ug2)) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ay
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, z);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                view.setVisibility(4);
            }
        });
        animatorSet.start();
    }
}
