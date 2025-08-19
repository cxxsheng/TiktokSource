package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0c4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001770c4C implements InterfaceC1001900c4P, InterfaceC1002010c4a {
    public final InterfaceC1001950c4U a;
    public final C1001780c4D b;
    public final int c;

    @Override // X.InterfaceC1001900c4P
    public final InterfaceC1001900c4P x0() {
        return null;
    }

    @Override // X.InterfaceC1001900c4P
    public final int getPriority() {
        return this.c;
    }

    @Override // X.InterfaceC1001900c4P
    public final void F() {
        boolean z;
        ObjectAnimator objectAnimatorOfFloat;
        View contentView = this.b.LIZ.getContentView();
        if (contentView == null) {
            this.a.LIZ(this, false);
            return;
        }
        if (this.b.LIZLLL == R.anim.__res_0x7f01024d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(contentView, "translationY", 0.0f, contentView.getHeight());
            objectAnimatorOfFloat.setDuration(300L);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(contentView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0c4N
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1001770c4C c1001770c4C = this.a;
                c1001770c4C.a.LIZ(c1001770c4C, true);
            }
        });
        View container = this.b.LIZ.getContainer();
        if (container != null) {
            container.setVisibility(0);
        }
        objectAnimatorOfFloat.start();
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1001900c4P interfaceC1001900c4P) {
        return C1001930c4S.LIZ(this, interfaceC1001900c4P);
    }

    public C1001770c4C(InterfaceC1001950c4U animCallback, Context context, C1001780c4D animConfig) {
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        this.a = animCallback;
        this.b = animConfig;
        this.c = 1;
    }
}
