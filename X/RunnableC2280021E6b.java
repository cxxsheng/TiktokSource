package X;

import android.view.View;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1E6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2280021E6b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PkInviteUserListRefreshLayout a;

    @Override // java.lang.Runnable
    public final void run() {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
        pkInviteUserListRefreshLayout.f6205m = true;
        int paddingTop = pkInviteUserListRefreshLayout.mCurrentTargetOffsetTop + pkInviteUserListRefreshLayout.getPaddingTop();
        C2280081E6h c2280081E6h = this.a.z;
        pkInviteUserListRefreshLayout.d = paddingTop;
        pkInviteUserListRefreshLayout.x.reset();
        pkInviteUserListRefreshLayout.x.setDuration(pkInviteUserListRefreshLayout.h);
        pkInviteUserListRefreshLayout.x.setAnimationListener(c2280081E6h);
        pkInviteUserListRefreshLayout.x.setInterpolator(pkInviteUserListRefreshLayout.n);
        View view = pkInviteUserListRefreshLayout.a;
        if (view != null) {
            view.startAnimation(pkInviteUserListRefreshLayout.x);
        }
    }

    public RunnableC2280021E6b(PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout) {
        this.a = pkInviteUserListRefreshLayout;
    }
}
