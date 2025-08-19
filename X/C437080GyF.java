package X;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.0GyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437080GyF {
    public static final RejectedExecutionHandlerC437090GyG LIZ;
    public static final C437070GyE LIZIZ;
    public static volatile C436700Gxd LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0GyG] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GyE] */
    static {
        Runtime.getRuntime().availableProcessors();
        LIZ = new RejectedExecutionHandler() { // from class: X.0GyG
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                throw null;
            }
        };
        LIZIZ = new InterfaceC437060GyD() { // from class: X.0GyE
        };
    }
}
