package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.view.View;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.feed.model.BoxData;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.193W, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193W extends C193X {
    public Animator LJIIIIZZ;
    public Animator LJIIIZ;
    public Animator LJIIJ;
    public Animator LJIIJJI;
    public Animator LJIIL;
    public PointF LJIILIIL;
    public PointF LJIILJJIL;
    public PointF LJIILL;
    public PointF LJIILLIIL;
    public PointF LJIIZILJ;
    public PointF LJIJ;
    public Animator LJIJI;
    public Animator LJIJJ;
    public Animator LJIJJLI;

    public final void LJII() {
        Animator animator = this.LJIIJ;
        if (animator != null) {
            animator.start();
        }
        Animator animator2 = this.LJIIJJI;
        if (animator2 != null) {
            animator2.start();
        }
        Animator animator3 = this.LJIIL;
        if (animator3 != null) {
            animator3.start();
        }
        Animator animator4 = this.LJIJI;
        if (animator4 != null) {
            animator4.start();
        }
        Animator animator5 = this.LJIJJ;
        if (animator5 != null) {
            animator5.start();
        }
        Animator animator6 = this.LJIJJLI;
        if (animator6 != null) {
            animator6.start();
        }
    }

    @Override // X.C193X, X.C215186193d, X.C193Z
    public final void LJFF() {
        super.LJFF();
        Animator animator = this.LJIIIIZZ;
        if (animator != null) {
            animator.cancel();
        }
        this.LJIIIIZZ = null;
        Animator animator2 = this.LJIIIZ;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.LJIIIZ = null;
        Animator animator3 = this.LJIIJ;
        if (animator3 != null) {
            animator3.cancel();
        }
        this.LJIIJ = null;
        Animator animator4 = this.LJIIJJI;
        if (animator4 != null) {
            animator4.cancel();
        }
        this.LJIIJJI = null;
        Animator animator5 = this.LJIIL;
        if (animator5 != null) {
            animator5.cancel();
        }
        this.LJIIL = null;
        Animator animator6 = this.LJIJI;
        if (animator6 != null) {
            animator6.cancel();
        }
        this.LJIJI = null;
        Animator animator7 = this.LJIJJ;
        if (animator7 != null) {
            animator7.cancel();
        }
        this.LJIJI = null;
        Animator animator8 = this.LJIJJLI;
        if (animator8 != null) {
            animator8.cancel();
        }
        this.LJIJI = null;
    }

    @Override // X.C215186193d, X.C193Z
    public final void LJ() {
        AdIndicationStateContext adIndicationStateContext = this.LIZ;
        this.LJIILIIL = new PointF(adIndicationStateContext.LJIJJLI.getWidth(), adIndicationStateContext.LJIJJLI.getHeight());
        this.LJIILJJIL = new PointF(adIndicationStateContext.LJIJJ.getWidth(), adIndicationStateContext.LJIJJ.getHeight());
        this.LJIILL = new PointF(adIndicationStateContext.LJIJ.getWidth(), adIndicationStateContext.LJIJ.getHeight());
        AdIndicationStateContext adIndicationStateContext2 = this.LIZ;
        this.LJIILLIIL = new PointF(adIndicationStateContext2.LJIIZILJ.getWidth(), adIndicationStateContext2.LJIIZILJ.getHeight());
        this.LJIIZILJ = new PointF(adIndicationStateContext2.LJIILLIIL.getWidth(), adIndicationStateContext2.LJIILLIIL.getHeight());
        this.LJIJ = new PointF(adIndicationStateContext2.LJIILJJIL.getWidth(), adIndicationStateContext2.LJIILJJIL.getHeight());
    }

    @Override // X.C193Z
    public final void LIZIZ() {
        List<BoxData> listLIZ;
        this.LIZLLL = (PointF) this.LIZ.LIZLLL.getValue();
        this.LIZ.getClass();
        this.LJFF = AdIndicationStateContext.LIZIZ(12.0f);
        IndicatorData indicatorData = this.LIZ.LJFF;
        BoxData indicatorStartBox = null;
        if (indicatorData != null) {
            indicatorStartBox = indicatorData.getIndicatorStartBox();
        }
        C215192193j c215192193jLJI = LJI(indicatorStartBox);
        C193P c193p = this.LIZ.LIZ;
        PointF pointF = c215192193jLJI.LIZ;
        if (pointF != null) {
            c193p.setX(pointF.x);
            C193P c193p2 = this.LIZ.LIZ;
            PointF pointF2 = c215192193jLJI.LIZ;
            if (pointF2 != null) {
                c193p2.setY(pointF2.y);
                int i = c215192193jLJI.LIZIZ;
                if (i != 0) {
                    this.LIZ.LIZ.setLinkState(i);
                }
            }
        }
        C2038807rz c2038807rz = this.LIZ.LJI;
        if (c2038807rz != null && (listLIZ = c2038807rz.LIZ()) != null) {
            ((ArrayList) this.LJ).clear();
            Iterator it = CollectionsKt___CollectionsKt.filterNotNull(listLIZ).iterator();
            while (it.hasNext()) {
                ((ArrayList) this.LJ).add(LJI((BoxData) it.next()));
            }
        }
        if (this.LIZ.LJIIJ == null) {
            this.LJI.postDelayed(new Runnable() { // from class: X.193k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LIZ();
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
        this.LIZ.LIZ.setVisibility(0);
        View target = this.LIZ.LJIILIIL;
        Intrinsics.checkNotNullParameter(target, "target");
        target.setAlpha(0.0f);
        target.setScaleX(0.0f);
        target.setScaleY(0.0f);
        target.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(240L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        this.LJIIIIZZ = animatorSet;
        View target2 = this.LIZ.LJIIL;
        Intrinsics.checkNotNullParameter(target2, "target");
        target2.setAlpha(0.0f);
        target2.setScaleX(0.0f);
        target2.setScaleY(0.0f);
        target2.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(target2, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(target2, "scaleX", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat5, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(target2, "ScaleY", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(110L);
        animatorSet2.setStartDelay(230L);
        animatorSet2.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        this.LJIIIZ = animatorSet2;
        if (this.LIZ.LIZ.getLinkState() == 1) {
            this.LIZ.LJIILJJIL.setVisibility(8);
            this.LIZ.LJIILLIIL.setVisibility(8);
            this.LIZ.LJIIZILJ.setVisibility(8);
            int linkState = this.LIZ.LIZ.getLinkState();
            this.LJIIJ = C193V.LJIIIZ(this.LIZ.LJIJ, this.LJIILL, linkState);
            this.LJIIJJI = C193V.LIZIZ(this.LIZ.LJIJJ, this.LJIILJJIL, linkState);
            this.LJIIL = C193V.LJI(this.LIZ.LJIJJLI, this.LJIILIIL, linkState);
        } else {
            this.LIZ.LJIJ.setVisibility(8);
            this.LIZ.LJIJJ.setVisibility(8);
            this.LIZ.LJIJJLI.setVisibility(8);
            int linkState2 = this.LIZ.LIZ.getLinkState();
            this.LJIIJ = C193V.LJIIIZ(this.LIZ.LJIILJJIL, this.LJIJ, linkState2);
            this.LJIIJJI = C193V.LIZIZ(this.LIZ.LJIILLIIL, this.LJIIZILJ, linkState2);
            this.LJIIL = C193V.LJI(this.LIZ.LJIIZILJ, this.LJIILLIIL, linkState2);
        }
        Runnable runnable = new Runnable() { // from class: X.193f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                Animator animator = this.a.LJIIIIZZ;
                if (animator != null) {
                    animator.start();
                }
                Animator animator2 = this.a.LJIIIZ;
                if (animator2 != null) {
                    animator2.start();
                }
                Animator animator3 = this.a.LJIIJ;
                if (animator3 != null) {
                    animator3.start();
                }
                Animator animator4 = this.a.LJIIJJI;
                if (animator4 != null) {
                    animator4.start();
                }
                Animator animator5 = this.a.LJIIL;
                if (animator5 != null) {
                    animator5.start();
                }
            }
        };
        this.LIZIZ = runnable;
        TimonTransmit.android_view_View_post(this.LIZ.LIZ, runnable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C193W(AdIndicationStateContext stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LJIILIIL = new PointF(0.0f, 0.0f);
        this.LJIILJJIL = new PointF(0.0f, 0.0f);
        this.LJIILL = new PointF(0.0f, 0.0f);
        this.LJIILLIIL = new PointF(0.0f, 0.0f);
        this.LJIIZILJ = new PointF(0.0f, 0.0f);
        this.LJIJ = new PointF(0.0f, 0.0f);
    }
}
