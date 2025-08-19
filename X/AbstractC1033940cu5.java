package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0cu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1033940cu5 extends AbstractViewOnTouchListenerC1070050dqK {
    public abstract void LIZLLL(MotionEvent motionEvent, View view);

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZJ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final void LIZIZ(MotionEvent motionEvent, View view) {
        LIZLLL(motionEvent, view);
    }
}
