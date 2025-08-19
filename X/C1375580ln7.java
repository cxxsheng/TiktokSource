package X;

import Y.ARunnableS162S0200000_29;
import Y.ARunnableS365S0100000_29;
import Y.AUListenerS24S0201000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0ln7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1375580ln7 implements InterfaceC1375630lnC, ITransition {
    public InterfaceC696820REv LIZ = new C0SKB();
    public final FrameLayout LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final TransmitHandler LJ;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZJ.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        this.LJ.post(new ARunnableS365S0100000_29(this, 12));
    }

    @Override // X.InterfaceC1375630lnC
    public void setTransitionListener(InterfaceC696820REv interfaceC696820REv) {
        this.LIZ = interfaceC696820REv;
    }

    @Override // X.InterfaceC1375630lnC
    public void startTransition(ITransition iTransition) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        this.LIZIZ.addView(this.LIZLLL);
        TimonTransmit.android_view_View_post(this.LIZIZ, new ARunnableS162S0200000_29(this, iTransition, 4));
    }

    @Override // X.InterfaceC1375630lnC
    public void endTransition(final ITransition iTransition) {
        this.LIZ.LIZJ();
        iTransition.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.addUpdateListener(new AUListenerS24S0201000_29(iTransition, this.LIZJ.getMeasuredHeight(), this, 1));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0ln8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (!ViewCompat.isAttachedToWindow(this.b.LIZLLL)) {
                    return;
                }
                this.b.LIZ.LIZ();
                this.b.LIZ();
                iTransition.LIZ();
            }
        });
        duration.start();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZJ.setTranslationY(i2 + ((i - i2) * f));
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
    }

    public C1375580ln7(FrameLayout frameLayout, View view, View view2) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ChooseStickerTransition_<init>_mHandler");
        this.LJ = transmitHandler;
        this.LIZIZ = frameLayout;
        this.LIZLLL = view;
        this.LIZJ = view2;
    }
}
