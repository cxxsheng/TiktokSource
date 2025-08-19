package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1H2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355451H2e {
    public final C20464814vj LIZ = new C20464814vj();
    public final C2355441H2d LIZIZ = new C2355441H2d();

    public final ExecutorService LIZ(ThreadPoolOptions threadPoolOptions, boolean z) {
        ThreadPoolExecutor threadPoolExecutorLIZ;
        this.LIZIZ.getClass();
        switch (C20464914vk.LIZ[threadPoolOptions.LIZ.ordinal()]) {
            case 1:
                threadPoolExecutorLIZ = C2355441H2d.LIZ(threadPoolOptions);
                break;
            case 2:
                threadPoolExecutorLIZ = new C1892840zFP(ThreadPoolType.DEFAULT, C2355441H2d.LIZIZ, C2355441H2d.LIZJ, ThreadPoolHelper.KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC21328818Sd(0, "tp-default", false), C2355441H2d.LJIIIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorLIZ, true);
                break;
            case 3:
                threadPoolExecutorLIZ = new C1892840zFP(ThreadPoolType.BACKGROUND, 0, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC21328818Sd(10, "tp-background", true), C2355441H2d.LJIIIZ);
                break;
            case 4:
                int i = threadPoolOptions.LIZJ;
                ThreadFactory threadFactoryC21328818Sd = threadPoolOptions.LJI;
                if (threadFactoryC21328818Sd == null) {
                    String str = threadPoolOptions.LIZIZ;
                    if (str == null) {
                        str = "tp-scheduled";
                    }
                    threadFactoryC21328818Sd = new ThreadFactoryC21328818Sd(0, str, false);
                }
                threadPoolExecutorLIZ = new TransmitScheduledThreadPoolExecutor(i, threadFactoryC21328818Sd);
                long j = threadPoolOptions.LJFF;
                if (j < 0) {
                    j = ThreadPoolHelper.SCHEDULE_KEEP_ALIVE_SECONDS;
                }
                threadPoolExecutorLIZ.setKeepAliveTime(j, TimeUnit.SECONDS);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorLIZ, true);
                break;
            case 5:
                ThreadPoolType threadPoolType = ThreadPoolType.SERIAL;
                long j2 = threadPoolOptions.LJFF;
                if (j2 < 0) {
                    j2 = ThreadPoolHelper.FIXED_KEEP_ALIVE_SECONDS;
                }
                TimeUnit timeUnit = TimeUnit.SECONDS;
                BlockingQueue linkedBlockingQueue = threadPoolOptions.LIZLLL;
                if (linkedBlockingQueue == null) {
                    linkedBlockingQueue = new LinkedBlockingQueue();
                }
                ThreadFactory threadFactoryC21328818Sd2 = threadPoolOptions.LJI;
                if (threadFactoryC21328818Sd2 == null) {
                    String str2 = threadPoolOptions.LIZIZ;
                    if (str2 == null) {
                        str2 = "tp-serial";
                    }
                    threadFactoryC21328818Sd2 = new ThreadFactoryC21328818Sd(0, str2, false);
                }
                RejectedExecutionHandler abortPolicy = threadPoolOptions.LJ;
                if (abortPolicy == null) {
                    abortPolicy = new ThreadPoolExecutor.AbortPolicy();
                }
                threadPoolExecutorLIZ = new C1892840zFP(threadPoolType, 1, 1, j2, timeUnit, linkedBlockingQueue, threadFactoryC21328818Sd2, abortPolicy);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorLIZ, true);
                break;
            case 6:
                ThreadPoolType threadPoolType2 = ThreadPoolType.FIXED;
                int i2 = threadPoolOptions.LIZJ;
                long j3 = threadPoolOptions.LJFF;
                if (j3 < 0) {
                    j3 = ThreadPoolHelper.FIXED_KEEP_ALIVE_SECONDS;
                }
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                BlockingQueue linkedBlockingQueue2 = threadPoolOptions.LIZLLL;
                if (linkedBlockingQueue2 == null) {
                    linkedBlockingQueue2 = new LinkedBlockingQueue();
                }
                ThreadFactory threadFactoryC21328818Sd3 = threadPoolOptions.LJI;
                if (threadFactoryC21328818Sd3 == null) {
                    String str3 = threadPoolOptions.LIZIZ;
                    if (str3 == null) {
                        str3 = "tp-fixed";
                    }
                    threadFactoryC21328818Sd3 = new ThreadFactoryC21328818Sd(0, str3, false);
                }
                RejectedExecutionHandler abortPolicy2 = threadPoolOptions.LJ;
                if (abortPolicy2 == null) {
                    abortPolicy2 = new ThreadPoolExecutor.AbortPolicy();
                }
                threadPoolExecutorLIZ = new C1892840zFP(threadPoolType2, i2, i2, j3, timeUnit2, linkedBlockingQueue2, threadFactoryC21328818Sd3, abortPolicy2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorLIZ, true);
                break;
            default:
                threadPoolExecutorLIZ = C2355441H2d.LIZ(threadPoolOptions);
                break;
        }
        if (ThreadPoolHelper.getConfig().LIZ) {
            C20464814vj c20464814vj = this.LIZ;
            ThreadPoolType threadPoolType3 = threadPoolOptions.LIZ;
            if (z) {
                ((HashMap) c20464814vj.LIZ).put(threadPoolType3.name(), new WeakReference(threadPoolExecutorLIZ));
            } else {
                if (((HashMap) c20464814vj.LIZIZ).get(threadPoolType3) == null) {
                    ((HashMap) c20464814vj.LIZIZ).put(threadPoolType3, new AtomicInteger(0));
                }
                Map<String, WeakReference<ExecutorService>> map = c20464814vj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(threadPoolType3.name());
                sb.append("_");
                sb.append(((AtomicInteger) ((HashMap) c20464814vj.LIZIZ).get(threadPoolType3)).incrementAndGet());
                ((HashMap) map).put(StringBuilderCache.release(sb), new WeakReference(threadPoolExecutorLIZ));
                return threadPoolExecutorLIZ;
            }
        }
        return threadPoolExecutorLIZ;
    }
}
