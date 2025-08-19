package X;

import android.util.LruCache;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.cache.EliminateDuplicateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239960iGN implements Runnable {
    public static final RunnableC1239960iGN a = new RunnableC1239960iGN();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Keva.getRepo("EliminateDuplicateHelper").storeStringArray("feedCacheIds", (String[]) ((LruCache) EliminateDuplicateHelper.LIZIZ.getValue()).snapshot().keySet().toArray(new String[0]));
    }
}
