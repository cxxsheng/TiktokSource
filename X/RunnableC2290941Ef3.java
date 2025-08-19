package X;

import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackPlayManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Ef3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2290941Ef3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchStackPlayManager a;

    public RunnableC2290941Ef3(SearchStackPlayManager searchStackPlayManager) {
        this.a = searchStackPlayManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.a.d;
        if (a0Var != null) {
            a0Var.LJII();
        }
    }
}
