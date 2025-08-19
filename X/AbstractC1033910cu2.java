package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1033910cu2 extends AbstractViewOnTouchListenerC1070050dqK {
    public abstract void LIZLLL(View view);

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.75f);
        objectAnimatorOfFloat.setDuration(150L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final Animator LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.75f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractViewOnTouchListenerC1070050dqK
    public final void LIZIZ(MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL(view);
    }
}
