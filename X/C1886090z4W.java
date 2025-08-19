package X;

import Y.ARunnableS373S0100000_37;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0z4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886090z4W implements AnimationListener {
    public final /* synthetic */ AnimatedDrawable2 a;
    public final /* synthetic */ C1886080z4V b;

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
        CrashlyticsWrapper.log(4, "DmHelper", "ChatDiggLayout->showLikeView->onAnimationRepeat");
        this.a.stop();
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
        CrashlyticsWrapper.log(4, "DmHelper", "ChatDiggLayout->showLikeView->onAnimationStart");
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        CrashlyticsWrapper.log(4, "DmHelper", "ChatDiggLayout->showLikeView->onAnimationStop");
        if (this.b.LIZ.c != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                this.b.LIZ.c.setVisibility(8);
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ChatDiggLayout$1$1_onAnimationStop");
            transmitHandler.post(new ARunnableS373S0100000_37(this, 10));
        }
    }

    public C1886090z4W(C1886080z4V c1886080z4V, AnimatedDrawable2 animatedDrawable2) {
        this.b = c1886080z4V;
        this.a = animatedDrawable2;
    }
}
