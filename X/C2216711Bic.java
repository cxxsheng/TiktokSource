package X;

import android.util.LruCache;
import com.dragon.reader.lib.task.v2.BlockingTaskQueue;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.dragon.reader.lib.util.log.LogHelper;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.ALambdaS572S0200000_47;

/* renamed from: X.1Bic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216711Bic {
    public final C2216751Big LIZ = new LruCache<String, BlockingTaskQueue>() { // from class: X.1Big
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, BlockingTaskQueue blockingTaskQueue, BlockingTaskQueue blockingTaskQueue2) {
            BlockingTaskQueue blockingTaskQueue3 = blockingTaskQueue;
            if (z && blockingTaskQueue3 != null) {
                blockingTaskQueue3.LIZIZ();
            }
        }
    };
    public final LogHelper LIZIZ = new LogHelper("ReaderLog-TaskPipelineV2");

    public final void LIZ(LayoutTaskV2 layoutTaskV2) {
        BlockingTaskQueue blockingTaskQueue = get(layoutTaskV2.LIZIZ);
        if (blockingTaskQueue != null) {
            ReentrantLock reentrantLock = blockingTaskQueue.LIZJ;
            ALambdaS572S0200000_47 aLambdaS572S0200000_47 = new ALambdaS572S0200000_47(blockingTaskQueue, layoutTaskV2, 26);
            reentrantLock.lock();
            try {
                aLambdaS572S0200000_47.invoke();
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
