package X;

import android.view.animation.Animation;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.MaterialProgressDrawable;

/* renamed from: X.1EUS, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EUS implements Animation.AnimationListener {
    public final /* synthetic */ DoubleBallSwipeRefreshLayout a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public C1EUS(DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout) {
        this.a = doubleBallSwipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        C1EUQ c1euq;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
        if (doubleBallSwipeRefreshLayout.c) {
            doubleBallSwipeRefreshLayout.H.LIZIZ(false);
            MaterialProgressDrawable materialProgressDrawable = this.a.w;
            materialProgressDrawable.b.LJIJJ = 255;
            materialProgressDrawable.start();
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.a;
            if (doubleBallSwipeRefreshLayout2.A && (c1euq = doubleBallSwipeRefreshLayout2.b) != null) {
                c1euq.onRefresh();
                return;
            }
            return;
        }
        doubleBallSwipeRefreshLayout.LIZLLL();
    }
}
