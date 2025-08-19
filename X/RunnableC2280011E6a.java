package X;

import com.bytedance.android.live.livepkaudience.view.BaseRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1E6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2280011E6a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseRefreshLayout a;

    public RunnableC2280011E6a(BaseRefreshLayout baseRefreshLayout) {
        this.a = baseRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseRefreshLayout baseRefreshLayout = this.a;
        baseRefreshLayout.n = true;
        baseRefreshLayout.LIZ(baseRefreshLayout.i + baseRefreshLayout.getPaddingTop(), this.a.y);
    }
}
