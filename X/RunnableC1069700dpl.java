package X;

import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1069700dpl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AudioRecordAnimView a;

    public RunnableC1069700dpl(AudioRecordAnimView audioRecordAnimView) {
        this.a = audioRecordAnimView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final AudioRecordAnimView audioRecordAnimView = this.a;
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(audioRecordAnimView, 12));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0dpm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                audioRecordAnimView.setCurRunningAnim(2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                audioRecordAnimView.setVisibility(8);
                audioRecordAnimView.setCurRunningAnim(0);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
