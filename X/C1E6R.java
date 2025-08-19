package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E6R, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E6R implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseRefreshLayout a;

    public C1E6R(BaseRefreshLayout baseRefreshLayout) {
        this.a = baseRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseRefreshLayout baseRefreshLayout = this.a;
        baseRefreshLayout.n = true;
        int paddingTop = baseRefreshLayout.i + baseRefreshLayout.getPaddingTop();
        C2276631Dx4 c2276631Dx4 = this.a.z;
        baseRefreshLayout.d = paddingTop;
        baseRefreshLayout.x.reset();
        baseRefreshLayout.x.setDuration(baseRefreshLayout.h);
        baseRefreshLayout.x.setAnimationListener(c2276631Dx4);
        baseRefreshLayout.x.setInterpolator(baseRefreshLayout.o);
        View view = baseRefreshLayout.a;
        Intrinsics.checkNotNull(view);
        view.startAnimation(baseRefreshLayout.x);
    }
}
