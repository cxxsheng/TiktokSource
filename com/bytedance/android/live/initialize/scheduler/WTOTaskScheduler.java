package com.bytedance.android.live.initialize.scheduler;

import X.C14SF;
import X.C14W7;
import X.C14Y1;
import X.C14Y6;
import X.C20324614Xx;
import X.HandlerC503800JiZ;
import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOThreadPoolHelper;
import com.bytedance.android.live.initialize.WTOThreadWorkType;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler;
import com.bytedance.android.live.initialize.state.WTOSchedulerStatus;
import com.bytedance.android.live.initialize.state.WTOTaskStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class WTOTaskScheduler implements C14Y6 {
    public final WTOExecutePeriod LIZ;
    public final C14W7 LIZIZ;
    public ExecutorService LIZJ;
    public final WTOSchedulerNotify LIZLLL;
    public volatile WTOSchedulerStatus LJ;
    public final int LJFF;
    public final AtomicInteger LJI;
    public final int LJII;
    public final AtomicInteger LJIIIIZZ;
    public long LJIIIZ;
    public C14Y1 LJIIJ;
    public final Object LJIIJJI;
    public final ReentrantLock LJIIL;
    public HandlerC503800JiZ LJIILIIL;
    public final Function0<Boolean> LJIILJJIL;

    /* loaded from: classes5.dex */
    public static final class TaskExecuteError extends RuntimeException {
        public final Exception exception;
        public final String msg;

        public final TaskExecuteError copy(String msg, Exception exc) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new TaskExecuteError(msg, exc);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskExecuteError)) {
                return false;
            }
            TaskExecuteError taskExecuteError = (TaskExecuteError) obj;
            return Intrinsics.areEqual(this.msg, taskExecuteError.msg) && Intrinsics.areEqual(this.exception, taskExecuteError.exception);
        }

        public int hashCode() {
            int iHashCode = this.msg.hashCode() * 31;
            Exception exc = this.exception;
            return iHashCode + (exc == null ? 0 : exc.hashCode());
        }

        @Override // java.lang.Throwable
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TaskExecuteError(msg=");
            sb.append(this.msg);
            sb.append(", exception=");
            sb.append(this.exception);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Exception getException() {
            return this.exception;
        }

        public final String getMsg() {
            return this.msg;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskExecuteError(String msg, Exception exc) {
            super(msg, exc);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
            this.exception = exc;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.14Xu] */
    public final void LIZLLL() throws Throwable {
        final WTOTaskProxy wTOTaskProxyLIZ;
        synchronized (this.LJIIJJI) {
            IWTOTask iWTOTask = (IWTOTask) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ.LIZ(this.LIZ));
            if (iWTOTask != null) {
                wTOTaskProxyLIZ = C14SF.LIZ(iWTOTask);
                if (wTOTaskProxyLIZ != null) {
                    wTOTaskProxyLIZ.LIZIZ = WTOTaskStatus.QUEUE;
                }
            } else {
                wTOTaskProxyLIZ = null;
            }
        }
        if (wTOTaskProxyLIZ != null) {
            LJI(this, wTOTaskProxyLIZ, null, new Runnable() { // from class: X.14Xu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("thread:");
                    sb.append(ThreadMethodProxy.currentThread().getId());
                    sb.append(", ");
                    sb.append(wTOTaskProxyLIZ.LIZ.taskBusinessInfo());
                    sb.append(" execute finish!");
                    C20324614Xx.LIZJ(StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(wTOTaskProxyLIZ.LIZ.taskExecutePeriod(), this.LIZ)) {
                        if (this.LJI.get() == this.LJFF) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("thread:");
                            sb2.append(ThreadMethodProxy.currentThread().getId());
                            sb2.append(", ");
                            sb2.append(this.LIZ.LIZ);
                            sb2.append(" block task execute finish!");
                            C20324614Xx.LIZJ(StringBuilderCache.release(sb2));
                            this.LJ();
                        }
                        int i = this.LJIIIIZZ.get();
                        WTOTaskScheduler wTOTaskScheduler = this;
                        if (i != wTOTaskScheduler.LJII) {
                            wTOTaskScheduler.LIZLLL();
                        }
                    }
                }
            }, 2);
        }
    }

    public final void LJ() {
        HandlerC503800JiZ handlerC503800JiZ;
        WTOSchedulerStatus wTOSchedulerStatus = this.LJ;
        WTOSchedulerStatus wTOSchedulerStatus2 = WTOSchedulerStatus.BLOCK_FINISHED;
        if (wTOSchedulerStatus != wTOSchedulerStatus2) {
            this.LJ = wTOSchedulerStatus2;
            if (!this.LJIILJJIL.invoke().booleanValue() && (handlerC503800JiZ = this.LJIILIIL) != null) {
                handlerC503800JiZ.sendMessage(handlerC503800JiZ.obtainMessage(10000001));
            }
            WTOExecutePeriod wTOExecutePeriod = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("finishTime", Long.valueOf(System.currentTimeMillis()));
            linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - this.LJIIIZ));
            linkedHashMap.put("schedule_thread_id", Long.valueOf(ThreadMethodProxy.currentThread().getId()));
            linkedHashMap.put("all_block_size", Integer.valueOf(this.LJFF));
            linkedHashMap.put("complete_block_size", this.LJI);
            linkedHashMap.put("lock_status", Boolean.valueOf(this.LJIIL.isLocked()));
            C20324614Xx.LIZLLL(wTOExecutePeriod, "     SCHEDULE UNLOCK     ", linkedHashMap);
        }
    }

    public final void LJFF() {
        WTOSchedulerStatus wTOSchedulerStatus = this.LJ;
        WTOSchedulerStatus wTOSchedulerStatus2 = WTOSchedulerStatus.FINISHED;
        if (wTOSchedulerStatus != wTOSchedulerStatus2) {
            this.LJ = wTOSchedulerStatus2;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIIZ;
            WTOExecutePeriod wTOExecutePeriod = this.LIZ;
            wTOExecutePeriod.LIZIZ = jCurrentTimeMillis;
            this.LIZLLL.LIZJ(10005, wTOExecutePeriod);
            WTOExecutePeriod wTOExecutePeriod2 = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("finishTime", Long.valueOf(System.currentTimeMillis()));
            linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
            linkedHashMap.put("schedule_thread_id", Long.valueOf(ThreadMethodProxy.currentThread().getId()));
            linkedHashMap.put("all_task_size", Integer.valueOf(this.LJII));
            linkedHashMap.put("complete_size", this.LJIIIIZZ);
            C20324614Xx.LIZLLL(wTOExecutePeriod2, "______SCHEDULE FINISHED______", linkedHashMap);
        }
    }

    public final void LJII() {
        ExecutorService mCpuMixedCommonThreadPool;
        for (final IWTOTask iWTOTask : this.LIZIZ.LIZ(this.LIZ)) {
            C14SF.LIZ(iWTOTask).LIZIZ = WTOTaskStatus.QUEUE;
            if ((iWTOTask instanceof IWTORepeatableTask) && ((IWTORepeatableTask) iWTOTask).taskThreadWorkType() == WTOThreadWorkType.IO) {
                mCpuMixedCommonThreadPool = WTOThreadPoolHelper.INSTANCE.getMIOThreadPool();
            } else if (iWTOTask.taskPriorityType() == WTOPriorityType.NOW) {
                mCpuMixedCommonThreadPool = WTOThreadPoolHelper.INSTANCE.getMCpuMixedHighPriorityThreadPool();
            } else {
                mCpuMixedCommonThreadPool = WTOThreadPoolHelper.INSTANCE.getMCpuMixedCommonThreadPool();
            }
            this.LIZJ = mCpuMixedCommonThreadPool;
            mCpuMixedCommonThreadPool.execute(new Runnable() { // from class: X.14Xw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    WTOTaskScheduler.LJI(this.a, C14SF.LIZ(iWTOTask), null, null, 6);
                }
            });
        }
    }

    public final void LJIIIIZZ() throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread:");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(", start schedule ");
        sb.append(this.LIZ.LIZ);
        sb.append(" tasks");
        C20324614Xx.LIZJ(StringBuilderCache.release(sb));
        Iterator<Integer> it = RangesKt___RangesKt.until(1, LiveWTO.INSTANCE.getInitThreadPoolSize()).iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            Executor initExecutor = LiveWTO.INSTANCE.getInitExecutor();
            if (initExecutor == null) {
                initExecutor = WTOThreadPoolHelper.INSTANCE.getMCpuMixedCommonThreadPool();
            }
            initExecutor.execute(new Runnable() { // from class: X.14Xv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("new thread");
                    sb2.append(ThreadMethodProxy.currentThread().getId());
                    sb2.append(" to execute task");
                    C20324614Xx.LIZJ(StringBuilderCache.release(sb2));
                    this.a.LIZLLL();
                }
            });
        }
        LIZLLL();
        synchronized (this.LJIIJJI) {
            while (this.LJIIIIZZ.get() < this.LJII) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("thread:");
                sb2.append(ThreadMethodProxy.currentThread().getId());
                sb2.append(",  wait task execute finish!");
                C20324614Xx.LIZJ(StringBuilderCache.release(sb2));
                this.LJIIJJI.wait();
            }
        }
        LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZ.LIZ);
        sb3.append(" all task execute finish!");
        C20324614Xx.LIZJ(StringBuilderCache.release(sb3));
    }

    @Override // X.C14Y6
    public final void LIZ(WTOTaskProxy taskProxy) {
        Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
    }

    @Override // X.C14Y6
    public final void LIZIZ(WTOTaskProxy taskProxy) {
        Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
    }

    @Override // X.C14Y6
    public final void LIZJ(WTOTaskProxy taskProxy) {
        Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
        if (Intrinsics.areEqual(taskProxy.LIZ.taskExecutePeriod(), this.LIZ)) {
            if (this.LJIIIIZZ.get() == this.LJII) {
                C14Y1 c14y1 = this.LJIIJ;
                if (c14y1 != null) {
                    Object obj = c14y1.LIZIZ.get();
                    if (obj != null) {
                        c14y1.LIZ.invoke(obj);
                    }
                    c14y1.LIZIZ.clear();
                }
                LJFF();
                return;
            }
            LJII();
        }
    }

    public WTOTaskScheduler(WTOExecutePeriod period, C14W7 mWTOTaskManager, ExecutorService executorService, WTOSchedulerNotify schedulerNotify) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(mWTOTaskManager, "mWTOTaskManager");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(schedulerNotify, "schedulerNotify");
        this.LIZ = period;
        this.LIZIZ = mWTOTaskManager;
        this.LIZJ = executorService;
        this.LIZLLL = schedulerNotify;
        this.LJ = WTOSchedulerStatus.IDLE;
        mWTOTaskManager.getClass();
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = mWTOTaskManager.LIZLLL.get(period);
        if (copyOnWriteArrayList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : copyOnWriteArrayList) {
                if (((Boolean) C14SF.LIZ((IWTOTask) obj).LIZLLL.getValue()).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        this.LJFF = size;
        this.LJI = new AtomicInteger(0);
        C14W7 c14w7 = this.LIZIZ;
        WTOExecutePeriod period2 = this.LIZ;
        c14w7.getClass();
        Intrinsics.checkNotNullParameter(period2, "period");
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList2 = c14w7.LIZLLL.get(period2);
        if (copyOnWriteArrayList2 != null) {
            size2 = copyOnWriteArrayList2.size();
        } else {
            size2 = 0;
        }
        this.LJII = size2;
        this.LJIIIIZZ = new AtomicInteger(0);
        this.LJIIJJI = new Object();
        this.LJIIL = new ReentrantLock();
        this.LJIILJJIL = new ALambdaS872S0100000_41(this, 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(final com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler r12, final com.bytedance.android.live.initialize.model.WTOTaskProxy r13, java.lang.String r14, X.RunnableC20324314Xu r15, int r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler.LJI(com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler, com.bytedance.android.live.initialize.model.WTOTaskProxy, java.lang.String, X.14Xu, int):void");
    }
}
