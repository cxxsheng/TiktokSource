package X;

import android.animation.Animator;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.TempoLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* renamed from: X.0yl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874040yl5<T> implements LottieListener<LottieComposition> {
    public final /* synthetic */ TempoLottieView LIZ;

    public C1874040yl5(TempoLottieView tempoLottieView) {
        this.LIZ = tempoLottieView;
    }

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(LottieComposition lottieComposition) {
        LottieComposition lottieComposition2 = lottieComposition;
        if (lottieComposition2 != null) {
            ExtKt.LIZ(this.LIZ, new ALambdaS868S0100000_37(this, 130));
            this.LIZ.setComposition(lottieComposition2);
            final TempoLottieView tempoLottieView = this.LIZ;
            tempoLottieView.setSpeed(tempoLottieView.g);
            tempoLottieView.setAutoplay(tempoLottieView.h);
            tempoLottieView.setAutoReverse(tempoLottieView.i);
            tempoLottieView.setLoopCount(tempoLottieView.j);
            tempoLottieView.setStartProgress(tempoLottieView.k);
            tempoLottieView.setEndProgress(tempoLottieView.l);
            tempoLottieView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0yl8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Function0<Unit> function0 = tempoLottieView.b;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Function0<Unit> function0 = tempoLottieView.a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
    }
}
