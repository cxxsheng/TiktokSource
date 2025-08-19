package X;

import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1GxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353341GxV {
    public final VerticalViewPager LIZ;
    public float LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final InterpolatorC836940Wld LJFF;
    public final InterpolatorC836940Wld LJI;
    public final long LJII;
    public int LJIIIIZZ;
    public AnimatorSet LJIIIZ;

    public final void LIZ() {
        this.LIZIZ = (this.LIZJ / 100) * (-1.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(this.LIZLLL);
        valueAnimatorOfInt.setInterpolator(this.LJFF);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS233S0100000_51(this, 18));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.1GxY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                VerticalViewPager verticalViewPager = this.a.LIZ;
                if (verticalViewPager.v1) {
                    verticalViewPager.LJ();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.LIZLLL();
                this.a.LJIIIIZZ = 0;
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(100, 0);
        valueAnimatorOfInt2.setDuration(this.LJ);
        valueAnimatorOfInt2.setInterpolator(this.LJI);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS233S0100000_51(this, 17));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.1GxX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.LIZLLL();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                VerticalViewPager verticalViewPager = this.a.LIZ;
                if (verticalViewPager.v1) {
                    verticalViewPager.LJ();
                }
                this.a.LJIIIIZZ = 0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                VerticalViewPager verticalViewPager = this.a.LIZ;
                if (verticalViewPager.v1) {
                    verticalViewPager.LJ();
                }
                this.a.LJIIIIZZ = 0;
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt2).after(this.LJII).after(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.1GxW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                VerticalViewPager verticalViewPager = this.a.LIZ;
                if (verticalViewPager.v1) {
                    verticalViewPager.LJ();
                }
                this.a.LJIIIIZZ = 0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                VerticalViewPager verticalViewPager = this.a.LIZ;
                if (verticalViewPager.v1) {
                    verticalViewPager.LJ();
                }
                this.a.LJIIIIZZ = 0;
            }
        });
        animatorSet.start();
        this.LJIIIZ = animatorSet;
    }

    public C2353341GxV(VerticalViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = viewPager;
        this.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZLLL = 350L;
        this.LJ = 350L;
        this.LJFF = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
        this.LJI = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
        this.LJII = PageSessionHandleDelay.DEFAULT;
    }
}
