package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169860gRJ {
    public final Handler LIZ;
    public final C1169870gRK LIZIZ;
    public final C1169890gRM LIZJ;
    public final C1169890gRM LIZLLL;
    public String[] LJ;

    public final boolean LIZ(InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG) {
        String[] strArr = this.LJ;
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (Intrinsics.areEqual(interfaceCallableC1169830gRG.id(), str)) {
                if (str == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public C1169860gRJ(InterfaceC1168880gPj taskScheduler, TransmitHandler operationThread) {
        Intrinsics.checkNotNullParameter(taskScheduler, "taskScheduler");
        Intrinsics.checkNotNullParameter(operationThread, "operationThread");
        this.LIZ = operationThread;
        this.LIZIZ = new C1169870gRK(taskScheduler);
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        this.LIZJ = new C1169890gRM(taskScheduler, serialExecutor);
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        this.LIZLLL = new C1169890gRM(taskScheduler, defaultExecutor);
    }
}
