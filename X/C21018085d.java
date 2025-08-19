package X;

import Y.ARunnableS146S0200000_4;
import android.animation.Animator;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.085d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C21018085d implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ LottieAnimationView a;
    public final /* synthetic */ ChatDiggLayout b;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ChatDiggLayout$2_onAnimationEnd");
        transmitHandler.post(new ARunnableS146S0200000_4(this, this.a, 4));
    }

    public C21018085d(ChatDiggLayout chatDiggLayout, LottieAnimationView lottieAnimationView) {
        this.b = chatDiggLayout;
        this.a = lottieAnimationView;
    }
}
