package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.DefaultThreadPool;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728490uyK implements InterfaceC1728480uyJ {
    public static InterfaceC1728480uyJ LIZIZ;
    public static ExecutorService LIZJ;
    public static final /* synthetic */ C1728490uyK LIZLLL = new C1728490uyK();

    @Override // X.InterfaceC1728480uyJ
    public final ExecutorService LIZ() {
        ExecutorService executorServiceLIZ;
        if (LIZJ == null) {
            InterfaceC1728480uyJ interfaceC1728480uyJ = LIZIZ;
            if (interfaceC1728480uyJ == null || (executorServiceLIZ = interfaceC1728480uyJ.LIZ()) == null) {
                int i = DefaultThreadPool.LIZ;
                executorServiceLIZ = (ExecutorService) DefaultThreadPool.LIZIZ.getValue();
            }
            LIZJ = executorServiceLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsThreadPools getExecutorService ");
        sb.append(LIZJ);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        ExecutorService executorService = LIZJ;
        Intrinsics.checkNotNull(executorService);
        return executorService;
    }
}
