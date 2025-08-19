package X;

import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1E6Y, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E6Y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseRefreshLayout a;

    public C1E6Y(BaseRefreshLayout baseRefreshLayout) {
        this.a = baseRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseRefreshLayout baseRefreshLayout = this.a;
        baseRefreshLayout.n = true;
        baseRefreshLayout.LIZ(baseRefreshLayout.i + baseRefreshLayout.getPaddingTop(), this.a.y);
    }
}
