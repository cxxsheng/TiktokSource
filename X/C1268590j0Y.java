package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockReliefExecutorAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedTransferQueue;

/* renamed from: X.0j0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268590j0Y {
    public static volatile C1268590j0Y LJ;
    public final Thread LIZ;
    public final BlockingQueue<Runnable> LIZIZ;
    public final TransmitHandler LIZJ;
    public volatile boolean LIZLLL;

    public static C1268590j0Y LIZ() {
        if (LJ == null) {
            synchronized (C1268590j0Y.class) {
                if (LJ == null) {
                    LJ = new C1268590j0Y();
                }
            }
        }
        return LJ;
    }

    public C1268590j0Y() {
        boolean zBooleanValue = ((Boolean) BlockReliefExecutorAB.LIZ.getValue()).booleanValue();
        this.LIZIZ = new LinkedTransferQueue();
        if (zBooleanValue) {
            ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(this, 85);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Block_Check");
            sb.append("_s");
            this.LIZ = new Thread(aRunnableS363S0100000_27, StringBuilderCache.release(sb));
        } else {
            this.LIZ = new TransmitThread(new ARunnableS363S0100000_27(this, 85), "Block_Check");
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WorkThreadQueue_<init>_mUiHandler");
        this.LIZJ = transmitHandler;
    }

    public final void LIZJ(Runnable runnable) {
        ((LinkedTransferQueue) this.LIZIZ).offer(runnable);
    }

    public static void LIZIZ(C1268590j0Y c1268590j0Y) {
        c1268590j0Y.getClass();
        while (true) {
            try {
                ((Runnable) ((LinkedTransferQueue) c1268590j0Y.LIZIZ).take()).run();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.blo.wor8", "loo", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
