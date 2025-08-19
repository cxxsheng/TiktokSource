package X;

import Y.ARunnableS174S0200000_43;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HC implements Runnable {
    public CallbackRunnable _d_p;
    public final C17HF<?, ?> a;
    public final Runnable b;
    public Future<?> c;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }

    public C17HC(C17HF task, ARunnableS174S0200000_43 taskExecute) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskExecute, "taskExecute");
        this.a = task;
        this.b = taskExecute;
    }
}
