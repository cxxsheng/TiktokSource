package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886140z4b {
    public final ExecutorService LIZ;
    public final BlockingQueue<Runnable> LIZIZ;

    public C1886140z4b() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        this.LIZIZ = linkedBlockingQueue;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "TileMapThreadPool";
        builderNewBuilder.LIZLLL = linkedBlockingQueue;
        builderNewBuilder.nThread(4);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        this.LIZ = executorServiceCreateExecutor;
    }
}
