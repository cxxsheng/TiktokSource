package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1EZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2287701EZp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ RunnableC2287661EZl b;

    @Override // java.lang.Runnable
    public final void run() {
        C2287531EYy c2287531EYyLJ;
        ValueAnimator valueAnimatorLIZ;
        SmartRefreshLayout smartRefreshLayout = this.b.e;
        if (smartRefreshLayout.M && this.a < 0) {
            c2287531EYyLJ = smartRefreshLayout.u2.LJ(smartRefreshLayout.b);
            if (c2287531EYyLJ != null) {
                c2287531EYyLJ.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
            }
        } else {
            c2287531EYyLJ = null;
        }
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1EZt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RunnableC2287661EZl runnableC2287661EZl = this.a.b;
                SmartRefreshLayout smartRefreshLayout2 = runnableC2287661EZl.e;
                smartRefreshLayout2.o3 = false;
                if (runnableC2287661EZl.c) {
                    smartRefreshLayout2.LJJI(true);
                }
                SmartRefreshLayout smartRefreshLayout3 = this.a.b.e;
                if (smartRefreshLayout3.C2 == RefreshState.LoadFinish) {
                    smartRefreshLayout3.LJIJJ(RefreshState.None);
                }
            }
        };
        RunnableC2287661EZl runnableC2287661EZl = this.b;
        SmartRefreshLayout smartRefreshLayout2 = runnableC2287661EZl.e;
        int i = smartRefreshLayout2.b;
        if (i > 0) {
            valueAnimatorLIZ = smartRefreshLayout2.y2.LIZ(0);
        } else {
            if (c2287531EYyLJ == null && i != 0) {
                if (runnableC2287661EZl.c && smartRefreshLayout2.G) {
                    int i2 = -smartRefreshLayout2.y1;
                    if (i >= i2) {
                        smartRefreshLayout2.LJIJJ(RefreshState.None);
                    } else {
                        valueAnimatorLIZ = smartRefreshLayout2.y2.LIZ(i2);
                    }
                } else {
                    valueAnimatorLIZ = smartRefreshLayout2.y2.LIZ(0);
                }
            } else {
                ValueAnimator valueAnimator = smartRefreshLayout2.P3;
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

    public RunnableC2287701EZp(RunnableC2287661EZl runnableC2287661EZl, int i) {
        this.b = runnableC2287661EZl;
        this.a = i;
    }
}
