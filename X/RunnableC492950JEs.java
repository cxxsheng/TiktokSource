package X;

import android.animation.ObjectAnimator;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0JEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC492950JEs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC492980JEv a;
    public final /* synthetic */ LaunchLoadingView b;

    @Override // java.lang.Runnable
    public final void run() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new C492960JEt(this));
        objectAnimatorOfFloat.start();
    }

    public RunnableC492950JEs(LaunchLoadingView launchLoadingView, InterfaceC492980JEv interfaceC492980JEv) {
        this.b = launchLoadingView;
        this.a = interfaceC492980JEv;
    }
}
