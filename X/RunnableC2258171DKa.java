package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2258171DKa implements Runnable {
    public CallbackRunnable _d_p;
    public Future<?> a;
    public final C1DKR<?, ?> b;
    public final Runnable c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    public RunnableC2258171DKa(C1DKR task, C1DKV taskExecute) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskExecute, "taskExecute");
        this.b = task;
        this.c = taskExecute;
    }
}
