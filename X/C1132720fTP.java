package X;

import android.animation.Animator;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.0fTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132720fTP extends AbstractC1132730fTQ {
    public final View LIZ;
    public final LottieAnimationView LIZIZ;
    public Animator.AnimatorListener LIZJ;
    public final HashSet LIZLLL = new HashSet(Arrays.asList(2, 3, 5, 8));
    public final ViewOnClickListenerC1129930fOu LJ;
    public final C1132700fTN LJFF;

    @Override // X.AbstractC1132730fTQ
    public final AbstractC1132730fTQ LIZIZ() {
        return this.LJ.getCurShowingLayoutHolder();
    }

    @Override // X.AbstractC1132730fTQ
    public final void LIZJ() {
        super.LIZJ();
        this.LJ.setShouldShowLoadingView(true);
        if (this.LIZIZ.isAnimating()) {
            this.LIZIZ.pauseAnimation();
            this.LIZIZ.setProgress(0.0f);
        }
        UIUtils.setViewVisibility(this.LIZIZ, 8);
    }

    @Override // X.AbstractC1132730fTQ
    public final void LJ(AbstractC1132730fTQ abstractC1132730fTQ) {
        this.LJ.setCurShowingLayoutHolder(abstractC1132730fTQ);
    }

    public final void LJI(int i) {
        this.LIZIZ.setMinAndMaxFrame(BuildConfig.VERSION_CODE, 480);
        this.LIZIZ.loop(true);
        LJFF(i, null);
    }

    public final void LJFF(int i, C1131860fS1 c1131860fS1) {
        if (!this.LIZLLL.contains(Integer.valueOf(i))) {
            return;
        }
        LIZLLL();
        if (c1131860fS1 != null) {
            this.LIZJ = c1131860fS1;
        }
        AbstractC1132730fTQ.LIZ(this.LJ);
        if (this.LIZIZ.isAnimating()) {
            this.LIZIZ.cancelAnimation();
            this.LIZIZ.setProgress(0.0f);
        }
        UIUtils.setViewVisibility(this.LIZIZ, 0);
        UIUtils.setViewVisibility(this.LIZ, 0);
        if (i == 2) {
            this.LIZIZ.setAnimation("gold_pendant_show_2x.json");
        } else if (i == 3) {
            this.LIZIZ.setAnimation("gold_pendant_show_3x.json");
        } else if (i == 5) {
            this.LIZIZ.setAnimation("gold_pendant_show_5x.json");
        } else if (i == 8) {
            this.LIZIZ.setAnimation("gold_pendant_show_8x.json");
        }
        this.LJFF.b.LIZJ();
        this.LIZIZ.playAnimation();
    }

    public C1132720fTP(View view, ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu, C1132700fTN c1132700fTN) {
        this.LIZ = view;
        this.LJ = viewOnClickListenerC1129930fOu;
        this.LJFF = c1132700fTN;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gbd);
        this.LIZIZ = lottieAnimationView;
        lottieAnimationView.setScale(0.2361111f);
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0fTW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Animator.AnimatorListener animatorListener = this.a.LIZJ;
                if (animatorListener != null) {
                    animatorListener.onAnimationCancel(animator);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Animator.AnimatorListener animatorListener = this.a.LIZJ;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animator);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Animator.AnimatorListener animatorListener = this.a.LIZJ;
                if (animatorListener != null) {
                    animatorListener.onAnimationRepeat(animator);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Animator.AnimatorListener animatorListener = this.a.LIZJ;
                if (animatorListener != null) {
                    animatorListener.onAnimationStart(animator);
                }
            }
        });
    }
}
