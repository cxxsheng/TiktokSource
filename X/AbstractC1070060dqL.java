package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0dqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1070060dqL extends AbstractViewOnTouchListenerC1070050dqK {
    public Long a = 0L;

    public abstract void LIZLLL(MotionEvent motionEvent, View view);

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
        if (C3256017z.LIZ) {
            objectAnimatorOfFloat.setDuration(0L);
            return objectAnimatorOfFloat;
        }
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZJ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
        if (C3256017z.LIZ) {
            objectAnimatorOfFloat.setDuration(0L);
            return objectAnimatorOfFloat;
        }
        objectAnimatorOfFloat.setDuration(150L);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final void LIZIZ(MotionEvent motionEvent, View view) {
        LIZLLL(motionEvent, view);
        this.a = 0L;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!C3256017z.LIZ) {
            if (motionEvent.getAction() == 1) {
                this.a = Long.valueOf(System.currentTimeMillis());
            }
            return super.onTouch(view, motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            LIZ(view).start();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            this.a = Long.valueOf(System.currentTimeMillis());
            LIZJ(view).start();
            LIZIZ(motionEvent, view);
            return true;
        }
        if (motionEvent.getAction() == 3) {
            LIZJ(view).start();
            return false;
        }
        return false;
    }
}
