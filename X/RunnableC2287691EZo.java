package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1EZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2287691EZo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ float a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ SmartRefreshLayout d;

    @Override // java.lang.Runnable
    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.d;
        if (smartRefreshLayout.G2 != RefreshState.Refreshing) {
            return;
        }
        ValueAnimator valueAnimator = smartRefreshLayout.P3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d.j = r2.getMeasuredWidth() / 2.0f;
        this.d.y2.LIZJ(RefreshState.PullDownToRefresh);
        SmartRefreshLayout smartRefreshLayout2 = this.d;
        smartRefreshLayout2.P3 = ValueAnimator.ofInt(smartRefreshLayout2.b, (int) (smartRefreshLayout2.v1 * this.a));
        this.d.P3.setDuration(this.b);
        this.d.P3.setInterpolator(new InterpolatorC2287511EYw(0));
        this.d.P3.addUpdateListener(new AUListenerS231S0100000_49(this, 26));
        TimonTransmit.android_animation_Animator_addListener(this.d.P3, new AnimatorListenerAdapter() { // from class: X.1EZu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SmartRefreshLayout smartRefreshLayout3 = this.a.d;
                if (smartRefreshLayout3.P3 != null) {
                    smartRefreshLayout3.P3 = null;
                    RefreshState refreshState = smartRefreshLayout3.C2;
                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                    if (refreshState != refreshState2) {
                        smartRefreshLayout3.y2.LIZJ(refreshState2);
                    }
                    this.a.d.setStateRefreshing(!r0.c);
                }
            }
        });
        this.d.P3.start();
    }

    public RunnableC2287691EZo(SmartRefreshLayout smartRefreshLayout, float f, int i, boolean z) {
        this.d = smartRefreshLayout;
        this.a = f;
        this.b = i;
        this.c = z;
    }
}
