package X;

import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListPlayManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Ef2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2290931Ef2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchListPlayManager a;

    public RunnableC2290931Ef2(SearchListPlayManager searchListPlayManager) {
        this.a = searchListPlayManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.a.d;
        if (a0Var != null) {
            a0Var.LJII();
        }
    }
}
