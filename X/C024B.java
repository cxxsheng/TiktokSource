package X;

import bolts.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.024B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C024B implements Executor {
    public static Executor b;
    public static final C024B a = new C024B();
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AtomicBoolean atomicBoolean = c;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    b = new ExecutorC420101dU();
                }
            }
        }
        Executor executor = b;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            Task.call(new Callable() { // from class: X.01ch
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    runnable.run();
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }
}
