package X;

import bolts.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C482901nc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Callable callable = new Callable() { // from class: X.01cp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                task.run();
                return Unit.INSTANCE;
            }
        };
        ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
        Task.call(callable, BACKGROUND_EXECUTOR);
    }

    @JvmStatic
    public static final void LIZIZ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Callable callable = new Callable() { // from class: X.01nb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                task.invoke();
                return Unit.INSTANCE;
            }
        };
        ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
        Task.call(callable, BACKGROUND_EXECUTOR);
    }
}
