package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1E9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class AnimationAnimationListenerC2280921E9n implements Animation.AnimationListener {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ C1E9W c;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1E9m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimationAnimationListenerC2280921E9n animationAnimationListenerC2280921E9n = this.a;
                animationAnimationListenerC2280921E9n.a.endViewTransition(animationAnimationListenerC2280921E9n.b);
                LIZ();
            }
        });
    }

    public AnimationAnimationListenerC2280921E9n(View view, ViewGroup viewGroup, C1E9W c1e9w) {
        this.a = viewGroup;
        this.b = view;
        this.c = c1e9w;
    }
}
