package com.byted.cast.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.threadpool.CastScheduledThreadPoolExecutor;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.threadpool.CastThreadPoolExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class Dispatcher {
    public static int CORE_POOL_SIZE = 16;
    public static int MAX_POOL_SIZE = 64;
    public static volatile Dispatcher sInstance;
    public final Handler byteCastHandler;
    public final HandlerThread byteCastHandlerThread;
    public CastThreadPoolExecutor executorService;
    public final MainThreadExecutor mainThreadExecutor;
    public CastScheduledThreadPoolExecutor scheduledExecutorService;
    public Map<String, ScheduledFuture> scheduledExecutorServiceMap;

    public Handler getByteCastHandler() {
        return this.byteCastHandler;
    }

    public Executor getExecutor() {
        return this.executorService;
    }

    public Dispatcher() {
        this(CORE_POOL_SIZE, MAX_POOL_SIZE);
    }

    public Looper getByteCastThreadLooper() {
        return this.byteCastHandlerThread.getLooper();
    }

    public boolean isMainThread() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    public static Dispatcher getInstance() {
        if (sInstance == null) {
            synchronized (Dispatcher.class) {
                if (sInstance == null) {
                    sInstance = new Dispatcher();
                }
            }
        }
        return sInstance;
    }

    public void enqueue(Runnable runnable) {
        this.executorService.execute(runnable);
    }

    public void runOnByteCastThread(Runnable runnable) {
        this.byteCastHandler.post(runnable);
    }

    public boolean taskIsAlive(String str) {
        return this.scheduledExecutorServiceMap.containsKey(str);
    }

    public void remove(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.executorService.remove(runnable);
    }

    public void runOnMainThread(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            this.mainThreadExecutor.execute(runnable);
        }
    }

    public static void enableCompatibleConfig(String str) {
        if (TextUtils.equals(str, "sink")) {
            CORE_POOL_SIZE = 8;
            MAX_POOL_SIZE = 32;
        } else {
            CORE_POOL_SIZE = 16;
            MAX_POOL_SIZE = 64;
        }
    }

    public void shutdownScheduleService(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shutdownScheduleService, key:");
        sb.append(str);
        Logger.i("Dispatcher", StringBuilderCache.release(sb));
        ScheduledFuture scheduledFuture = this.scheduledExecutorServiceMap.get(str);
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.scheduledExecutorServiceMap.remove(str);
        }
    }

    public void delaySchedule(Runnable runnable, int i) {
        this.scheduledExecutorService.schedule(runnable, i, TimeUnit.SECONDS);
    }

    public Dispatcher(int i, int i2) {
        this.mainThreadExecutor = new MainThreadExecutor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dispatcher, corePoolSize:");
        sb.append(i);
        sb.append(", maxPoolSize:");
        sb.append(i2);
        Logger.d("Dispatcher", StringBuilderCache.release(sb));
        this.executorService = new CastThreadPoolExecutor(i, i2, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(128), new CastThreadFactory("Dispatcher"), new ThreadPoolExecutor.DiscardOldestPolicy());
        this.scheduledExecutorService = new CastScheduledThreadPoolExecutor(8, new CastThreadFactory("Dispatcher"));
        this.scheduledExecutorServiceMap = new ConcurrentHashMap();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ByteCast");
        this.byteCastHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "Dispatcher_<init>_byteCastHandler");
        this.byteCastHandler = transmitHandler;
    }

    public void delaySchedule(String str, Runnable runnable, int i) {
        if (this.scheduledExecutorServiceMap.containsKey(str)) {
            return;
        }
        this.scheduledExecutorServiceMap.put(str, this.scheduledExecutorService.schedule(runnable, i, TimeUnit.SECONDS));
    }

    public void printThreadPool(ContextManager.CastContext castContext, String str, String str2) throws JSONException {
        int size = this.executorService.getQueue().size();
        int activeCount = this.executorService.getActiveCount();
        int largestPoolSize = this.executorService.getLargestPoolSize();
        long taskCount = this.executorService.getTaskCount();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(", dispatcher info: queueSize: ");
        sb.append(size);
        sb.append(", activeCount: ");
        sb.append(activeCount);
        sb.append(", largestSize: ");
        sb.append(largestPoolSize);
        sb.append(", taskCount: ");
        sb.append(taskCount);
        String strRelease = StringBuilderCache.release(sb);
        ContextManager.getLogger(castContext).d("Dispatcher", strRelease);
        ContextManager.getMonitor(castContext).sendCustomEvent(str, "Dispatcher_Count", strRelease);
    }

    public void schedule(String str, Runnable runnable, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schedule, taskName:");
        sb.append(str);
        Logger.i("Dispatcher", StringBuilderCache.release(sb));
        if (this.scheduledExecutorServiceMap.containsKey(str)) {
            return;
        }
        this.scheduledExecutorServiceMap.put(str, this.scheduledExecutorService.scheduleAtFixedRate(runnable, 3L, i, TimeUnit.SECONDS));
    }

    public void schedule(String str, Runnable runnable, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schedule, taskName:");
        sb.append(str);
        sb.append(", initDelayTime:");
        sb.append(i2);
        Logger.i("Dispatcher", StringBuilderCache.release(sb));
        if (this.scheduledExecutorServiceMap.containsKey(str)) {
            return;
        }
        this.scheduledExecutorServiceMap.put(str, this.scheduledExecutorService.scheduleAtFixedRate(runnable, i2, i, TimeUnit.SECONDS));
    }
}
