package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0vPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1745190vPG {
    public final TransmitHandler LIZ;
    public final LinkedBlockingQueue<RunnableC1744890vOm> LIZIZ;
    public final HashMap<String, RunnableC1744890vOm> LIZJ;
    public C1753630vcs LIZLLL;
    public String LJ;

    public C1745190vPG() {
        if (Looper.myLooper() == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BaseProcessor_<init>_mMainHandler");
            this.LIZ = transmitHandler;
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(Looper.myLooper());
            QmiHandler.setName2(transmitHandler2, "BaseProcessor_<init>_mMainHandler");
            this.LIZ = transmitHandler2;
        }
        this.LIZIZ = new LinkedBlockingQueue<>();
        this.LIZJ = new HashMap<>();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0vcs, java.lang.Thread] */
    public final void LIZ(RunnableC1744890vOm runnableC1744890vOm) {
        IMLog.i("BaseProcessor doTask");
        if (this.LIZLLL == null) {
            final String str = this.LJ;
            final LinkedBlockingQueue<RunnableC1744890vOm> linkedBlockingQueue = this.LIZIZ;
            final HashMap<String, RunnableC1744890vOm> map = this.LIZJ;
            ?? r3 = new TransmitThread(str, linkedBlockingQueue, map) { // from class: X.0vcs
                public CallbackRunnable _d_p;
                public final Queue<RunnableC1744890vOm> u;
                public final Map<String, RunnableC1744890vOm> v;
                public final boolean w;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        LIZLLL();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void LIZLLL() {
                    while (this.w) {
                        synchronized (this.u) {
                            if (this.u.isEmpty()) {
                                try {
                                    this.u.wait();
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.ba.que8", "com_ss_android_ugc_aweme_im_sdk_chat_media_base_QueueTaskThread_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    C559630LqQ.LIZJ(e);
                                }
                            }
                        }
                        RunnableC1744890vOm runnableC1744890vOmPoll = this.u.poll();
                        if (runnableC1744890vOmPoll != null) {
                            this.v.put(runnableC1744890vOmPoll.a, runnableC1744890vOmPoll);
                            runnableC1744890vOmPoll.b = this.v;
                            runnableC1744890vOmPoll.run();
                        }
                    }
                }

                {
                    setDaemon(true);
                    this.u = linkedBlockingQueue;
                    this.v = map;
                    this.w = true;
                }
            };
            this.LIZLLL = r3;
            ThreadMethodProxy.start(r3);
        }
        this.LIZIZ.offer(runnableC1744890vOm);
        synchronized (this.LIZIZ) {
            this.LIZIZ.notify();
        }
    }
}
