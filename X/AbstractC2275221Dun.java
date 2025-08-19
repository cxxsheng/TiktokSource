package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1Dun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2275221Dun extends AbstractC2275091Dua {
    public abstract void LJI();

    public abstract Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2);

    public abstract Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2);

    @Override // X.AbstractC2275091Dua
    public final void LIZIZ(final C2275191Duk c2275191Duk, final C2275191Duk c2275191Duk2, final Runnable runnable, C2275201Dul c2275201Dul) {
        final C2276291DwW c2276291DwWLIZLLL;
        final View view = c2275191Duk.LIZ;
        final View view2 = c2275191Duk2.LIZ;
        final C2276291DwW c2276291DwWLIZLLL2 = null;
        if (c2275191Duk.LIZJ) {
            c2276291DwWLIZLLL = C2276281DwV.LIZLLL(view);
        } else {
            C2276281DwV.LJ(view);
            c2276291DwWLIZLLL = null;
        }
        if (c2275191Duk2.LIZJ) {
            c2276291DwWLIZLLL2 = C2276281DwV.LIZLLL(view2);
        } else {
            C2276281DwV.LJ(view2);
        }
        view.setVisibility(0);
        this.LIZ.getOverlay().add(view);
        final Animator animatorLJII = LJII(c2275191Duk, c2275191Duk2);
        LJI();
        TimonTransmit.android_animation_Animator_addListener(animatorLJII, new AnimatorListenerAdapter() { // from class: X.1Duo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (c2275191Duk.LIZJ) {
                    C2276281DwV.LJFF(view, c2276291DwWLIZLLL);
                } else {
                    C2276281DwV.LJ(view);
                }
                if (c2275191Duk2.LIZJ) {
                    C2276281DwV.LJFF(view2, c2276291DwWLIZLLL2);
                } else {
                    C2276281DwV.LJ(view2);
                }
                this.h.LIZ.getOverlay().remove(view);
                runnable.run();
            }
        });
        animatorLJII.start();
        c2275201Dul.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Dur
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                animatorLJII.end();
            }
        });
    }

    @Override // X.AbstractC2275091Dua
    public final void LIZLLL(final C2275191Duk c2275191Duk, final C2275191Duk c2275191Duk2, final Runnable runnable, C2275201Dul c2275201Dul) {
        final C2276291DwW c2276291DwWLIZLLL;
        final View view = c2275191Duk.LIZ;
        final View view2 = c2275191Duk2.LIZ;
        final C2276291DwW c2276291DwWLIZLLL2 = null;
        if (c2275191Duk.LIZJ) {
            c2276291DwWLIZLLL = C2276281DwV.LIZLLL(view);
        } else {
            C2276281DwV.LJ(view);
            c2276291DwWLIZLLL = null;
        }
        if (c2275191Duk2.LIZJ) {
            c2276291DwWLIZLLL2 = C2276281DwV.LIZLLL(view2);
        } else {
            C2276281DwV.LJ(view2);
        }
        view.setVisibility(0);
        final float elevation = ViewCompat.getElevation(view);
        if (elevation > 0.0f) {
            ViewCompat.setElevation(view, 0.0f);
        }
        final Animator animatorLJIIIIZZ = LJIIIIZZ(c2275191Duk, c2275191Duk2);
        LJI();
        TimonTransmit.android_animation_Animator_addListener(animatorLJIIIIZZ, new AnimatorListenerAdapter() { // from class: X.1Dup
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!c2275191Duk2.LIZJ) {
                    view.setVisibility(8);
                }
                float f = elevation;
                if (f > 0.0f) {
                    ViewCompat.setElevation(view, f);
                }
                if (c2275191Duk.LIZJ) {
                    C2276281DwV.LJFF(view, c2276291DwWLIZLLL);
                } else {
                    C2276281DwV.LJ(view);
                }
                if (c2275191Duk2.LIZJ) {
                    C2276281DwV.LJFF(view2, c2276291DwWLIZLLL2);
                } else {
                    C2276281DwV.LJ(view2);
                }
                runnable.run();
            }
        });
        animatorLJIIIIZZ.start();
        c2275201Dul.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Duq
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                animatorLJIIIIZZ.end();
            }
        });
    }
}
