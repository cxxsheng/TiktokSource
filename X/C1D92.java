package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.ss.android.ugc.aweme.pineapple.RPBtnSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1D92, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D92 {
    public final long LIZ;
    public Animator LIZIZ;
    public Disposable LIZJ;
    public Function0<Unit> LIZLLL;

    public final void LIZ() {
        Animator animator = this.LIZIZ;
        if (animator != null) {
            animator.cancel();
        }
        this.LIZIZ = null;
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
    }

    public C1D92(long j) {
        this.LIZ = j;
    }

    public final void LIZIZ(final View view) {
        float f;
        if (view == null) {
            return;
        }
        Function0<Unit> function0 = this.LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
        view.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        int height = RPBtnSettings.LIZ().getHeight();
        if (height > 0) {
            f = height;
        } else {
            f = 36.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C901003Xh.LIZ(f), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 215));
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfFloat.setDuration(300L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 214));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.08ly
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                if (view.getTranslationY() != 0.0f) {
                    view.setTranslationY(0.0f);
                }
            }
        });
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(250L);
        animatorSet.playTogether(CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{valueAnimatorOfFloat, valueAnimatorOfFloat2}));
        animatorSet.start();
        this.LIZIZ = animatorSet;
    }
}
