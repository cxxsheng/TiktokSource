package com.bytedance.android.live.initialize;

import X.C0LV3;
import X.C14SF;
import X.C14W7;
import X.C14Y3;
import X.C14Y6;
import X.C14Y7;
import X.C14YA;
import X.C20324614Xx;
import X.C20324714Xy;
import X.HandlerC503800JiZ;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.api.IWTOLogger;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler;
import com.bytedance.android.live.initialize.state.WTOSchedulerStatus;
import com.bytedance.android.live.initialize.state.WTOTaskStatus;
import com.bytedance.android.livesdkapi.init.ILiveInitTaskController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveWTO implements ILiveInitTaskController {
    public static boolean enableJatoOpt;
    public static Executor initExecutor;
    public static C20324714Xy taskListenerAdapter;
    public static final LiveWTO INSTANCE = new LiveWTO();
    public static int initThreadPoolSize = 5;
    public static int ioThreadPoolSize = 5;
    public static final Lazy mSchedulerNotify$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(19));
    public static final Lazy mWTOTaskManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(21));
    public static final Lazy mWTOPeriodTaskSchedulers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(20));

    public final boolean getEnableJatoOpt() {
        return enableJatoOpt;
    }

    public final Executor getInitExecutor() {
        return initExecutor;
    }

    public final int getInitThreadPoolSize() {
        return initThreadPoolSize;
    }

    public final int getIoThreadPoolSize() {
        return ioThreadPoolSize;
    }

    private final ConcurrentHashMap<WTOExecutePeriod, WTOTaskScheduler> getMWTOPeriodTaskSchedulers() {
        return (ConcurrentHashMap) mWTOPeriodTaskSchedulers$delegate.getValue();
    }

    public final WTOSchedulerNotify getMSchedulerNotify() {
        return (WTOSchedulerNotify) mSchedulerNotify$delegate.getValue();
    }

    public final C14W7 getMWTOTaskManager() {
        return (C14W7) mWTOTaskManager$delegate.getValue();
    }

    public final LiveWTO configInitExecutor(Executor executor) {
        initExecutor = executor;
        return this;
    }

    public final LiveWTO configIoThreadPoolSize(int i) {
        ioThreadPoolSize = i;
        return this;
    }

    public final void configJatoOpt(boolean z) {
        enableJatoOpt = z;
    }

    public final LiveWTO configThreadPoolSize(int i) {
        initThreadPoolSize = i;
        return this;
    }

    public final void setEnableJatoOpt(boolean z) {
        enableJatoOpt = z;
    }

    public final void setInitExecutor(Executor executor) {
        initExecutor = executor;
    }

    public final void setInitThreadPoolSize(int i) {
        initThreadPoolSize = i;
    }

    public final void setIoThreadPoolSize(int i) {
        ioThreadPoolSize = i;
    }

    public final LiveWTO configLogger(IWTOLogger IWTOLogger) {
        Intrinsics.checkNotNullParameter(IWTOLogger, "IWTOLogger");
        C20324614Xx.LIZ = IWTOLogger;
        return this;
    }

    public final C14YA observeScheduleState(C14Y7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getMSchedulerNotify().LIZ(listener);
    }

    public final C14YA observeTaskState(C14Y6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getMSchedulerNotify().LIZIZ(listener);
    }

    @Override // com.bytedance.android.livesdkapi.init.ILiveInitTaskController
    public void setInitTaskListener(C14Y3 c14y3) {
        if (c14y3 != null) {
            C20324714Xy c20324714Xy = taskListenerAdapter;
            if (c20324714Xy == null) {
                taskListenerAdapter = new C20324714Xy(getMSchedulerNotify(), c14y3);
                return;
            } else {
                c20324714Xy.LIZIZ = c14y3;
                return;
            }
        }
        C20324714Xy c20324714Xy2 = taskListenerAdapter;
        if (c20324714Xy2 != null) {
            c20324714Xy2.LIZ();
        }
        C20324714Xy c20324714Xy3 = taskListenerAdapter;
        if (c20324714Xy3 != null) {
            c20324714Xy3.LIZIZ = null;
        }
        taskListenerAdapter = null;
    }

    public final void cancelRepeatableTask(IWTOTask iWTOTask) {
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList;
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList2;
        Intrinsics.checkNotNullParameter(iWTOTask, "iWTOTask");
        C14W7 mWTOTaskManager = getMWTOTaskManager();
        mWTOTaskManager.getClass();
        mWTOTaskManager.LIZJ.remove(iWTOTask);
        if (mWTOTaskManager.LIZLLL.get(iWTOTask.taskExecutePeriod()) != null && (copyOnWriteArrayList = mWTOTaskManager.LIZLLL.get(iWTOTask.taskExecutePeriod())) != null && copyOnWriteArrayList.contains(iWTOTask) && (copyOnWriteArrayList2 = mWTOTaskManager.LIZLLL.get(iWTOTask.taskExecutePeriod())) != null) {
            copyOnWriteArrayList2.remove(iWTOTask);
        }
    }

    public final void commitRepeatableTask(IWTOTask iWTOTask) {
        Intrinsics.checkNotNullParameter(iWTOTask, "iWTOTask");
        C14W7 mWTOTaskManager = getMWTOTaskManager();
        mWTOTaskManager.getClass();
        mWTOTaskManager.LIZJ.add(iWTOTask);
        if (mWTOTaskManager.LIZLLL.get(iWTOTask.taskExecutePeriod()) == null) {
            mWTOTaskManager.LIZLLL.put(iWTOTask.taskExecutePeriod(), new CopyOnWriteArrayList<>());
        }
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = mWTOTaskManager.LIZLLL.get(iWTOTask.taskExecutePeriod());
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(iWTOTask);
        }
        triggerWTOPeriodTaskExecute(iWTOTask.taskExecutePeriod(), false);
    }

    public final boolean ensureTaskReady(int i) {
        C14Y3 c14y3;
        IWTOTask iWTOTask = getMWTOTaskManager().LIZIZ.get(Integer.valueOf(i));
        boolean z = false;
        if (iWTOTask != null) {
            if (C14SF.LIZ(iWTOTask).LIZIZ != WTOTaskStatus.IDLE) {
                C20324714Xy c20324714Xy = taskListenerAdapter;
                if (c20324714Xy != null && (c14y3 = c20324714Xy.LIZIZ) != null) {
                    c14y3.LIZJ(iWTOTask.taskBusinessInfo());
                }
                WTOTaskProxy wTOTaskProxyLIZ = C14SF.LIZ(iWTOTask);
                ReentrantLock reentrantLock = wTOTaskProxyLIZ.LIZJ;
                reentrantLock.lock();
                try {
                    if (wTOTaskProxyLIZ.LIZIZ == WTOTaskStatus.FINISHED) {
                        z = true;
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } else {
                WTOTaskProxy wTOTaskProxyLIZ2 = C14SF.LIZ(iWTOTask);
                WTOTaskScheduler wTOTaskScheduler = INSTANCE.getMWTOPeriodTaskSchedulers().get(iWTOTask.taskExecutePeriod());
                if (wTOTaskScheduler != null) {
                    WTOTaskScheduler.LJI(wTOTaskScheduler, wTOTaskProxyLIZ2, "ensureReady", null, 4);
                }
                if (wTOTaskProxyLIZ2.LIZIZ == WTOTaskStatus.FINISHED) {
                    return true;
                }
            }
        }
        return z;
    }

    public final void triggerWTOPeriodTaskExecute(WTOExecutePeriod period, boolean z) {
        Intrinsics.checkNotNullParameter(period, "period");
        int i = 0;
        if (Intrinsics.areEqual(period, WTOExecutePeriod.LAUNCH.INSTANCE) || Intrinsics.areEqual(period, WTOExecutePeriod.COMPONENT_INJECT.INSTANCE)) {
            C14W7 mWTOTaskManager = getMWTOTaskManager();
            mWTOTaskManager.getClass();
            C0LV3 c0lv3 = (C0LV3) ((LinkedHashMap) mWTOTaskManager.LJ).get(period);
            if (c0lv3 != null && c0lv3.LIZIZ) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int size = c0lv3.LIZ.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (!linkedHashSet.contains(Integer.valueOf(c0lv3.LIZ.get(i).taskID()))) {
                        IWTOTask iWTOTask = c0lv3.LIZ.get(i);
                        Intrinsics.checkNotNullExpressionValue(iWTOTask, "get(...)");
                        if (c0lv3.LIZ(iWTOTask, linkedHashSet, arrayList, arrayList2)) {
                            List listSubList = arrayList2.subList(arrayList2.indexOf(CollectionsKt___CollectionsKt.last((List) arrayList2)), arrayList2.size());
                            if (listSubList != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("启动任务存在环：");
                                sb.append(listSubList);
                                throw new RuntimeException(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    i++;
                }
            }
        }
        if (getMWTOPeriodTaskSchedulers().get(period) == null) {
            LiveWTO liveWTO = INSTANCE;
            liveWTO.getMWTOPeriodTaskSchedulers().put(period, new WTOTaskScheduler(period, liveWTO.getMWTOTaskManager(), WTOThreadPoolHelper.INSTANCE.getMCpuMixedCommonThreadPool(), liveWTO.getMSchedulerNotify()));
        }
        final WTOTaskScheduler wTOTaskScheduler = getMWTOPeriodTaskSchedulers().get(period);
        if (wTOTaskScheduler != null && wTOTaskScheduler.LJ == WTOSchedulerStatus.IDLE) {
            final Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper) { // from class: X.0JiZ
                    @Override // android.os.Handler
                    public final void handleMessage(Message msg) {
                        try {
                            StackCarrier.replay(msg);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            super.handleMessage(msg);
                            if (msg.what == 10000001) {
                                wTOTaskScheduler.LJIILJJIL.invoke();
                            }
                        } finally {
                            StackCarrier.restore();
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "WTOTaskScheduler_setLockLooper");
                wTOTaskScheduler.LJIILIIL = (HandlerC503800JiZ) transmitHandler;
            }
            wTOTaskScheduler.LJIIL.lock();
            wTOTaskScheduler.LJIIIZ = System.currentTimeMillis();
            wTOTaskScheduler.LJ = WTOSchedulerStatus.RUNNING;
            wTOTaskScheduler.LIZLLL.LIZJ(10004, wTOTaskScheduler.LIZ);
            WTOExecutePeriod wTOExecutePeriod = wTOTaskScheduler.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("startTime", Long.valueOf(wTOTaskScheduler.LJIIIZ));
            linkedHashMap.put("scheduleThreadId", Long.valueOf(ThreadMethodProxy.currentThread().getId()));
            linkedHashMap.put("allTaskSize", Integer.valueOf(wTOTaskScheduler.LJII));
            linkedHashMap.put("blockTaskSize", Integer.valueOf(wTOTaskScheduler.LJFF));
            C20324614Xx.LIZLLL(wTOExecutePeriod, "______SCHEDULE STARTED______", linkedHashMap);
            if (z) {
                wTOTaskScheduler.LJIIIIZZ();
                return;
            }
            synchronized (wTOTaskScheduler) {
                if (wTOTaskScheduler.LJFF > 0) {
                    synchronized (wTOTaskScheduler.LJIIJJI) {
                        while (wTOTaskScheduler.LJI.get() != wTOTaskScheduler.LJFF) {
                            wTOTaskScheduler.LJII();
                            wTOTaskScheduler.LJIIJJI.wait();
                        }
                    }
                    wTOTaskScheduler.LJ();
                }
                if (wTOTaskScheduler.LJIIIIZZ.get() != wTOTaskScheduler.LJII) {
                    wTOTaskScheduler.LJIIJ = wTOTaskScheduler.LIZLLL.LIZIZ(wTOTaskScheduler);
                    wTOTaskScheduler.LJII();
                } else {
                    wTOTaskScheduler.LJFF();
                }
            }
        }
    }
}
