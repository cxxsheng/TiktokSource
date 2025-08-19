package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1EZI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EZI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ float a = 1.0f;
    public final /* synthetic */ int b = 300;
    public final /* synthetic */ boolean c = false;
    public final /* synthetic */ C1EZB d;

    @Override // java.lang.Runnable
    public final void run() {
        C1EZB c1ezb = this.d;
        if (c1ezb.G2 != RefreshState.Refreshing) {
            return;
        }
        ValueAnimator valueAnimator = c1ezb.P3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d.j = r2.getMeasuredWidth() / 2.0f;
        this.d.y2.LIZJ(RefreshState.PullDownToRefresh);
        C1EZB c1ezb2 = this.d;
        c1ezb2.P3 = ValueAnimator.ofInt(c1ezb2.b, (int) (c1ezb2.v1 * this.a));
        this.d.P3.setDuration(this.b);
        this.d.P3.setInterpolator(new InterpolatorC2287501EYv(0));
        this.d.P3.addUpdateListener(new AUListenerS231S0100000_49(this, 29));
        TimonTransmit.android_animation_Animator_addListener(this.d.P3, new AnimatorListenerAdapter() { // from class: X.1EZN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C1EZB c1ezb3 = this.a.d;
                if (c1ezb3.P3 != null) {
                    c1ezb3.P3 = null;
                    RefreshState refreshState = c1ezb3.C2;
                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                    if (refreshState != refreshState2) {
                        c1ezb3.y2.LIZJ(refreshState2);
                    }
                    this.a.d.setStateRefreshing(!r0.c);
                }
            }
        });
        this.d.P3.start();
    }

    public C1EZI(C1EZB c1ezb) {
        this.d = c1ezb;
    }
}
