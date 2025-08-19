package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.CommitOptSceneAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.02gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC694802gh implements Runnable {
    public static final RunnableC694802gh a = new RunnableC694802gh();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        CommitOptSceneAB.LIZJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django >> [ShoppingAnimDelayOptSwitch turnOffRunnable]: ");
        sb.append(CommitOptSceneAB.LIZJ);
        System.out.println((Object) StringBuilderCache.release(sb));
    }
}
