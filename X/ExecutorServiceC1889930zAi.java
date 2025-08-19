package X;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0zAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class ExecutorServiceC1889930zAi extends C1891140zCf implements ExecutorService {
    public ExecutorServiceC1889930zAi(Executor executor) {
        super("SerialExecutor", executor, new LinkedBlockingQueue());
    }

    @Override // X.C1891140zCf, java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        super.execute(runnable);
    }
}
