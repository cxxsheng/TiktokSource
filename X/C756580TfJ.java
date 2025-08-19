package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0TfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756580TfJ {
    public static final ExecutorService LIZ;
    public static final ExecutorCoroutineDispatcher LIZIZ;

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "draft-executor";
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        LIZ = executorServiceCreateExecutor;
        LIZIZ = ExecutorsKt.from(executorServiceCreateExecutor);
    }
}
