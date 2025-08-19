package X;

import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1429005bp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final View[] views) {
        Intrinsics.checkNotNullParameter(views, "views");
        View view = (View) ArraysKt___ArraysKt.firstOrNull(views);
        if (view != null && view.getVisibility() == 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(views, 40));
            final Function0 function0 = null;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.05bn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                        return;
                    }
                    for (View view2 : views) {
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
        }
    }

    public static void LIZIZ(final View[] views) {
        Intrinsics.checkNotNullParameter(views, "views");
        View view = (View) ArraysKt___ArraysKt.firstOrNull(views);
        if (view != null && view.getVisibility() != 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(views, 41));
            final Function0 function0 = null;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.05bo
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                        return;
                    }
                    for (View view2 : views) {
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
        }
    }
}
