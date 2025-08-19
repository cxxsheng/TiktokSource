package X;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationButton;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193U, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193U extends C215186193d {
    public ViewPropertyAnimator LIZLLL;
    public ViewPropertyAnimator LJ;
    public ViewPropertyAnimator LJFF;
    public ViewPropertyAnimator LJI;
    public ViewPropertyAnimator LJII;
    public ViewPropertyAnimator LJIIIIZZ;
    public Animator LJIIIZ;
    public ViewPropertyAnimator LJIIJ;
    public ViewPropertyAnimator LJIIJJI;
    public Animator LJIIL;
    public Animator LJIILIIL;
    public PointF LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public final C215191193i LJIIZILJ;

    @Override // X.C215186193d, X.C193Z
    public final void LJ() {
        AdIndicationStateContext adIndicationStateContext = this.LIZ;
        this.LJIILJJIL = new PointF(adIndicationStateContext.LJJI.getWidth(), adIndicationStateContext.LJJI.getHeight());
        this.LJIILL = adIndicationStateContext.LJIJI.getWidth() + (adIndicationStateContext.LJIJ.getWidth() * 2) + adIndicationStateContext.LJIILIIL.getWidth() + AdIndicationStateContext.LIZIZ(7.0f);
        this.LJIILLIIL = AdIndicationStateContext.LIZIZ(7.0f);
    }

    @Override // X.C215186193d, X.C193Z
    public final void LJFF() {
        super.LJFF();
        Animator animator = this.LJIIIZ;
        if (animator != null) {
            animator.cancel();
        }
        this.LJIIIZ = null;
        ViewPropertyAnimator viewPropertyAnimator = this.LJIIJ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.LJIIJ = null;
        ViewPropertyAnimator viewPropertyAnimator2 = this.LJIIJJI;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        this.LJIIJJI = null;
        Animator animator2 = this.LJIIL;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.LJIIL = null;
        Animator animator3 = this.LJIILIIL;
        if (animator3 != null) {
            animator3.cancel();
        }
        this.LJIILIIL = null;
        ViewPropertyAnimator viewPropertyAnimator3 = this.LJII;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        this.LJII = null;
        ViewPropertyAnimator viewPropertyAnimator4 = this.LIZLLL;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.cancel();
        }
        this.LIZLLL = null;
        ViewPropertyAnimator viewPropertyAnimator5 = this.LJ;
        if (viewPropertyAnimator5 != null) {
            viewPropertyAnimator5.cancel();
        }
        this.LJ = null;
        ViewPropertyAnimator viewPropertyAnimator6 = this.LJFF;
        if (viewPropertyAnimator6 != null) {
            viewPropertyAnimator6.cancel();
        }
        this.LJFF = null;
        ViewPropertyAnimator viewPropertyAnimator7 = this.LJI;
        if (viewPropertyAnimator7 != null) {
            viewPropertyAnimator7.cancel();
        }
        this.LJI = null;
        ViewPropertyAnimator viewPropertyAnimator8 = this.LJIIIIZZ;
        if (viewPropertyAnimator8 != null) {
            viewPropertyAnimator8.cancel();
        }
        this.LJIIIIZZ = null;
        C193T c193t = this.LIZ.LJIIIZ;
        if (c193t != null) {
            c193t.LIZLLL();
        }
        AdIndicationButton adIndicationButton = this.LIZ.LJJIII;
        adIndicationButton.j = adIndicationButton.getLoadingColor();
        this.LIZ.LJIJI.setTranslationX(0.0f);
        this.LIZ.LJIILL.setTranslationX(0.0f);
        this.LIZ.LJIILLIIL.setScaleX(1.0f);
        this.LIZ.LJIILLIIL.setScaleY(1.0f);
        this.LIZ.LJIILLIIL.setVisibility(4);
        this.LIZ.LJIJJ.setScaleX(1.0f);
        this.LIZ.LJIJJ.setScaleY(1.0f);
        this.LIZ.LJIJJ.setVisibility(4);
        this.LIZ.LJJIII.setShowAnimatorFinish(false);
        this.LIZ.LJJIII.setBackgroundResource(R.drawable.__res_0x7f0840c8);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x03c3  */
    @Override // X.C193Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C193U.LIZIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.193i] */
    public C193U(AdIndicationStateContext stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LJIILJJIL = new PointF(0.0f, 0.0f);
        this.LJIIZILJ = new Animator.AnimatorListener() { // from class: X.193i
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ();
            }
        };
    }
}
