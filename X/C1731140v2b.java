package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExViewStub;

/* renamed from: X.0v2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731140v2b extends ExViewStub {
    public LottieAnimationView a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1cf5;
    }

    public final void LIZJ() {
        tryInflate();
        this.a.setAnimation("im_liteMsgHeavyAnim.json");
        this.a.removeAllAnimatorListeners();
        this.a.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0v2X
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LJ();
            }
        });
        this.a.playAnimation();
    }

    public final void LJ() {
        tryInflate();
        if (!this.a.isAnimating()) {
            this.a.setProgress(1.0f);
            this.a.setAnimation("im_liteMsgHeavyAnim.json");
        }
    }

    public C1731140v2b(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void setVisibility(int i) {
        super.setVisibility(i);
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null && i == 8) {
            lottieAnimationView.cancelAnimation();
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View view) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ozq);
        this.a = lottieAnimationView;
        lottieAnimationView.setRepeatCount(0);
        this.a.setImageAssetsFolder("images");
    }

    public final void LIZLLL(final LottieComposition lottieComposition) {
        tryInflate();
        if (this.a.getComposition() != lottieComposition) {
            this.a.cancelAnimation();
            this.a.setComposition(lottieComposition);
        }
        this.a.removeAllAnimatorListeners();
        this.a.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0v2W
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.LJFF(lottieComposition);
            }
        });
        this.a.playAnimation();
    }

    public final void LJFF(LottieComposition lottieComposition) {
        tryInflate();
        if (!this.a.isAnimating()) {
            if (this.a.getComposition() != lottieComposition) {
                this.a.cancelAnimation();
                this.a.setProgress(1.0f);
                this.a.setComposition(lottieComposition);
            }
            this.a.setProgress(0.0f);
            this.a.setProgress(1.0f);
        }
    }
}
