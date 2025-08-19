package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0v6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1733670v6g {
    public final ViewGroup LIZ;
    public ObjectAnimator LIZIZ;
    public ObjectAnimator LIZJ;
    public final long LIZLLL;
    public InterfaceC1733720v6l LJ;

    public boolean LIZIZ() {
        throw null;
    }

    public final void LIZ() {
        if (this.LIZJ == null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.LIZ, (Property<ViewGroup, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(this.LIZLLL);
            this.LIZJ = duration;
            Intrinsics.checkNotNull(duration);
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0v6h
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LIZ.setVisibility(8);
                }
            });
        }
        if (this.LIZ.getVisibility() == 8) {
            return;
        }
        ObjectAnimator objectAnimator = this.LIZJ;
        Intrinsics.checkNotNull(objectAnimator);
        if (!objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.LIZJ;
            Intrinsics.checkNotNull(objectAnimator2);
            objectAnimator2.start();
        }
    }

    public final void LIZJ() {
        if (!LIZIZ()) {
            return;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = ObjectAnimator.ofFloat(this.LIZ, (Property<ViewGroup, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(this.LIZLLL);
        }
        if (this.LIZ.getVisibility() == 0) {
            return;
        }
        this.LIZ.setVisibility(0);
        ObjectAnimator objectAnimator = this.LIZIZ;
        Intrinsics.checkNotNull(objectAnimator);
        if (!objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.LIZIZ;
            Intrinsics.checkNotNull(objectAnimator2);
            objectAnimator2.start();
        }
    }

    public C1733670v6g(ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZLLL = 200L;
    }
}
