package X;

import com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;

/* renamed from: X.0XoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC864140XoP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C864120XoN a;

    public RunnableC864140XoP(C864120XoN c864120XoN) {
        this.a = c864120XoN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C864120XoN c864120XoN = this.a;
        Pair pairE0 = InteractionBasePresenter.e0(c864120XoN, c864120XoN.k, Integer.valueOf((int) C938603ev.LIZ(48)));
        C864120XoN c864120XoN2 = this.a;
        SearchTouchDelegate searchTouchDelegateI0 = c864120XoN2.i0(c864120XoN2.k);
        if (searchTouchDelegateI0 != null) {
            SearchTouchDelegate.LIZJ(searchTouchDelegateI0, this.a.k, ((Number) pairE0.getFirst()).intValue(), ((Number) pairE0.getSecond()).intValue(), null, "digg", 8);
        }
    }
}
