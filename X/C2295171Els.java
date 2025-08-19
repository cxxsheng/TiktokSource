package X;

import android.animation.Animator;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;

/* renamed from: X.1Els, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2295171Els implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C2295161Elr a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
    }

    public C2295171Els(C2295161Elr c2295161Elr) {
        this.a = c2295161Elr;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C2295161Elr c2295161Elr = this.a;
        c2295161Elr.f4848m = 1.0f;
        c2295161Elr.w = 1.0f;
        c2295161Elr.x = 0;
        ((ArrayList) c2295161Elr.u).clear();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C2295161Elr c2295161Elr = this.a;
        c2295161Elr.f4848m = 1.0f;
        c2295161Elr.w = 0.0f;
        c2295161Elr.x = 0;
        ((ArrayList) c2295161Elr.u).clear();
        this.a.LIZ();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        if (this.a.getCallback() == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WaterMelonLoadingDrawable$1_onAnimationRepeat");
            transmitHandler.post(new Runnable() { // from class: X.1Elv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.stop();
                }
            });
        } else {
            C2295161Elr c2295161Elr = this.a;
            c2295161Elr.x++;
            c2295161Elr.LIZ();
        }
    }
}
