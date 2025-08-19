package X;

import Y.ARunnableS347S0100000_11;
import android.view.animation.Animation;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;

/* renamed from: X.0J2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class AnimationAnimationListenerC489890J2y implements Animation.AnimationListener {
    public final /* synthetic */ C0J2B a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public AnimationAnimationListenerC489890J2y(C0J2B c0j2b) {
        this.a = c0j2b;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        BdpPool.postMain(new ARunnableS347S0100000_11(this, 36));
    }
}
