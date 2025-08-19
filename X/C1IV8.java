package X;

import Y.AComparatorS88S0000000_37;
import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1IV8, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IV8 implements ExecutorSupplier {
    public final Executor LIZ;
    public final Executor LIZIZ;
    public final Executor LIZJ;
    public final Executor LIZLLL;

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public final Executor forBackgroundTasks() {
        return this.LIZJ;
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public final Executor forDecode() {
        return this.LIZIZ;
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public final Executor forLightweightBackgroundTasks() {
        return this.LIZLLL;
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public final Executor forLocalStorageRead() {
        return this.LIZ;
    }

    @Override // com.facebook.imagepipeline.core.ExecutorSupplier
    public final Executor forLocalStorageWrite() {
        return this.LIZ;
    }

    public C1IV8(ExecutorSupplierConfig executorSupplierConfig) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        AComparatorS88S0000000_37 aComparatorS88S0000000_37 = new AComparatorS88S0000000_37(0);
        int i10 = executorSupplierConfig.LJIIIIZZ;
        if (i10 < 0) {
            i10 = 2;
            i = 2;
        } else {
            i = i10;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (executorSupplierConfig.LJIIJJI) {
            i2 = 10;
        } else {
            i2 = executorSupplierConfig.LIZLLL;
        }
        Executor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i10, i, 0L, timeUnit, linkedBlockingQueue, new PriorityThreadFactory(i2, "FrescoIoBoundExecutor", true));
        ExecutorSupplierConfig.ExecutorTransformer executorTransformer = executorSupplierConfig.LJII;
        ExecutorSupplierConfig.ExecutorTransformer.ExecutorType executorType = ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.IO;
        if (executorTransformer != null) {
            executorTransformer.LIZ(transmitThreadPoolExecutor, executorType);
        }
        if (executorSupplierConfig.LJIIJJI && (i9 = executorSupplierConfig.LIZLLL) != 10) {
            transmitThreadPoolExecutor = new ExecutorC1239750iG2(i9, transmitThreadPoolExecutor);
        }
        this.LIZ = transmitThreadPoolExecutor;
        int i11 = executorSupplierConfig.LJIIIZ;
        if (i11 < 0) {
            i3 = executorSupplierConfig.LIZJ;
            i11 = executorSupplierConfig.LIZJ;
        } else {
            i3 = i11;
        }
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(50, aComparatorS88S0000000_37);
        if (executorSupplierConfig.LJIIJJI) {
            i4 = 10;
        } else {
            i4 = executorSupplierConfig.LJ;
        }
        Executor transmitThreadPoolExecutor2 = new TransmitThreadPoolExecutor(i3, i11, 0L, timeUnit, priorityBlockingQueue, new PriorityThreadFactory(i4, "FrescoDecodeExecutor", true));
        ExecutorSupplierConfig.ExecutorTransformer executorTransformer2 = executorSupplierConfig.LJII;
        ExecutorSupplierConfig.ExecutorTransformer.ExecutorType executorType2 = ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.DECODE;
        if (executorTransformer2 != null) {
            executorTransformer2.LIZ(transmitThreadPoolExecutor2, executorType2);
        }
        if (executorSupplierConfig.LJIIJJI && (i8 = executorSupplierConfig.LJ) != 10) {
            transmitThreadPoolExecutor2 = new ExecutorC1239750iG2(i8, transmitThreadPoolExecutor2);
        }
        this.LIZIZ = transmitThreadPoolExecutor2;
        int i12 = executorSupplierConfig.LIZJ;
        PriorityBlockingQueue priorityBlockingQueue2 = new PriorityBlockingQueue(50, aComparatorS88S0000000_37);
        if (executorSupplierConfig.LJIIJJI) {
            i5 = 10;
        } else {
            i5 = executorSupplierConfig.LJFF;
        }
        Executor transmitThreadPoolExecutor3 = new TransmitThreadPoolExecutor(i12, i12, 0L, timeUnit, priorityBlockingQueue2, new PriorityThreadFactory(i5, "FrescoBackgroundExecutor", true));
        ExecutorSupplierConfig.ExecutorTransformer executorTransformer3 = executorSupplierConfig.LJII;
        ExecutorSupplierConfig.ExecutorTransformer.ExecutorType executorType3 = ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.BACKGROUND;
        if (executorTransformer3 != null) {
            executorTransformer3.LIZ(transmitThreadPoolExecutor3, executorType3);
        }
        if (executorSupplierConfig.LJIIJJI && (i7 = executorSupplierConfig.LJFF) != 10) {
            transmitThreadPoolExecutor3 = new ExecutorC1239750iG2(i7, transmitThreadPoolExecutor3);
        }
        this.LIZJ = transmitThreadPoolExecutor3;
        int i13 = executorSupplierConfig.LJIIJ;
        if (i13 < 0) {
            i13 = 1;
            i6 = 1;
        } else {
            i6 = i13;
        }
        TransmitThreadPoolExecutor transmitThreadPoolExecutor4 = new TransmitThreadPoolExecutor(i13, i6, 0L, timeUnit, new LinkedBlockingQueue(), new PriorityThreadFactory(executorSupplierConfig.LJI, "FrescoLightWeightBackgroundExecutor", true));
        ExecutorSupplierConfig.ExecutorTransformer executorTransformer4 = executorSupplierConfig.LJII;
        ExecutorSupplierConfig.ExecutorTransformer.ExecutorType executorType4 = ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.LIGHT_WEIGHT_BACKGROUND;
        if (executorTransformer4 != null) {
            executorTransformer4.LIZ(transmitThreadPoolExecutor4, executorType4);
        }
        this.LIZLLL = transmitThreadPoolExecutor4;
    }
}
