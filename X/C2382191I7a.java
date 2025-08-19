package X;

import Y.AUListenerS237S0200000_52;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1I7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382191I7a {
    public final View LIZ;
    public Animator LIZIZ;
    public Animator LIZJ;
    public Runnable LIZLLL;
    public final int LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final long LJFF = 200;
    public final long LJI = 1200;

    public final void LIZIZ() {
        View view = this.LIZ;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        Animator animator = this.LIZIZ;
        if (animator != null) {
            animator.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final ALambdaS883S0100000_52 aLambdaS883S0100000_52 = new ALambdaS883S0100000_52(this, 142);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1I7b
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                aLambdaS883S0100000_52.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                aLambdaS883S0100000_52.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.LIZ;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                C2382191I7a.LIZ(0.0f, this.a.LIZ);
                C2382191I7a.LIZJ(0.0f, this.a.LIZ);
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS237S0200000_52(valueAnimatorOfFloat, this, 1));
        valueAnimatorOfFloat.setDuration(this.LJFF);
        this.LIZIZ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public C2382191I7a(View view) {
        this.LIZ = view;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._24__res_0x7f0abcf9);
        }
    }

    public static void LIZ(float f, View view) {
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public static void LIZJ(float f, View view) {
        if (view != null) {
            view.setTranslationY(f);
        }
    }
}
