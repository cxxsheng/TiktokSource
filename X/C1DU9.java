package X;

import Y.AUListenerS27S0201000_48;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.ui.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1DU9, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DU9 implements ITransition {
    public C1DU6 LIZ = new C1DU2();
    public final FrameLayout LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void LIZIZ() {
        this.LIZJ.setVisibility(0);
    }

    public final void LJFF(final C1DU5 c1du5) {
        this.LIZ.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.setInterpolator(new C1774020w9l());
        duration.addUpdateListener(new AUListenerS27S0201000_48(this, this.LIZJ.getMeasuredHeight(), c1du5, 0));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1DUG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.LIZ.LIZ();
                this.b.LIZ();
                c1du5.LIZ();
            }
        });
        duration.start();
    }

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void LIZLLL(float f, int i) {
        this.LIZJ.setTranslationY(i * f);
        this.LIZJ.setAlpha(1.0f - f);
    }

    @Override // com.ss.android.ugc.aweme.music.ui.ITransition
    public final void LJ(float f, int i) {
        this.LIZJ.setTranslationY(i + ((-i) * f));
        this.LIZJ.setAlpha(f);
    }

    public C1DU9(FrameLayout frameLayout, View view, View view2) {
        this.LIZIZ = frameLayout;
        this.LIZLLL = view;
        this.LIZJ = view2;
    }
}
