package X;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import t.TimonTransmit;

/* renamed from: X.0wlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797540wlh {
    public final View LIZ;
    public final TextView LIZIZ;
    public final Animation LIZJ;
    public final Animation LIZLLL;
    public final RunnableC1797600wln LJ;

    public final boolean LIZ() {
        View view = this.LIZ;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJ);
        this.LJ.run();
        return true;
    }

    public C1797540wlh(View view) {
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pt9);
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx8);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.LIZJ = alphaAnimation;
        alphaAnimation.setDuration(100L);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setAnimationListener(new AnimationAnimationListenerC1797630wlq() { // from class: X.0wlo
            @Override // X.AnimationAnimationListenerC1797630wlq, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view2 = this.a.LIZ;
                if (view2 == null) {
                    return;
                }
                view2.clearAnimation();
            }

            @Override // X.AnimationAnimationListenerC1797630wlq, android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                View view2 = this.a.LIZ;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
            }
        });
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.LIZLLL = alphaAnimation2;
        alphaAnimation2.setDuration(100L);
        alphaAnimation2.setFillAfter(true);
        alphaAnimation2.setAnimationListener(new AnimationAnimationListenerC1797630wlq() { // from class: X.0wlp
            @Override // X.AnimationAnimationListenerC1797630wlq, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view2 = this.a.LIZ;
                if (view2 == null) {
                    return;
                }
                view2.clearAnimation();
                view2.setVisibility(4);
            }
        });
        this.LJ = new RunnableC1797600wln(this);
    }
}
