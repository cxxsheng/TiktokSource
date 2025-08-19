package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.editSticker.text.view.SizeSlider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ALW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ALW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SizeSlider a;

    public C1ALW(SizeSlider sizeSlider) {
        this.a = sizeSlider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SizeSlider.AnimatorHelper animatorHelper = this.a.c;
        SizeSlider.AnimatorHelper.State state = animatorHelper.LJIILL;
        SizeSlider.AnimatorHelper.State state2 = SizeSlider.AnimatorHelper.State.Shown;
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
