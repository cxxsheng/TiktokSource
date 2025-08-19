package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FID, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FID implements InterfaceC1375630lnC, ITransition {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public InterfaceC696820REv LIZLLL;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZJ.setVisibility(0);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        this.LIZ.addView(this.LIZIZ);
        this.LIZIZ.setAlpha(0.0f);
        final C696830REw c696830REw = (C696830REw) iTransition;
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.1FIE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL.LIZIZ();
                this.a.LIZIZ();
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZIZ();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.setInterpolator(new C1774010w9k());
                duration.addUpdateListener(new AUListenerS28S0201000_50(this.a.LIZJ.getMeasuredHeight(), this.a, c696830REw, 12));
                final C1FID c1fid = this.a;
                final ITransition iTransition3 = c696830REw;
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FIG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        c1fid.LIZLLL.onShowEnd();
                        c1fid.getClass();
                        ITransition iTransition4 = iTransition3;
                        if (iTransition4 != null) {
                            iTransition4.onShowEnd();
                        }
                    }
                });
                duration.start();
            }
        });
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZLLL.LIZJ();
        iTransition.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(new C1774020w9l());
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZJ.getMeasuredHeight(), this, c696830REw, 11));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FIF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL.LIZ();
                this.a.LIZ();
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZ();
                }
            }
        });
        duration.start();
    }

    public C1FID(FrameLayout mRoot, View mSelf, View mDestView) {
        Intrinsics.checkNotNullParameter(mRoot, "mRoot");
        Intrinsics.checkNotNullParameter(mSelf, "mSelf");
        Intrinsics.checkNotNullParameter(mDestView, "mDestView");
        this.LIZ = mRoot;
        this.LIZIZ = mSelf;
        this.LIZJ = mDestView;
        this.LIZLLL = new C0SKB();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZIZ.setAlpha(f);
        this.LIZJ.setTranslationY(i2 + ((i - i2) * f));
        this.LIZJ.setAlpha(f);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
        this.LIZJ.setAlpha(1 - f);
    }
}
