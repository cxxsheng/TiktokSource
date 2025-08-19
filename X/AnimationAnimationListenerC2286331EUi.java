package X;

import android.view.animation.Animation;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.experiment.RefreshOpt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;

/* renamed from: X.1EUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class AnimationAnimationListenerC2286331EUi implements Animation.AnimationListener {
    public final /* synthetic */ DoubleBallSwipeRefreshLayout a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public AnimationAnimationListenerC2286331EUi(DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout) {
        this.a = doubleBallSwipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SwipeRefreshLayout.OnRefreshListener onRefreshListener;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
        if (doubleBallSwipeRefreshLayout.c) {
            doubleBallSwipeRefreshLayout.S.LIZIZ(false);
            this.a.B.b.LJIJJ = 255;
            if (!RefreshOpt.LIZ()) {
                this.a.B.start();
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.a;
            if (doubleBallSwipeRefreshLayout2.G && (onRefreshListener = doubleBallSwipeRefreshLayout2.b) != null) {
                onRefreshListener.onRefresh();
                return;
            }
            return;
        }
        doubleBallSwipeRefreshLayout.LJFF();
    }
}
