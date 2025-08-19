package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentSizeSlider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ALT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ALT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MomentSizeSlider a;

    public C1ALT(MomentSizeSlider momentSizeSlider) {
        this.a = momentSizeSlider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MomentSizeSlider.AnimatorHelper animatorHelper = this.a.c;
        MomentSizeSlider.AnimatorHelper.State state = animatorHelper.LJIILL;
        MomentSizeSlider.AnimatorHelper.State state2 = MomentSizeSlider.AnimatorHelper.State.Shown;
        if (state != state2) {
            TimonTransmit.android_view_View_removeCallbacks(animatorHelper.LIZ, animatorHelper.LJIILJJIL);
            Animator animator = animatorHelper.LJII;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimator = animatorHelper.LJIIJ;
            valueAnimator.start();
            animatorHelper.LJII = valueAnimator;
            animatorHelper.LJIILL = state2;
        }
    }
}
