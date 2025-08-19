package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.animation.Animation;
import androidx.core.view.ViewCompat;
import com.bytedance.scene.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Dug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275151Dug extends AbstractC2275091Dua {
    public final C2275281Dut LIZJ;
    public final C2275281Dut LIZLLL;

    @Override // X.AbstractC2275091Dua
    public final void LJ(Class cls, Class cls2) {
    }

    public C2275151Dug(Activity activity, int i, int i2) {
        this.LIZJ = C2275281Dut.LIZJ(i, activity);
        this.LIZLLL = C2275281Dut.LIZJ(i2, activity);
    }

    @Override // X.AbstractC2275091Dua
    public final void LIZIZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2, final Runnable runnable, C2275201Dul c2275201Dul) {
        final View view = c2275191Duk.LIZ;
        final View view2 = c2275191Duk2.LIZ;
        C2276281DwV.LJ(view);
        C2276281DwV.LJ(view2);
        view.setVisibility(0);
        this.LIZ.getOverlay().add(view);
        RunnableC2274051Dsu runnableC2274051Dsu = new RunnableC2274051Dsu(new Runnable() { // from class: X.1Duf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2276281DwV.LJ(view);
                C2276281DwV.LJ(view2);
                this.d.LIZ.getOverlay().remove(view);
                runnable.run();
            }
        });
        C2275281Dut c2275281Dut = this.LIZJ;
        Animation animation = c2275281Dut.LIZ;
        if (animation != null) {
            C2275281Dut.LIZLLL(animation);
        } else {
            Animator animator = c2275281Dut.LIZIZ;
            if (animator != null && (animator instanceof ValueAnimator)) {
                ((ValueAnimator) animator).reverse();
            }
        }
        this.LIZJ.LIZ(runnableC2274051Dsu);
        this.LIZJ.LJ(view);
        C2275281Dut c2275281Dut2 = this.LIZLLL;
        Animation animation2 = c2275281Dut2.LIZ;
        if (animation2 != null) {
            C2275281Dut.LIZLLL(animation2);
        } else {
            Animator animator2 = c2275281Dut2.LIZIZ;
            if (animator2 != null && (animator2 instanceof ValueAnimator)) {
                ((ValueAnimator) animator2).reverse();
            }
        }
        this.LIZLLL.LIZ(runnableC2274051Dsu);
        this.LIZLLL.LJ(view2);
        c2275201Dul.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Duj
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                this.LIZ.LIZJ.LIZIZ();
                this.LIZ.LIZLLL.LIZIZ();
            }
        });
    }

    @Override // X.AbstractC2275091Dua
    public final void LIZLLL(final C2275191Duk c2275191Duk, final C2275191Duk c2275191Duk2, final Runnable runnable, C2275201Dul c2275201Dul) {
        final View view = c2275191Duk.LIZ;
        final View view2 = c2275191Duk2.LIZ;
        C2276281DwV.LJ(view);
        C2276281DwV.LJ(view2);
        view.setVisibility(0);
        final float elevation = ViewCompat.getElevation(view);
        if (elevation > 0.0f) {
            ViewCompat.setElevation(view, 0.0f);
        }
        if (c2275191Duk.LIZIZ.value < State.VIEW_CREATED.value) {
            this.LIZ.getOverlay().add(view);
        }
        RunnableC2274051Dsu runnableC2274051Dsu = new RunnableC2274051Dsu(new Runnable() { // from class: X.1Duh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!c2275191Duk2.LIZJ) {
                    view.setVisibility(8);
                }
                float f = elevation;
                if (f > 0.0f) {
                    ViewCompat.setElevation(view, f);
                }
                C2276281DwV.LJ(view);
                C2276281DwV.LJ(view2);
                if (c2275191Duk.LIZIZ.value < State.VIEW_CREATED.value) {
                    this.g.LIZ.getOverlay().remove(view);
                }
                runnable.run();
            }
        });
        this.LIZJ.LIZ(runnableC2274051Dsu);
        this.LIZLLL.LIZ(runnableC2274051Dsu);
        this.LIZLLL.LJ(view);
        this.LIZJ.LJ(view2);
        c2275201Dul.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Dui
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                this.LIZ.LIZJ.LIZIZ();
                this.LIZ.LIZLLL.LIZIZ();
            }
        });
    }
}
