package X;

import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.network.observer.NetworkState;

/* renamed from: X.0i6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1234070i6s implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NetworkState a;

    public RunnableC1234070i6s(NetworkState networkState) {
        this.a = networkState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FeedNetworkStateManager feedNetworkStateManager = FeedNetworkStateManager.LIZ;
        FeedNetworkStateManager.LIZIZ = this.a;
    }
}
