package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.154Q, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154Q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C154P a;

    public C154Q(C154P c154p) {
        this.a = c154p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C154P c154p = this.a;
        View view = c154p.a;
        float[] fArr = c154p.b;
        ObjectAnimator scaleXAnimatorBig = ObjectAnimator.ofFloat(view, "scaleX", Arrays.copyOf(fArr, fArr.length));
        Intrinsics.checkExpressionValueIsNotNull(scaleXAnimatorBig, "scaleXAnimatorBig");
        scaleXAnimatorBig.setDuration(this.a.c);
        C154P c154p2 = this.a;
        View view2 = c154p2.a;
        float[] fArr2 = c154p2.b;
        ObjectAnimator scaleYAnimatorBig = ObjectAnimator.ofFloat(view2, "scaleY", Arrays.copyOf(fArr2, fArr2.length));
        Intrinsics.checkExpressionValueIsNotNull(scaleYAnimatorBig, "scaleYAnimatorBig");
        scaleYAnimatorBig.setDuration(this.a.c);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleXAnimatorBig, scaleYAnimatorBig);
        animatorSet.setInterpolator(this.a.d);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.154R
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.a.e.setVisibility(8);
                this.a.a.a.setVisibility(0);
            }
        });
        animatorSet.start();
    }
}
