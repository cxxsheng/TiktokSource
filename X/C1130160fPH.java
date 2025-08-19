package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130160fPH {
    public final LottieAnimationView LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Animator.AnimatorListener LIZLLL;

    public final void LIZ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZ != null) {
            boolean z = true;
            if (this.LIZIZ.length() != 0 && this.LIZJ.length() != 0) {
                LottieAnimationView lottieAnimationView = this.LIZ;
                if (lottieAnimationView == null || !lottieAnimationView.isAnimating()) {
                    z = false;
                }
                if (z) {
                    this.LIZ.cancelAnimation();
                    this.LIZ.setProgress(0.0f);
                }
                this.LIZLLL = animatorListener;
                UIUtils.setViewVisibility(this.LIZ, 0);
                this.LIZ.setAnimation(this.LIZIZ);
                this.LIZ.setImageAssetsFolder(this.LIZJ);
                this.LIZ.setProgress(0.0f);
                this.LIZ.setRepeatCount(0);
                this.LIZ.playAnimation();
                return;
            }
        }
        animatorListener.onAnimationCancel(ValueAnimator.ofInt(new int[0]));
    }

    public C1130160fPH(LottieAnimationView lottieAnimationView, String jsonFileAssetsPath, String imageAssetsFolderPath) {
        Intrinsics.checkNotNullParameter(jsonFileAssetsPath, "jsonFileAssetsPath");
        Intrinsics.checkNotNullParameter(imageAssetsFolderPath, "imageAssetsFolderPath");
        this.LIZ = lottieAnimationView;
        this.LIZIZ = jsonFileAssetsPath;
        this.LIZJ = imageAssetsFolderPath;
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0fPG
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
                C1130160fPH c1130160fPH = this.a;
                c1130160fPH.LIZLLL = null;
                UIUtils.setViewVisibility(c1130160fPH.LIZ, 8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = this.a.LIZLLL;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
                C1130160fPH c1130160fPH = this.a;
                c1130160fPH.LIZLLL = null;
                UIUtils.setViewVisibility(c1130160fPH.LIZ, 8);
            }
        };
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(animatorListener);
        }
    }
}
