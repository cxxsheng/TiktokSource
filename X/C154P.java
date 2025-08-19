package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.154P, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154P extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ long c = 100;
    public final /* synthetic */ Interpolator d;
    public final /* synthetic */ View e;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCoinPendantView$switchScaleView$1_onAnimationEnd");
        transmitHandler.postDelayed(new C154Q(this), 100L);
    }

    public C154P(View view, float[] fArr, Interpolator interpolator, View view2) {
        this.a = view;
        this.b = fArr;
        this.d = interpolator;
        this.e = view2;
    }
}
