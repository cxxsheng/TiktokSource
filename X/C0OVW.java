package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.ec.core.utils.rotation.RotationHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0OVW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RotationHandler<Object> a;

    public C0OVW(RotationHandler<Object> rotationHandler) {
        this.a = rotationHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RotationHandler<Object> rotationHandler = this.a;
        rotationHandler.LJII = rotationHandler.getNextIndex(rotationHandler.LJII);
        RotationHandler<Object> rotationHandler2 = this.a;
        int i = rotationHandler2.LJII;
        if (i >= 0 && i < rotationHandler2.getRotationData().size()) {
            final RotationHandler<Object> rotationHandler3 = this.a;
            int i2 = rotationHandler3.LJIIIIZZ;
            int i3 = (i2 + 1) % 2;
            rotationHandler3.LJIIIIZZ = i3;
            rotationHandler3.rotate(i3, rotationHandler3.LIZ.get(rotationHandler3.LJII));
            final View rotationLayout = rotationHandler3.getRotationLayout(i3);
            final View rotationLayout2 = rotationHandler3.getRotationLayout(i2);
            ValueAnimator valueAnimatorCreateFadeInAnimation = rotationHandler3.createFadeInAnimation(rotationLayout);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateFadeInAnimation, new AnimatorListenerAdapter() { // from class: X.03a2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    rotationHandler3.resetAnimationState(rotationLayout);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    rotationLayout.setVisibility(0);
                }
            });
            valueAnimatorCreateFadeInAnimation.start();
            rotationHandler3.LJ = valueAnimatorCreateFadeInAnimation;
            ValueAnimator valueAnimatorCreateFadeOutAnimation = rotationHandler3.createFadeOutAnimation(rotationLayout2);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorCreateFadeOutAnimation, new AnimatorListenerAdapter() { // from class: X.03a3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    rotationLayout2.setVisibility(8);
                    rotationHandler3.resetAnimationState(rotationLayout2);
                }
            });
            valueAnimatorCreateFadeOutAnimation.start();
            rotationHandler3.LJFF = valueAnimatorCreateFadeOutAnimation;
            RotationHandler<Object> rotationHandler4 = this.a;
            long nextRotationTime = rotationHandler4.getNextRotationTime(rotationHandler4.LJII);
            rotationHandler4.LJI.postDelayed(new C0OVW(rotationHandler4), nextRotationTime);
            return;
        }
        this.a.onRotationEnd();
    }
}
