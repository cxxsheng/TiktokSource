package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169870gRK extends AbstractC1169880gRL {
    public final InterfaceC1168880gPj LIZIZ;
    public final TransmitHandler LIZJ;

    public C1169870gRK(InterfaceC1168880gPj taskScheduler) {
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        this.LIZIZ = taskScheduler;
        this.LIZJ = C1169910gRO.LIZ;
    }

    @Override // X.InterfaceC1168960gPr
    public final void submit(Callable<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        FutureC395450FVs futureC395450FVs = new FutureC395450FVs(this.LIZJ, task);
        if (task instanceof InterfaceC1169970gRU) {
            ((InterfaceC1169970gRU) task).LIZJ(futureC395450FVs);
        }
        if (task instanceof InterfaceC1169750gR8) {
            ((InterfaceC1169750gR8) task).LIZ(new C1168910gPm(this.LIZIZ, this));
        }
        this.LIZJ.post(futureC395450FVs);
        this.LIZ.put(task, futureC395450FVs);
    }
}
