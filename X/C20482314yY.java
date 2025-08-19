package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.AppActivateTimerManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.14yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20482314yY {
    public PthreadTimer LIZ;
    public C20482114yW LIZIZ;
    public InterfaceC20483714ym LIZJ;
    public int LIZLLL = 1;

    public final synchronized void LIZIZ() {
        LuckyDogLogger.i("TimerTaskManager", "stopTimerTask() called");
        PthreadTimer pthreadTimer = this.LIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
            this.LIZ = null;
        }
        C20482114yW c20482114yW = this.LIZIZ;
        if (c20482114yW != null) {
            c20482114yW.cancel();
            this.LIZIZ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.14yW] */
    public final synchronized void LIZ() {
        LuckyDogLogger.i("TimerTaskManager", "startTimerTask() called");
        if (this.LIZ == null) {
            this.LIZ = new PthreadTimer("AppActivateTimerManager");
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new TransmitTimerTask() { // from class: X.14yW
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void LIZ() {
                    int i;
                    C20482314yY c20482314yY = this.b;
                    InterfaceC20483714ym interfaceC20483714ym = c20482314yY.LIZJ;
                    if (interfaceC20483714ym != null) {
                        int i2 = c20482314yY.LIZLLL;
                        C20482014yV c20482014yV = (C20482014yV) interfaceC20483714ym;
                        c20482014yV.LJFF.clear();
                        if (c20482014yV.LIZJ && !((CopyOnWriteArraySet) c20482014yV.LJ).isEmpty()) {
                            Iterator it = ((CopyOnWriteArraySet) c20482014yV.LJ).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (!"null_read_scene".equals(next)) {
                                    c20482014yV.LJFF.put(next, Integer.valueOf(i2));
                                }
                            }
                        }
                        try {
                            AppActivateTimerManager appActivateTimerManager = AppActivateTimerManager.getInstance();
                            if (c20482014yV.LIZLLL) {
                                i = i2;
                            } else {
                                i = 0;
                            }
                            if (!c20482014yV.LIZJ) {
                                i2 = 0;
                            }
                            appActivateTimerManager.LJ(i, i2, c20482014yV.LJFF, false);
                        } catch (ClassCastException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.DefaultSceneTimerTaskManager", "onTimerRun", "java/lang/ClassCastException", ProfileManager.VERSION);
                            LuckyDogLogger.e("LuckyDogSceneTimeManager", e.getMessage());
                        }
                    }
                }
            };
        }
        long j = 1000 * this.LIZLLL;
        this.LIZ.schedule(this.LIZIZ, j, j);
    }
}
