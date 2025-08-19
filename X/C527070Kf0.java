package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0Kf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527070Kf0 {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.MainScope();
    public static final CoroutineScope LIZJ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
    public static final CoroutineScope LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(ExecutorsKt.from((ExecutorService) new AbstractExecutorService() { // from class: X.0M4r
        public final Object a = new Object();
        public int b;
        public boolean c;

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            boolean z;
            synchronized (this.a) {
                z = this.c;
            }
            return z;
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            shutdown();
            return new ArrayList();
        }

        public final void LIZ() {
            synchronized (this.a) {
                int i = this.b - 1;
                this.b = i;
                if (i == 0) {
                    this.a.notifyAll();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x000d  */
        @Override // java.util.concurrent.ExecutorService
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isTerminated() {
            /*
                r2 = this;
                java.lang.Object r1 = r2.a
                monitor-enter(r1)
                boolean r0 = r2.c     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto Ld
                int r0 = r2.b     // Catch: java.lang.Throwable -> L10
                if (r0 != 0) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                monitor-exit(r1)
                return r0
            L10:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C566780M4r.isTerminated():boolean");
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            synchronized (this.a) {
                this.c = true;
                if (this.b == 0) {
                    this.a.notifyAll();
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            synchronized (this.a) {
                if (this.c) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Executor already shutdown, running tasks ");
                    sb.append(this.b);
                    C2333271GEw.LIZIZ(StringBuilderCache.release(sb));
                } else {
                    this.b++;
                }
            }
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    LIZ();
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            Intrinsics.checkNotNull(timeUnit);
            long nanos = timeUnit.toNanos(j);
            synchronized (this.a) {
                while (true) {
                    if (!this.c || this.b != 0) {
                        if (nanos <= 0) {
                            return false;
                        }
                        long jNanoTime = System.nanoTime();
                        TimeUnit.NANOSECONDS.timedWait(this.a, nanos);
                        nanos -= System.nanoTime() - jNanoTime;
                    } else {
                        return true;
                    }
                }
            }
        }
    })));
    public static final ExecutorCoroutineDispatcher LJ = ExecutorsKt.from((ExecutorService) new AbstractExecutorService() { // from class: X.0M4r
        public final Object a = new Object();
        public int b;
        public boolean c;

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            boolean z;
            synchronized (this.a) {
                z = this.c;
            }
            return z;
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            shutdown();
            return new ArrayList();
        }

        public final void LIZ() {
            synchronized (this.a) {
                int i = this.b - 1;
                this.b = i;
                if (i == 0) {
                    this.a.notifyAll();
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            /*
                this = this;
                java.lang.Object r1 = r2.a
                monitor-enter(r1)
                boolean r0 = r2.c     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto Ld
                int r0 = r2.b     // Catch: java.lang.Throwable -> L10
                if (r0 != 0) goto Ld
                r0 = 1
                goto Le
            Ld:
                r0 = 0
            Le:
                monitor-exit(r1)
                return r0
            L10:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C566780M4r.isTerminated():boolean");
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            synchronized (this.a) {
                this.c = true;
                if (this.b == 0) {
                    this.a.notifyAll();
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            synchronized (this.a) {
                if (this.c) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Executor already shutdown, running tasks ");
                    sb.append(this.b);
                    C2333271GEw.LIZIZ(StringBuilderCache.release(sb));
                } else {
                    this.b++;
                }
            }
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    LIZ();
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) {
            Intrinsics.checkNotNull(timeUnit);
            long nanos = timeUnit.toNanos(j);
            synchronized (this.a) {
                while (true) {
                    if (!this.c || this.b != 0) {
                        if (nanos <= 0) {
                            return false;
                        }
                        long jNanoTime = System.nanoTime();
                        TimeUnit.NANOSECONDS.timedWait(this.a, nanos);
                        nanos -= System.nanoTime() - jNanoTime;
                    } else {
                        return true;
                    }
                }
            }
        }
    });

    public static CoroutineScope LIZ(CoroutineDispatcher context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(context, Dispatchers.getMain())) {
            return LIZIZ;
        }
        if (Intrinsics.areEqual(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO())) {
            return LIZ;
        }
        if (Intrinsics.areEqual(context, LJ)) {
            return LIZLLL;
        }
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(context));
    }
}
