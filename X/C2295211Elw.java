package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.1Elw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295211Elw extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C2296601EoB a;

    public C2295211Elw(C2296601EoB c2296601EoB) {
        this.a = c2296601EoB;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        if (this.a.getCallback() == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LottieLoadingDrawable$3_onAnimationRepeat");
            transmitHandler.post(new Runnable() { // from class: X.1Elx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.stop();
                }
            });
        }
    }
}
