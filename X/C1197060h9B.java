package X;

import Y.AContinuationS310S0200000_26;
import bolts.Task;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* renamed from: X.0h9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197060h9B implements InterfaceC1197150h9K {
    public final Task<?> LIZ;
    public final AbstractC1197040h99<?> LIZIZ;
    public final C1894860zIf LIZJ;

    @Override // X.InterfaceC1197150h9K
    public final void LIZ(Function1<? super BufferedSource, Unit> onStreamOpen) {
        Executor executor;
        Intrinsics.checkNotNullParameter(onStreamOpen, "onStreamOpen");
        Task<?> task = this.LIZ;
        Intrinsics.checkNotNull(task, "null cannot be cast to non-null type bolts.Task<com.bytedance.retrofit2.mime.TypedInput?>");
        AContinuationS310S0200000_26 aContinuationS310S0200000_26 = new AContinuationS310S0200000_26(this, onStreamOpen, 3);
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = C435930GwO.LIZIZ;
        if (C229300no.LIZ) {
            executor = C435930GwO.LIZIZ;
        } else {
            executor = Task.BACKGROUND_EXECUTOR;
        }
        task.continueWith(aContinuationS310S0200000_26, executor, this.LIZJ);
    }

    public C1197060h9B(Task<?> task, AbstractC1197040h99<?> dataRepo, C1894860zIf c1894860zIf) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        this.LIZ = task;
        this.LIZIZ = dataRepo;
        this.LIZJ = c1894860zIf;
    }
}
