package X;

import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06V4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06V4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C06V1 a;
    public final /* synthetic */ C06V3 b;

    public C06V4(C06V1 c06v1, C06V3 c06v3) {
        this.a = c06v1;
        this.b = c06v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width;
        C06V1 c06v1 = this.a;
        TextView textView = c06v1.c;
        if (textView != null) {
            width = textView.getWidth();
        } else {
            width = 0;
        }
        c06v1.h = width;
        final C06V1 c06v12 = this.a;
        C06V3 c06v3 = this.b;
        TextView textView2 = c06v12.c;
        LinearLayout linearLayout = c06v12.a;
        if (linearLayout != null && textView2 != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setStartDelay(c06v3.LIZJ * 1000);
            objectAnimatorOfFloat2.setDuration(600L);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c06v12.h, 0);
            valueAnimatorOfInt.setDuration(600L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(c06v12, 3));
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06TX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    c06v12.i = null;
                }
            });
            animatorSet.start();
            c06v12.i = animatorSet;
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, c06v12.h);
            valueAnimatorOfInt2.setDuration(600L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS191S0100000_3(c06v12, 4));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(600L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setStartDelay(c06v3.LIZJ * 1000);
            objectAnimatorOfFloat4.setDuration(600L);
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(c06v12.h, 0);
            valueAnimatorOfInt3.setDuration(600L);
            valueAnimatorOfInt3.addUpdateListener(new AUListenerS191S0100000_3(c06v12, 5));
            animatorSet2.playSequentially(valueAnimatorOfInt2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, valueAnimatorOfInt3);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.06V6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    C06V1 c06v13 = c06v12;
                    if (c06v13.k) {
                        c06v13.Jg();
                    }
                }
            });
            c06v12.j = animatorSet2;
        }
    }
}
