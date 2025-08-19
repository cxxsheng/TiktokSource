package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0dqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractViewOnTouchListenerC1070050dqK implements View.OnTouchListener {
    public abstract Animator LIZ(View view);

    public abstract void LIZIZ(MotionEvent motionEvent, View view);

    public abstract Animator LIZJ(View view);

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, final MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Animator animatorLIZ = LIZ(view);
            TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter(view, motionEvent) { // from class: X.0dqJ
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ View a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    this.b.getClass();
                }
            });
            animatorLIZ.start();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            Animator animatorLIZJ = LIZJ(view);
            TimonTransmit.android_animation_Animator_addListener(animatorLIZJ, new AnimatorListenerAdapter() { // from class: X.0dqM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    this.c.LIZIZ(motionEvent, view);
                }
            });
            animatorLIZJ.start();
            return true;
        }
        if (motionEvent.getAction() == 3) {
            LIZJ(view).start();
        }
        return false;
    }
}
