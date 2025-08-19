package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16LV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16LV {
    public volatile boolean LIZ;
    public final BlockingQueue<InterfaceC1489310okY> LIZIZ = new LinkedBlockingDeque();
    public final ExecutorService LIZJ;

    public C16LV() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        this.LIZJ = executorServiceCreateExecutor;
    }
}
