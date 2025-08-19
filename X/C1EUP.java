package X;

import android.view.animation.Animation;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.LiveMessageRefreshLayout;

/* renamed from: X.1EUP, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EUP implements Animation.AnimationListener {
    public final /* synthetic */ LiveMessageRefreshLayout a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public C1EUP(LiveMessageRefreshLayout liveMessageRefreshLayout) {
        this.a = liveMessageRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        C1EUQ c1euq;
        LiveMessageRefreshLayout liveMessageRefreshLayout = this.a;
        if (liveMessageRefreshLayout.d) {
            if (liveMessageRefreshLayout.s && (c1euq = liveMessageRefreshLayout.b) != null) {
                c1euq.onRefresh();
                return;
            }
            return;
        }
        liveMessageRefreshLayout.getClass();
    }
}
