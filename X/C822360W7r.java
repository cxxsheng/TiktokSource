package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822360W7r {
    public static final ScheduledExecutorService LIZ;

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
        builderNewBuilder.LIZIZ = "client-ai";
        builderNewBuilder.nThread(1);
        builderNewBuilder.LJFF = 600L;
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
        LIZ = (ScheduledExecutorService) executorServiceCreateExecutor;
    }
}
