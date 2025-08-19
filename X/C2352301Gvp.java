package X;

import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1Gvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352301Gvp {
    public ValueAnimator LIZ;
    public int LIZIZ;
    public final ViewGroup LIZJ;
    public InterfaceC2352381Gvx LIZLLL;

    public final void LIZ() {
        ValueAnimator valueAnimator = this.LIZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.LIZ = null;
        }
        if (this.LIZIZ == 2) {
            this.LIZ = ValueAnimator.ofFloat(1.0f, 0.5f);
        } else {
            this.LIZ = ValueAnimator.ofFloat(0.5f, 1.0f);
        }
        this.LIZ.setDuration(300L);
        this.LIZ.setInterpolator(new LinearInterpolator());
        this.LIZ.addUpdateListener(new AUListenerS233S0100000_51(this, 19));
        TimonTransmit.android_animation_Animator_addListener(this.LIZ, new Animator.AnimatorListener() { // from class: X.1Gvr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LIZJ.setEnabled(true);
                C2352301Gvp c2352301Gvp = this.a;
                if (c2352301Gvp.LIZIZ == 2) {
                    c2352301Gvp.LIZJ.setVisibility(8);
                    InterfaceC2352381Gvx interfaceC2352381Gvx = this.a.LIZLLL;
                    if (interfaceC2352381Gvx != null) {
                        interfaceC2352381Gvx.LIZIZ();
                    }
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                InterfaceC2352381Gvx interfaceC2352381Gvx;
                this.a.LIZJ.setEnabled(false);
                this.a.LIZJ.setVisibility(0);
                C2352301Gvp c2352301Gvp = this.a;
                if (c2352301Gvp.LIZIZ == 1 && (interfaceC2352381Gvx = c2352301Gvp.LIZLLL) != null) {
                    interfaceC2352381Gvx.LIZ();
                }
            }
        });
        this.LIZ.start();
    }

    public C2352301Gvp(ViewGroup viewGroup) {
        this.LIZJ = viewGroup;
    }
}
