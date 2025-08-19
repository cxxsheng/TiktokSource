package X;

import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.monitor.ECHybridLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC586310MsM implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) null);
        sb.append("");
        String message = StringBuilderCache.release(sb);
        ECHybridLogUtil.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        IHybridHostALogService iHybridHostALogService = (IHybridHostALogService) ECHybridLogUtil.LIZ.getValue();
        if (iHybridHostALogService != null) {
            iHybridHostALogService.log(4, "ec_hybrid", message);
        }
    }
}
