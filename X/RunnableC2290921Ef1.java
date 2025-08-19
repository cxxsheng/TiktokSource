package X;

import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridPlayManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Ef1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2290921Ef1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommodityGridPlayManager a;

    public RunnableC2290921Ef1(CommodityGridPlayManager commodityGridPlayManager) {
        this.a = commodityGridPlayManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.a.d;
        if (a0Var != null) {
            a0Var.LJII();
        }
    }
}
