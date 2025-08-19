package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RejectedExecutionHandlerC462370Hxw implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(executor, "executor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django: AsyncTaskManager: rejected: ");
        sb.append(r);
        System.out.println((Object) StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskExecutor$MainThreadRejectedHandler_rejectedExecution");
        transmitHandler.post(r);
    }
}
