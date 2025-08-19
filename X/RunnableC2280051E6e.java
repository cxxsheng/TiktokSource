package X;

import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1E6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2280051E6e implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PkInviteUserListRefreshLayout a;

    @Override // java.lang.Runnable
    public final void run() {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = this.a;
        pkInviteUserListRefreshLayout.f6205m = true;
        pkInviteUserListRefreshLayout.LIZ(pkInviteUserListRefreshLayout.mCurrentTargetOffsetTop + pkInviteUserListRefreshLayout.getPaddingTop(), this.a.y);
    }

    public RunnableC2280051E6e(PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout) {
        this.a = pkInviteUserListRefreshLayout;
    }
}
