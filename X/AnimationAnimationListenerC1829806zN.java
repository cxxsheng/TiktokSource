package X;

import Y.ARunnableS342S0100000_3;
import android.view.animation.Animation;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;

/* renamed from: X.06zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class AnimationAnimationListenerC1829806zN implements Animation.AnimationListener {
    public final /* synthetic */ CountDownTimerC1829206zH a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public AnimationAnimationListenerC1829806zN(CountDownTimerC1829206zH countDownTimerC1829206zH) {
        this.a = countDownTimerC1829206zH;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AnchorMainPostOptUtils.post(new ARunnableS342S0100000_3(this, 43));
    }
}
