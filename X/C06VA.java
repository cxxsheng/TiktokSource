package X;

import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06VA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06VA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2312561FXf a;

    public C06VA(C2312561FXf c2312561FXf) {
        this.a = c2312561FXf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        final C2312561FXf c2312561FXf = this.a;
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(c2312561FXf, 48));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06VB
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c2312561FXf.hide(true);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
