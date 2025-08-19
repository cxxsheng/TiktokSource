package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS193S0101000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357821HBh {
    public HandlerC2357901HBp LIZ;
    public final Object LIZIZ;
    public final ThreadLocal<BdpTask> LIZJ;
    public boolean LIZLLL;
    public final int LJ;
    public final Lazy LJFF;
    public final BlockingQueueC2357861HBl<C1HBW<?>> LJI;
    public final C2357871HBm<C1HBW<?>> LJII;
    public final InterfaceC2357921HBr LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final TransmitThreadPoolExecutor LJIIJ;
    public final Lazy LJIIJJI;

    public static void LIZ() {
        if (BdpTrace.ENABLE) {
            C2270171Dme.LIZLLL();
            C2270171Dme.LIZIZ.remove();
        }
    }

    public final Handler LJ() {
        return (Handler) this.LJIIJJI.getValue();
    }

    public final BdpThreadService LJFF() {
        return (BdpThreadService) this.LJIIIZ.getValue();
    }

    public final BlockingQueueC2357841HBj<C1HBW<?>> LJI() {
        return (BlockingQueueC2357841HBj) this.LJFF.getValue();
    }

    public final HandlerC2357901HBp LIZLLL() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Bdp-Logic", 10);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1HBp
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1HBW c1hbwPoll = this.r.LJI.poll();
                if (c1hbwPoll == null) {
                    return;
                }
                BdpTask bdpTask = c1hbwPoll.a;
                Intrinsics.checkNotNullExpressionValue(bdpTask, "task.task");
                if (this.r.LJIIIIZZ.LIZ(bdpTask)) {
                    return;
                }
                try {
                    Thread.interrupted();
                    this.r.LIZJ.set(bdpTask);
                    this.r.getClass();
                    C2357821HBh.LIZIZ(bdpTask);
                    c1hbwPoll.run();
                } finally {
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BdpPoolExecutor_createLogicHandler");
        return (HandlerC2357901HBp) transmitHandler;
    }

    public final void LIZJ(BdpTask bdpTask) {
        this.LJIIIIZZ.LIZIZ(bdpTask);
    }

    public final void LJII(C1HBW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BdpTask.TaskType taskType = task.a.taskType;
        if (taskType == BdpTask.TaskType.LOGIC) {
            this.LJI.remove(task);
        } else if (taskType == BdpTask.TaskType.MAIN) {
            this.LJII.remove(task);
        } else {
            LJI().remove(task);
        }
    }

    public static void LIZIZ(BdpTask bdpTask) {
        String strRelease;
        String str;
        if (BdpTrace.ENABLE) {
            C2270171Dme.LIZIZ.set(bdpTask.getTracePoints$bdp_infrastructure_release());
            StringBuilder sb = new StringBuilder();
            if (bdpTask.getTracePoints$bdp_infrastructure_release().size() > 0) {
                TracePoint first = bdpTask.getTracePoints$bdp_infrastructure_release().getFirst();
                if (first.event == 3) {
                    sb.append(first.getEventKey());
                }
            }
            if (bdpTask.delayMillis > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#DLY:");
                sb2.append(bdpTask.delayMillis);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('#');
            sb3.append(bdpTask.submitType);
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('#');
            sb4.append(bdpTask.taskType);
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append('#');
            sb5.append(bdpTask.priorityLevel);
            sb.append(StringBuilderCache.release(sb5));
            String str2 = bdpTask.trace;
            if (str2 != null && str2.length() != 0) {
                str = bdpTask.trace;
            } else {
                str = "BdpTask no trace";
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sub.toString()");
            TracePoint tracePoint = new TracePoint(str, string, 1);
            C2270171Dme.LIZJ(tracePoint);
            C2270171Dme.LIZ(bdpTask.getTracePoints$bdp_infrastructure_release(), tracePoint);
        }
    }

    public C2357821HBh(int i, int i2, C2357831HBi executeListener) {
        Intrinsics.checkNotNullParameter(executeListener, "executeListener");
        this.LIZIZ = new Object();
        this.LIZJ = new ThreadLocal<>();
        int iMax = Math.max(2, Math.round(i / 3.0f));
        this.LJ = i2;
        Math.max(2, i - 2);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS193S0101000_51(i2, this, 3));
        this.LJI = new BlockingQueueC2357861HBl<>();
        this.LJII = new C2357871HBm<>();
        this.LJIIIIZZ = executeListener;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(33));
        this.LJIIJ = new TransmitThreadPoolExecutor(iMax, iMax, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gx2
            public final ThreadGroup a;
            public final AtomicInteger b;
            public final String c;

            {
                ThreadGroup threadGroup = new ThreadGroup("BdpPool");
                threadGroup.setDaemon(false);
                threadGroup.setMaxPriority(10);
                this.a = threadGroup;
                this.b = new AtomicInteger(1);
                this.c = "BdpPool-OWN-";
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                int andIncrement = this.b.getAndIncrement();
                ThreadGroup threadGroup = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append(andIncrement);
                TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb)) { // from class: X.0Gx1
                    public CallbackRunnable _d_p;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            Process.setThreadPriority(-4);
                            super.run();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }
                };
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                if (transmitThread.getPriority() != 5) {
                    ThreadMethodProxy.setPriority(transmitThread, 5);
                }
                return transmitThread;
            }
        });
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 161));
    }
}
