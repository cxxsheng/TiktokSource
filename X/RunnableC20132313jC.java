package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20132313jC implements Runnable {
    public static final RunnableC20132313jC a = new RunnableC20132313jC();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Keva.getRepo("offline_mode").storeStringSet("played_offline_video", OfflineModeFeedInsertManager.LIZLLL());
    }
}
