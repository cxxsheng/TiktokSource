package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.logger.LoggerManager;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;

/* renamed from: X.1DvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275581DvN {
    public final TransmitHandler LIZ;
    public final LinkedList<AbstractRunnableC2276191DwM> LIZIZ;
    public boolean LIZJ;
    public final RunnableC2275831Dvm LIZLLL;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Dvm] */
    public C2275581DvN() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NavigationMessageQueue_<init>_mHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new LinkedList<>();
        this.LIZJ = false;
        this.LIZLLL = new Runnable() { // from class: X.1Dvm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractRunnableC2276191DwM abstractRunnableC2276191DwMPoll = this.a.LIZIZ.poll();
                if (abstractRunnableC2276191DwMPoll == null) {
                    LoggerManager.getInstance().LIZ("NavigationMessageQueue", "empty return");
                    return;
                }
                LoggerManager loggerManager = LoggerManager.getInstance();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("run loop task ");
                sb.append(abstractRunnableC2276191DwMPoll.toString());
                loggerManager.LIZ("NavigationMessageQueue", StringBuilderCache.release(sb));
                abstractRunnableC2276191DwMPoll.run();
            }
        };
    }

    public final void LIZ(AbstractRunnableC2276191DwM abstractRunnableC2276191DwM) {
        this.LIZIZ.add(0, abstractRunnableC2276191DwM);
        this.LIZ.post(this.LIZLLL);
    }

    public final void LIZIZ(Runnable runnable) {
        C20342614c1.LIZ();
        if (!this.LIZJ) {
            this.LIZJ = true;
            while (true) {
                try {
                    AbstractRunnableC2276191DwM abstractRunnableC2276191DwMPoll = this.LIZIZ.poll();
                    if (abstractRunnableC2276191DwMPoll != null) {
                        LoggerManager loggerManager = LoggerManager.getInstance();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("postSync run loop previous task ");
                        sb.append(abstractRunnableC2276191DwMPoll.toString());
                        loggerManager.LIZ("NavigationMessageQueue", StringBuilderCache.release(sb));
                        abstractRunnableC2276191DwMPoll.run();
                    } else {
                        QmiHandler.removeCallbacks2(this.LIZ, this.LIZLLL);
                        LoggerManager loggerManager2 = LoggerManager.getInstance();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("run loop current task ");
                        sb2.append(runnable.toString());
                        loggerManager2.LIZ("NavigationMessageQueue", StringBuilderCache.release(sb2));
                        runnable.run();
                        return;
                    }
                } finally {
                    this.LIZJ = false;
                }
            }
        } else {
            throw new SceneInternalException("Can't postSync");
        }
    }
}
