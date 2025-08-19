package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846240X1n {
    public final LottieAnimationView LIZ;
    public final String LIZIZ = "aweme_ug_localres_upload";
    public final String LIZJ = "allowance_pendant_open_lottie.zip";
    public Animator.AnimatorListener LIZLLL;

    public C846240X1n(LottieAnimationView lottieAnimationView) {
        this.LIZ = lottieAnimationView;
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0X1m
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.LIZLLL;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.LIZLLL;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationStart(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.LIZLLL;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationCancel(animation);
                }
                C846240X1n c846240X1n = this.a;
                c846240X1n.LIZLLL = null;
                UIUtils.setViewVisibility(c846240X1n.LIZ, 8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.LIZLLL;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
                C846240X1n c846240X1n = this.a;
                c846240X1n.LIZLLL = null;
                UIUtils.setViewVisibility(c846240X1n.LIZ, 8);
            }
        };
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(animatorListener);
        }
    }

    public final void LIZ(C1129790fOg config, C846250X1o c846250X1o) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZ != null && this.LIZIZ.length() != 0 && this.LIZJ.length() != 0) {
            this.LIZLLL = c846250X1o;
            try {
                ResLoaderExtensionKt.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, new ALambdaS493S0200000_20(this, c846250X1o, 93));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ani1.gec14", "plani", "java/lang/Exception", ProfileManager.VERSION);
                c846250X1o.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        c846250X1o.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
    }
}
