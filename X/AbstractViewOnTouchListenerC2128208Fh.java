package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08Fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractViewOnTouchListenerC2128208Fh implements View.OnTouchListener {
    public abstract void LIZ(boolean z, View view, MotionEvent motionEvent);

    public void LIZIZ(MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public abstract void LIZJ(MotionEvent motionEvent, View view);

    public abstract Animator LIZLLL(View view);

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(final View v, final MotionEvent event) {
        long j;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            final boolean z = false;
            if (action != 1) {
                if (action != 3) {
                    return false;
                }
                LIZIZ(event, v);
                Animator animatorLIZLLL = LIZLLL(v);
                TimonTransmit.android_animation_Animator_addListener(animatorLIZLLL, new AnimatorListenerAdapter() { // from class: X.07xT
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        AbstractViewOnTouchListenerC2128208Fh abstractViewOnTouchListenerC2128208Fh = this.a;
                        View view = v;
                        MotionEvent event2 = event;
                        abstractViewOnTouchListenerC2128208Fh.getClass();
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(event2, "event");
                    }
                });
                animatorLIZLLL.start();
                return false;
            }
            int scaledTouchSlop = ViewConfiguration.get(v.getContext()).getScaledTouchSlop();
            float x = event.getX();
            float y = event.getY();
            float f = scaledTouchSlop;
            float f2 = -f;
            if (x >= f2 && y >= f2 && x < (v.getRight() - v.getLeft()) + f && y < (v.getBottom() - v.getTop()) + f) {
                z = true;
            }
            ((AbstractC2128308Fi) this).a = System.currentTimeMillis();
            Animator animatorLIZLLL2 = LIZLLL(v);
            if (C3256017z.LIZ) {
                LIZ(z, v, event);
            } else {
                TimonTransmit.android_animation_Animator_addListener(animatorLIZLLL2, new AnimatorListenerAdapter() { // from class: X.07xU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        this.a.LIZ(z, v, event);
                    }
                });
            }
            animatorLIZLLL2.start();
            return true;
        }
        LIZJ(event, v);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.5f);
        boolean z2 = C3256017z.LIZ;
        if (z2) {
            j = 0;
        } else {
            j = 150;
        }
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        if (!z2) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07xS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    AbstractViewOnTouchListenerC2128208Fh abstractViewOnTouchListenerC2128208Fh = this.a;
                    View view = v;
                    MotionEvent event2 = event;
                    abstractViewOnTouchListenerC2128208Fh.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event2, "event");
                }
            });
        }
        objectAnimatorOfFloat.start();
        return true;
    }
}
