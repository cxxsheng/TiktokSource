package X;

import android.view.animation.Animation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import t.TimonTransmit;

/* renamed from: X.0kYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class AnimationAnimationListenerC1328170kYe implements Animation.AnimationListener {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ LikeLayout b;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0kYf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((LinkedList) this.a.b.a).size() < 3) {
                    AnimationAnimationListenerC1328170kYe animationAnimationListenerC1328170kYe = this.a;
                    ((LinkedList) animationAnimationListenerC1328170kYe.b.a).add(animationAnimationListenerC1328170kYe.a);
                }
                this.a.a.setImageDrawable(null);
                this.a.a.clearAnimation();
                AnimationAnimationListenerC1328170kYe animationAnimationListenerC1328170kYe2 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(animationAnimationListenerC1328170kYe2.b, animationAnimationListenerC1328170kYe2.a);
            }
        });
    }

    public AnimationAnimationListenerC1328170kYe(LikeLayout likeLayout, ImageView imageView) {
        this.b = likeLayout;
        this.a = imageView;
    }
}
