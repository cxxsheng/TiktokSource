package X;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169890gRM extends AbstractC1169880gRL {
    public final InterfaceC1168880gPj LIZIZ;
    public final ExecutorService LIZJ;

    @Override // X.InterfaceC1168960gPr
    public final void submit(Callable<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Future<?> futureSubmit = this.LIZJ.submit(task);
        if (task instanceof InterfaceC1169970gRU) {
            Intrinsics.checkNotNull(futureSubmit);
            ((InterfaceC1169970gRU) task).LIZJ(futureSubmit);
        }
        if (task instanceof InterfaceC1169750gR8) {
            ((InterfaceC1169750gR8) task).LIZ(new C1168910gPm(this.LIZIZ, this));
        }
        this.LIZ.put(task, futureSubmit);
    }

    public C1169890gRM(InterfaceC1168880gPj taskScheduler, ExecutorService executor) {
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZIZ = taskScheduler;
        this.LIZJ = executor;
    }
}
