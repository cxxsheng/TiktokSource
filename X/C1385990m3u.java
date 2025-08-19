package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0m3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385990m3u {
    public final boolean LIZ;
    public View LIZIZ;
    public boolean LIZJ;

    public final void LIZIZ() {
        View view = this.LIZIZ;
        if (view != null && view.getVisibility() == 0) {
            LIZ();
        }
    }

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0m3v
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1385990m3u c1385990m3u = this.a;
                c1385990m3u.LIZJ = false;
                View view = c1385990m3u.LIZIZ;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public C1385990m3u(boolean z) {
        this.LIZ = z;
    }
}
