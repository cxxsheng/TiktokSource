package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GE6, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GE6<C> implements C1GE3<C, Unit> {
    public final Executor LIZ;

    public C1GE6(TransmitThreadPoolExecutor scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        this.LIZ = scheduler;
    }

    @Override // X.C1GE3
    public final Unit LIZ(final C1GE2 pipeline, final Object obj) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.LIZ.execute(new Runnable() { // from class: X.1GE5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                pipeline.LIZ(obj);
            }
        });
        return Unit.INSTANCE;
    }
}
