package X;

import android.view.View;
import android.view.animation.Animation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0RZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class RunnableC702310RZy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C702290RZw a;

    @Override // java.lang.Runnable
    public final void run() {
        Animation animationLIZ = C702340Ra1.LIZ(1.0f, 0.0f, 300L);
        animationLIZ.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Ra0
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.a.hide(true);
            }
        });
        View view = this.a.f;
        if (view != null) {
            view.startAnimation(animationLIZ);
        }
    }

    public RunnableC702310RZy(C702290RZw c702290RZw) {
        this.a = c702290RZw;
    }
}
