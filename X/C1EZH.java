package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1EZH, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EZH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ C1EZE b;

    @Override // java.lang.Runnable
    public final void run() {
        C1EZ3 c1ez3LJFF;
        ValueAnimator valueAnimatorLIZ;
        C1EZB c1ezb = this.b.e;
        if (c1ezb.M && this.a < 0) {
            c1ez3LJFF = c1ezb.u2.LJFF(c1ezb.b);
            if (c1ez3LJFF != null) {
                c1ez3LJFF.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
            }
        } else {
            c1ez3LJFF = null;
        }
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1EZL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C1EZE c1eze = this.a.b;
                C1EZB c1ezb2 = c1eze.e;
                c1ezb2.o3 = false;
                if (c1eze.c) {
                    c1ezb2.LJIILLIIL(true);
                }
                C1EZB c1ezb3 = this.a.b.e;
                if (c1ezb3.C2 == RefreshState.LoadFinish) {
                    c1ezb3.LJIILJJIL(RefreshState.None);
                }
            }
        };
        C1EZE c1eze = this.b;
        C1EZB c1ezb2 = c1eze.e;
        int i = c1ezb2.b;
        if (i > 0) {
            valueAnimatorLIZ = c1ezb2.y2.LIZ(0);
        } else {
            if (c1ez3LJFF == null && i != 0) {
                if (c1eze.c && c1ezb2.G) {
                    int i2 = -c1ezb2.y1;
                    if (i >= i2) {
                        c1ezb2.LJIILJJIL(RefreshState.None);
                    } else {
                        valueAnimatorLIZ = c1ezb2.y2.LIZ(i2);
                    }
                } else {
                    valueAnimatorLIZ = c1ezb2.y2.LIZ(0);
                }
            } else {
                ValueAnimator valueAnimator = c1ezb2.P3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.b.e.P3 = null;
                }
                this.b.e.y2.LIZIZ(0, false);
                this.b.e.y2.LIZJ(RefreshState.None);
            }
            animatorListenerAdapter.onAnimationEnd(null);
        }
        if (valueAnimatorLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, animatorListenerAdapter);
            return;
        }
        animatorListenerAdapter.onAnimationEnd(null);
    }

    public C1EZH(C1EZE c1eze, int i) {
        this.b = c1eze;
        this.a = i;
    }
}
