package X;

import android.view.animation.Animation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import t.TimonTransmit;

/* renamed from: X.0kYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class AnimationAnimationListenerC1328190kYg implements Animation.AnimationListener {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ DiggLayout b;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0kYh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((LinkedList) this.a.b.a).size() < 3) {
                    AnimationAnimationListenerC1328190kYg animationAnimationListenerC1328190kYg = this.a;
                    ((LinkedList) animationAnimationListenerC1328190kYg.b.a).add(animationAnimationListenerC1328190kYg.a);
                }
                this.a.a.setImageDrawable(null);
                this.a.a.clearAnimation();
                AnimationAnimationListenerC1328190kYg animationAnimationListenerC1328190kYg2 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(animationAnimationListenerC1328190kYg2.b, animationAnimationListenerC1328190kYg2.a);
            }
        });
    }

    public AnimationAnimationListenerC1328190kYg(DiggLayout diggLayout, ImageView imageView) {
        this.b = diggLayout;
        this.a = imageView;
    }
}
