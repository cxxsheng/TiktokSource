package X;

import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C994303nu {
    public static boolean LIZIZ = ShareFissionFeedVM.s.LIZ.getBoolean("share_fission_swipe_up_key", false);
    public final LottieAnimationView LIZ;

    public final void LIZ() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.LIZ;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating()) {
            ALog.i("SwipeUpGuideView", "hideSwipeUpAnimation, cancel lottie");
            LottieAnimationView lottieAnimationView3 = this.LIZ;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.cancelAnimation();
            }
        }
        LottieAnimationView lottieAnimationView4 = this.LIZ;
        if ((lottieAnimationView4 != null && lottieAnimationView4.getVisibility() == 8) || (lottieAnimationView = this.LIZ) == null) {
            return;
        }
        lottieAnimationView.setVisibility(8);
    }

    public C994303nu(FragmentActivity fragmentActivity, View view) {
        LottieAnimationView lottieAnimationView;
        QLiveData<Boolean> qLiveData;
        if (view != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zl__res_0x7f0aa706);
        } else {
            lottieAnimationView = null;
        }
        this.LIZ = lottieAnimationView;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.03nv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                boolean z = C994303nu.LIZIZ;
                C994103ns.LIZ();
                this.a.LIZ();
            }
        };
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(animatorListenerAdapter);
        }
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(fragmentActivity);
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.b) != null) {
            qLiveData.observe(fragmentActivity, new AObserverS235S0100000_1(this, 38), false);
        }
    }
}
