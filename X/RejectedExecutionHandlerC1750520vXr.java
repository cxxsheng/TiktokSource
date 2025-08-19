package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Arrays;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RejectedExecutionHandlerC1750520vXr implements RejectedExecutionHandler {
    public static final RejectedExecutionHandlerC1750520vXr LIZ = new RejectedExecutionHandlerC1750520vXr();

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        String str = String.format("sIORejectHandler: runnable=%s, executor=%s", Arrays.copyOf(new Object[]{runnable, threadPoolExecutor}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        IMLog.i("ImLog", str);
    }
}
