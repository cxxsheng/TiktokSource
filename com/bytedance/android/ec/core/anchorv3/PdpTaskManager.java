package com.bytedance.android.ec.core.anchorv3;

import X.C0D3Q;
import X.C0D3R;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpTaskManager {
    public static final TransmitHandler LJIIJ;
    public static final boolean LJIIJJI;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public final List<C0D3Q> LJ = new ArrayList();
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public C0D3R LJIIIIZZ;
    public String LJIIIZ;

    public final void LJ() {
        this.LIZ = true;
        if (!PdpMessageOpt.LIZIZ()) {
            LJFF(new Runnable() { // from class: com.bytedance.android.ec.core.anchorv3.PdpTaskManager$endReportFirstFrame$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PdpTaskManager pdpTaskManager = this.a;
                    pdpTaskManager.LIZJ(3, new ALambdaS838S0100000_7(pdpTaskManager, 34), null);
                    PdpTaskManager pdpTaskManager2 = this.a;
                    pdpTaskManager2.LIZJ(4, new ALambdaS838S0100000_7(pdpTaskManager2, 35), null);
                }
            });
        } else {
            LJFF(new Runnable() { // from class: com.bytedance.android.ec.core.anchorv3.PdpTaskManager$endReportFirstFrame$2
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v1, types: [X.0D3R, android.os.MessageQueue$IdleHandler] */
                @Override // java.lang.Runnable
                public final void run() {
                    if (PdpMessageOpt.LIZIZ.LJFF()) {
                        ArrayList arrayList = new ArrayList();
                        this.a.LIZJ(3, new ALambdaS838S0100000_7(this.a, 36), new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 29));
                        Lazy lazy = UIUtils.LIZ;
                        Handler handlerLIZIZ = UIUtils.LIZIZ();
                        final PdpTaskManager pdpTaskManager = this.a;
                        AsyncStackHandler.postAtFrontOfQueue(handlerLIZIZ, new Runnable() { // from class: X.0CoG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z = PdpMessageOpt.LIZ;
                                if (Intrinsics.areEqual(pdpTaskManager.LJIIIZ, PdpMessageOpt.LIZJ)) {
                                    BasePdpMessageOptWorker basePdpMessageOptWorker = PdpMessageOpt.LIZLLL;
                                    if (basePdpMessageOptWorker != null) {
                                        Field field = BasePdpMessageOptWorker.LJFF;
                                        basePdpMessageOptWorker.LJIIIIZZ();
                                    }
                                    PdpMessageOpt.LIZLLL = null;
                                }
                            }
                        });
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            final C0D3Q c0d3q = (C0D3Q) arrayList.get(size);
                            Lazy lazy2 = UIUtils.LIZ;
                            AsyncStackHandler.postAtFrontOfQueue(UIUtils.LIZIZ(), new Runnable() { // from class: X.0D3U
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c0d3q.LIZIZ();
                                }
                            });
                        }
                    } else {
                        PdpTaskManager pdpTaskManager2 = this.a;
                        pdpTaskManager2.LIZJ(3, new ALambdaS838S0100000_7(pdpTaskManager2, 37), null);
                    }
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    final PdpTaskManager pdpTaskManager3 = this.a;
                    ?? r1 = new MessageQueue.IdleHandler() { // from class: X.0D3R
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            boolean z = PdpMessageOpt.LIZ;
                            pdpTaskManager3.LJIIIZ();
                            return false;
                        }
                    };
                    pdpTaskManager3.LJIIIIZZ = r1;
                    messageQueueMyQueue.addIdleHandler(r1);
                }
            });
        }
    }

    public final void LJIIIZ() {
        if (!this.LJFF) {
            this.LJFF = true;
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZIZ().postDelayed(new Runnable() { // from class: com.bytedance.android.ec.core.anchorv3.PdpTaskManager$tryExecuteEndTask$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PdpTaskManager pdpTaskManager = this.a;
                    pdpTaskManager.LIZJ(4, new ALambdaS838S0100000_7(pdpTaskManager, 38), null);
                }
            }, PdpMessageOpt.LIZIZ.LJI());
        }
    }

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PdpAsyncTask");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "PdpTaskManager_<clinit>_asyncHandler");
        LJIIJ = transmitHandler;
        LJIIJJI = ECSettingKeys.getEC_PDP_TASK_OPT_SETTING();
    }

    public static void LJFF(Runnable runnable) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            runnable.run();
        } else {
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZIZ().post(runnable);
        }
    }

    public final synchronized void LJI(C0D3Q task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZIZ) {
            task.LIZIZ();
        } else {
            LIZ(task, 0);
        }
    }

    public final void LIZIZ(String str) {
        BasePdpMessageOptWorker basePdpMessageOptWorker;
        if (str == null) {
            return;
        }
        this.LJIIIZ = str;
        boolean z = PdpMessageOpt.LIZ;
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 28);
        if (Intrinsics.areEqual(str, PdpMessageOpt.LIZJ) && (basePdpMessageOptWorker = PdpMessageOpt.LIZLLL) != null) {
            ((ArrayList) basePdpMessageOptWorker.LJ).add(aLambdaS891S0100000_7);
        }
    }

    public final void LJIIIIZZ(final C0D3Q task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int i = task.LIZ;
        if (i != -1) {
            if (i != 0) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            LJII(task, true);
                            return;
                        }
                        return;
                    }
                    LJII(task, false);
                    return;
                }
                synchronized (this) {
                    if (this.LIZLLL) {
                        task.LIZIZ();
                    } else {
                        LIZ(task, 2);
                    }
                }
                return;
            }
            LJI(task);
            return;
        }
        LJIIJ.post(new Runnable() { // from class: X.0D3V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.LIZIZ();
            }
        });
    }

    public final void LIZ(C0D3Q c0d3q, int i) {
        synchronized (this) {
            c0d3q.LIZ = i;
            ((ArrayList) this.LJ).add(c0d3q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C0D3Q r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = com.bytedance.android.ec.core.anchorv3.PdpTaskManager.LJIIJJI
            r2 = 4
            r1 = 3
            if (r0 == 0) goto L39
            if (r5 != 0) goto L2d
            boolean r0 = r3.LJII
            if (r0 != 0) goto L35
            r3.LIZ(r4, r1)
        L14:
            boolean r0 = r3.LJII
            if (r0 == 0) goto L20
            X.0D3S r0 = new X.0D3S
            r0.<init>()
            LJFF(r0)
        L20:
            boolean r0 = r3.LJI
            if (r0 == 0) goto L2c
            X.0D3T r0 = new X.0D3T
            r0.<init>()
            LJFF(r0)
        L2c:
            return
        L2d:
            boolean r0 = r3.LJI
            if (r0 != 0) goto L35
            r3.LIZ(r4, r2)
            goto L14
        L35:
            r4.LIZIZ()
            return
        L39:
            boolean r0 = r3.LIZ
            if (r0 == 0) goto L41
            r4.LIZIZ()
            return
        L41:
            if (r5 == 0) goto L47
            r3.LIZ(r4, r2)
            return
        L47:
            r3.LIZ(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.anchorv3.PdpTaskManager.LJII(X.0D3Q, boolean):void");
    }

    public final void LIZJ(int i, Function0 function0, Function1 function1) {
        synchronized (this) {
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                C0D3Q c0d3q = (C0D3Q) it.next();
                if (c0d3q.LIZ == i) {
                    if (function1 == null) {
                        c0d3q.LIZIZ();
                    } else {
                        function1.invoke(c0d3q);
                    }
                    it.remove();
                }
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
