package X;

import com.ss.android.ugc.aweme.experiment.FeedCacheEliminateDuplicateAB;
import com.ss.android.ugc.aweme.feed.cache.EliminateDuplicateHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239970iGO implements Runnable {
    public CallbackRunnable _d_p;
    public final AtomicBoolean a = new AtomicBoolean();

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC1239970iGO runnableC1239970iGO = EliminateDuplicateHelper.LIZ;
        if (((Number) FeedCacheEliminateDuplicateAB.LIZ.getValue()).intValue() > 0) {
            ThreadPoolHelper.getIOExecutor().execute(RunnableC1239960iGN.a);
        }
        this.a.set(false);
    }
}
