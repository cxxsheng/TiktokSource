package X;

import com.ss.android.ugc.aweme.legoImp.task.FrescoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239210iFA implements Runnable {
    public static final RunnableC1239210iFA a = new RunnableC1239210iFA();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (!FrescoTask.a) {
            synchronized (FrescoTask.class) {
                if (!FrescoTask.a) {
                    FrescoTask.LIZJ();
                    FrescoTask.a = true;
                }
            }
        }
    }
}
