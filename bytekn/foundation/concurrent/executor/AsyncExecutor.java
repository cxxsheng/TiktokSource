package bytekn.foundation.concurrent.executor;

import X.C14QR;
import X.InterfaceC20349314d6;
import X.InterfaceC20349414d7;
import X.InterfaceExecutorC20350214dF;
import bytekn.foundation.concurrent.scheduler.SchedulersKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AsyncExecutor implements InterfaceExecutorC20350214dF {
    public final InterfaceC20349314d6 a;

    public AsyncExecutor() {
        C14QR<Lazy<InterfaceC20349414d7>> c14qr = SchedulersKt.LIZIZ;
        Intrinsics.checkNotNullParameter(c14qr, "<this>");
        this.a = c14qr.LIZ.get().getValue().LIZ();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a.LIZ(0L, new ALambdaS872S0100000_41(runnable, 0));
    }
}
