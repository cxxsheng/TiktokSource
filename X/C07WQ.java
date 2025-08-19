package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.uicomponent.popover.PopLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07WQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PopLayout a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ AnimatorSet c;

    public C07WQ(PopLayout popLayout, boolean z, AnimatorSet animatorSet) {
        this.a = popLayout;
        this.b = z;
        this.c = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        float f2;
        float f3;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        AnimatorSet.Builder builderWith;
        AnimatorSet.Builder builderWith2;
        AnimatorSet.Builder builderWith3;
        AnimatorSet.Builder builderWith4;
        int x = (int) this.a.getX();
        this.a.setPivotY((int) (this.a.getY() + this.a.getBubbleOffset()));
        this.a.setPivotX(x);
        PopLayout popLayout = this.a;
        float[] fArr = new float[2];
        boolean z = this.b;
        float f4 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(popLayout, "scaleX", fArr);
        long j7 = 200;
        objectAnimatorOfFloat.setDuration(200L);
        PopLayout popLayout2 = this.a;
        float[] fArr2 = new float[2];
        boolean z2 = this.b;
        if (z2) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (!z2) {
            f4 = 0.0f;
        }
        fArr2[1] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(popLayout2, "scaleY", fArr2);
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f);
        long j8 = 500;
        if (this.b) {
            j = 500;
        } else {
            j = 200;
        }
        objectAnimatorOfFloat3.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f);
        if (this.b) {
            j2 = 500;
        } else {
            j2 = 200;
        }
        objectAnimatorOfFloat4.setDuration(j2);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f);
        if (this.b) {
            j7 = 500;
        }
        objectAnimatorOfFloat5.setDuration(j7);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f);
        if (!this.b) {
            j8 = 200;
        }
        objectAnimatorOfFloat6.setDuration(j8);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f, 10.0f);
        if (this.b) {
            j3 = 200;
        } else {
            j3 = 150;
        }
        objectAnimatorOfFloat7.setDuration(j3);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.a, "translationY", 0.0f, -10.0f);
        if (this.b) {
            j4 = 200;
        } else {
            j4 = 150;
        }
        objectAnimatorOfFloat8.setDuration(j4);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, -10.0f);
        if (this.b) {
            j5 = 200;
        } else {
            j5 = 150;
        }
        objectAnimatorOfFloat9.setDuration(j5);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, 10.0f);
        if (this.b) {
            j6 = 200;
        } else {
            j6 = 150;
        }
        objectAnimatorOfFloat10.setDuration(j6);
        this.a.setVisibility(0);
        if (this.b) {
            objectAnimatorOfFloat10.setInterpolator(new C1628110sMQ());
            objectAnimatorOfFloat5.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet.Builder builderPlay = this.c.play(objectAnimatorOfFloat);
            if (builderPlay != null && (builderWith3 = builderPlay.with(objectAnimatorOfFloat2)) != null && (builderWith4 = builderWith3.with(objectAnimatorOfFloat10)) != null) {
                builderWith4.before(objectAnimatorOfFloat5);
            }
        } else {
            objectAnimatorOfFloat5.setInterpolator(new C1628120sMR());
            objectAnimatorOfFloat10.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet.Builder builderPlay2 = this.c.play(objectAnimatorOfFloat);
            if (builderPlay2 != null && (builderWith = builderPlay2.with(objectAnimatorOfFloat2)) != null && (builderWith2 = builderWith.with(objectAnimatorOfFloat5)) != null) {
                builderWith2.after(objectAnimatorOfFloat10);
            }
        }
        AnimatorSet animatorSet = this.c;
        final boolean z3 = this.b;
        final PopLayout popLayout3 = this.a;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07WR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (!z3) {
                    popLayout3.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                if (z3) {
                    popLayout3.setVisibility(0);
                }
            }
        });
        this.c.start();
    }
}
