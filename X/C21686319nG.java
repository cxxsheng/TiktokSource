package X;

import Y.ARunnableS381S0100000_45;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskDelayTimeAB;
import com.ss.android.ugc.aweme.experiment.BgTaskMemoryOptExperiment;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21686319nG {
    public static volatile C21686319nG LJIIIZ;
    public final Queue<Runnable> LIZ = new LinkedBlockingQueue();
    public final Queue<Runnable> LIZIZ = new LinkedBlockingQueue();
    public volatile boolean LIZJ = false;
    public volatile boolean LIZLLL = false;
    public final AtomicBoolean LJ = new AtomicBoolean(true);
    public boolean LJFF = false;
    public final ExecutorService LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("alog-delay"));
    public final int LJII;
    public final HandlerC21686219nF LJIIIIZZ;

    public static C21686319nG LIZJ() {
        if (LJIIIZ == null) {
            synchronized (C21686319nG.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C21686319nG();
                }
            }
        }
        return LJIIIZ;
    }

    public final void LIZ() {
        if (((Boolean) BgTaskMemoryOptExperiment.LIZ.getValue()).booleanValue() && this.LJ.compareAndSet(true, false)) {
            sendEmptyMessageDelayed(1, 5000L);
        }
    }

    public C21686319nG() {
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("scroll-bg-task", 1);
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        this.LJII = ((Number) ScrollBgTaskDelayTimeAB.LIZ.getValue()).intValue();
        final Looper looper = handlerThreadObtainReuseHandlerThreadForASM.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.19nF
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                if (message.what == 1) {
                    C21686319nG c21686319nG = this.r;
                    c21686319nG.LIZLLL = true;
                    if (!c21686319nG.LIZJ && !c21686319nG.LIZIZ.isEmpty()) {
                        c21686319nG.LJI.submit(new ARunnableS381S0100000_45(c21686319nG, 5));
                    }
                    Queue<Runnable> queue = c21686319nG.LIZ;
                    while (!c21686319nG.LIZJ && !queue.isEmpty()) {
                        Runnable runnable = (Runnable) ((LinkedBlockingQueue) queue).poll();
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    c21686319nG.LIZLLL = false;
                    c21686319nG.LJ.set(true);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BgTaskManager_<init>_handler");
        this.LJIIIIZZ = (HandlerC21686219nF) transmitHandler;
    }

    public final void LIZIZ(Runnable runnable) {
        this.LIZ.add(runnable);
        LIZ();
    }
}
