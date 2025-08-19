package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531930Kmq {
    public static final ExecutorService LIZ;

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "infini-editor-destroy-executor";
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        LIZ = executorServiceCreateExecutor;
    }
}
