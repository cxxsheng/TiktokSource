package X;

import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC994540bsX implements Runnable {
    public static final RunnableC994540bsX a = new RunnableC994540bsX();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
        if (((Boolean) NearbyFeedPreloadManager.c.getValue()).booleanValue()) {
            if (NearbyFeedPreloadManager.u && NearbyFeedPreloadManager.LIZ(null)) {
                nearbyFeedPreloadManager.LJI(0);
                return;
            }
            return;
        }
        if (!NearbyFeedPreloadManager.LIZ(null)) {
            return;
        }
        nearbyFeedPreloadManager.LJI(0);
    }
}
