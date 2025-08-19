package X;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0lId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1356680lId implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1583640rCh a;

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.a.f3459m;
        if (textView != null) {
            int height = textView.getHeight();
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.a.f3459m, "alpha", 1.0f, 0.0f).setDuration(500L);
            ValueAnimator duration2 = ValueAnimator.ofInt(height, 0).setDuration(500L);
            duration2.addUpdateListener(new AUListenerS213S0100000_29(this, 126));
            TimonTransmit.android_animation_Animator_addListener(this.a.n, new Animator.AnimatorListener() { // from class: X.0lIe
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    UIUtils.setViewVisibility(this.a.a.f3459m, 8);
                }
            });
            this.a.n.playTogether(duration, duration2);
            this.a.n.start();
        }
    }

    public RunnableC1356680lId(C1583640rCh c1583640rCh) {
        this.a = c1583640rCh;
    }
}
