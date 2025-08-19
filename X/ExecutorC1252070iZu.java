package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ExecutorC1252070iZu implements Executor, InstrumentationProvider, PrestartableExecutor, IAdaptiveController {
    public final String a;
    public final C1252060iZt[] b;
    public final AtomicInteger c;
    public final CopyOnWriteArrayList<RejectedExecutionHandlerC1252080iZv> d;
    public final ThreadFactoryC1252120iZz e;
    public final BlockingQueueC1276250jCu<Runnable> f;
    public final ThreadPoolExecutor g;

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider
    public final Instrumentation getInstrumentation() {
        return new Instrumentation() { // from class: X.0iZw
            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final int getMaxThreadSize() {
                return UserPublishActiveness.INVALID_VALUE;
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final String getName() {
                return this.a.a;
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final int getWaiterSize() {
                return this.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final int getPendingSize() {
                return this.a.f.size();
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final int getReleaseSize() {
                return this.a.c.get() - getThreadSize();
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final int getThreadSize() {
                int poolSize = this.a.g.getPoolSize();
                Iterator<RejectedExecutionHandlerC1252080iZv> it = this.a.d.iterator();
                int poolSize2 = 0;
                while (it.hasNext()) {
                    poolSize2 += it.next().LIZJ.getPoolSize();
                }
                return poolSize + poolSize2;
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
            public final Map<String, String> extra() {
                int i = 0;
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("execute-0", String.valueOf(this.a.g.getPoolSize())));
                Iterator<RejectedExecutionHandlerC1252080iZv> it = this.a.d.iterator();
                while (it.hasNext()) {
                    RejectedExecutionHandlerC1252080iZv next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executor-");
                    sb.append(i2);
                    mapMutableMapOf.put(StringBuilderCache.release(sb), String.valueOf(next.LIZJ.getPoolSize()));
                    i = i2;
                }
                return mapMutableMapOf;
            }
        };
    }

    public final int LIZIZ() {
        int poolSize = this.g.getPoolSize() - this.g.getActiveCount();
        Iterator<RejectedExecutionHandlerC1252080iZv> it = this.d.iterator();
        int poolSize2 = 0;
        while (it.hasNext()) {
            RejectedExecutionHandlerC1252080iZv next = it.next();
            poolSize2 += next.LIZJ.getPoolSize() - next.LIZJ.getActiveCount();
        }
        return poolSize + poolSize2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.g.execute(runnable);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public final void prestart(int i) {
        for (int i2 = 0; i2 < i && this.g.prestartCoreThread(); i2++) {
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void updateAdaptiveInterval(long j) {
        C1252060iZt c1252060iZt;
        RejectedExecutionHandlerC1252080iZv rejectedExecutionHandlerC1252080iZv = (RejectedExecutionHandlerC1252080iZv) CollectionsKt___CollectionsKt.firstOrNull((List) this.d);
        if (rejectedExecutionHandlerC1252080iZv != null && (c1252060iZt = rejectedExecutionHandlerC1252080iZv.LIZ) != null) {
            c1252060iZt.LIZIZ = j;
        }
    }

    public final RejectedExecutionHandler LIZ(int i) {
        C1252060iZt c1252060iZt = (C1252060iZt) ArraysKt___ArraysKt.getOrNull(this.b, i);
        if (c1252060iZt == null) {
            return new RejectedExecutionHandler() { // from class: X.0ia1
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                }
            };
        }
        RejectedExecutionHandlerC1252080iZv rejectedExecutionHandlerC1252080iZv = new RejectedExecutionHandlerC1252080iZv(c1252060iZt, this.e, LIZ(i + 1), this.f);
        this.d.add(0, rejectedExecutionHandlerC1252080iZv);
        return rejectedExecutionHandlerC1252080iZv;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void prepareBuffer(int i) {
        int iLIZIZ = i - LIZIZ();
        ThreadPoolExecutor threadPoolExecutor = this.g;
        while (iLIZIZ > 0 && threadPoolExecutor.prestartCoreThread()) {
            iLIZIZ--;
        }
        Iterator<RejectedExecutionHandlerC1252080iZv> it = this.d.iterator();
        while (it.hasNext()) {
            ThreadPoolExecutor threadPoolExecutor2 = it.next().LIZJ;
            while (iLIZIZ > 0 && threadPoolExecutor2.prestartCoreThread()) {
                iLIZIZ--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0iZz, java.util.concurrent.ThreadFactory] */
    public ExecutorC1252070iZu(C1252060iZt[] configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.a = "multistage";
        this.b = configs;
        this.c = new AtomicInteger();
        this.d = new CopyOnWriteArrayList<>();
        ?? r9 = new ThreadFactory() { // from class: X.0iZz
            public final ExemptThreadFactory a;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                this.b.c.incrementAndGet();
                return this.a.newThread(runnable);
            }

            {
                this.a = new ExemptThreadFactory(this.b.a, false, true);
            }
        };
        this.e = r9;
        BlockingQueue blockingQueueLIZ = C1252130ia0.LIZ();
        Intrinsics.checkNotNull(blockingQueueLIZ, "null cannot be cast to non-null type java.util.concurrent.BlockingQueue<java.lang.Runnable?>");
        final BlockingQueueC1276250jCu<Runnable> blockingQueueC1276250jCu = new BlockingQueueC1276250jCu<>(blockingQueueLIZ);
        this.f = blockingQueueC1276250jCu;
        NewThreadPoolHelper newThreadPoolHelper = NewThreadPoolHelper.INSTANCE;
        int i = ((C1252060iZt) ArraysKt___ArraysKt.first(configs)).LIZ;
        int i2 = ((C1252060iZt) ArraysKt___ArraysKt.first(configs)).LIZ;
        long j = ((C1252060iZt) ArraysKt___ArraysKt.first(configs)).LIZJ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        final SynchronousQueue synchronousQueue = new SynchronousQueue();
        this.g = newThreadPoolHelper.newThreadPool(i, i2, j, timeUnit, new BlockingQueue<T>(blockingQueueC1276250jCu, synchronousQueue) { // from class: X.0jCv
            public final BlockingQueue<T> a;
            public final BlockingQueue<T> b;

            @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
            public final boolean add(T t2) {
                return this.b.add(t2);
            }

            @Override // java.util.Collection
            public final boolean addAll(Collection<? extends T> elements) {
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.b.addAll(elements);
            }

            @Override // java.util.Collection
            public final void clear() {
                this.b.clear();
            }

            @Override // java.util.concurrent.BlockingQueue, java.util.Collection
            public final boolean contains(Object obj) {
                return this.b.contains(obj);
            }

            @Override // java.util.Collection
            public final boolean containsAll(Collection<? extends Object> elements) {
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.b.containsAll(elements);
            }

            @Override // java.util.concurrent.BlockingQueue
            public final int drainTo(Collection<? super T> collection) {
                return this.b.drainTo(collection);
            }

            @Override // java.util.concurrent.BlockingQueue
            public final int drainTo(Collection<? super T> collection, int i3) {
                return this.b.drainTo(collection, i3);
            }

            @Override // java.util.Queue
            public final T element() {
                return this.b.element();
            }

            @Override // java.util.Collection
            public final boolean isEmpty() {
                return this.b.isEmpty();
            }

            @Override // java.util.Collection, java.lang.Iterable
            public final Iterator<T> iterator() {
                return this.b.iterator();
            }

            @Override // java.util.concurrent.BlockingQueue, java.util.Queue
            public final boolean offer(T t2) {
                return this.b.offer(t2);
            }

            @Override // java.util.concurrent.BlockingQueue
            public final boolean offer(T t2, long j2, TimeUnit timeUnit2) {
                return this.b.offer(t2, j2, timeUnit2);
            }

            @Override // java.util.Queue
            public final T peek() {
                return this.b.peek();
            }

            @Override // java.util.Queue
            public final T poll() {
                return this.b.poll();
            }

            @Override // java.util.concurrent.BlockingQueue
            public final void put(T t2) throws InterruptedException {
                this.b.put(t2);
            }

            @Override // java.util.concurrent.BlockingQueue
            public final int remainingCapacity() {
                return this.b.remainingCapacity();
            }

            @Override // java.util.Queue
            public final T remove() {
                return this.b.remove();
            }

            @Override // java.util.concurrent.BlockingQueue, java.util.Collection
            public final boolean remove(Object obj) {
                return this.b.remove(obj);
            }

            @Override // java.util.Collection
            public final boolean removeAll(Collection<? extends Object> elements) {
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.b.removeAll(elements);
            }

            @Override // java.util.Collection
            public final boolean retainAll(Collection<? extends Object> elements) {
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.b.retainAll(elements);
            }

            @Override // java.util.Collection
            public final Object[] toArray() {
                return CollectionToArray.toArray(this);
            }

            @Override // java.util.Collection
            public final <T> T[] toArray(T[] array) {
                Intrinsics.checkNotNullParameter(array, "array");
                return (T[]) CollectionToArray.toArray(this, array);
            }

            @Override // java.util.Collection
            public final int size() {
                return this.b.size();
            }

            @Override // java.util.concurrent.BlockingQueue
            public final T take() {
                T tPoll = this.a.poll();
                if (tPoll == null) {
                    return this.b.take();
                }
                return tPoll;
            }

            @Override // java.util.concurrent.BlockingQueue
            public final T poll(long j2, TimeUnit timeUnit2) {
                T tPoll = this.a.poll();
                if (tPoll == null) {
                    return this.b.poll(j2, timeUnit2);
                }
                return tPoll;
            }

            {
                Intrinsics.checkNotNullParameter(blockingQueueC1276250jCu, "successor");
                Intrinsics.checkNotNullParameter(synchronousQueue, "blockingQueue");
                this.a = blockingQueueC1276250jCu;
                this.b = synchronousQueue;
            }
        }, r9, LIZ(1));
    }

    public static void LIZJ(ThreadPoolExecutor threadPoolExecutor, int i) {
        try {
            threadPoolExecutor.setMaximumPoolSize(i);
            threadPoolExecutor.setCorePoolSize(i);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.thr2.mul74", "upoosi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public final void updateAdaptiveRange(int i, int i2) {
        ThreadPoolExecutor threadPoolExecutor;
        LIZJ(this.g, i);
        RejectedExecutionHandlerC1252080iZv rejectedExecutionHandlerC1252080iZv = (RejectedExecutionHandlerC1252080iZv) CollectionsKt___CollectionsKt.firstOrNull((List) this.d);
        if (rejectedExecutionHandlerC1252080iZv != null && (threadPoolExecutor = rejectedExecutionHandlerC1252080iZv.LIZJ) != null) {
            LIZJ(threadPoolExecutor, i2 - i);
        }
    }
}
