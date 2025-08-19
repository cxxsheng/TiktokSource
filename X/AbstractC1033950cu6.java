package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0cu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1033950cu6 extends AbstractViewOnTouchListenerC1070050dqK {
    public boolean a = true;

    public abstract void LIZLLL(MotionEvent motionEvent, View view);

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZ(View view) {
        if (!this.a) {
            return ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZJ(View view) {
        if (!this.a) {
            return ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final void LIZIZ(MotionEvent motionEvent, View view) {
        LIZLLL(motionEvent, view);
    }
}
