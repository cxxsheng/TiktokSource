package X;

import O.O;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.network.dispatcher.IRequest;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.0Vp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813600Vp5 extends TransmitThread {
    public CallbackRunnable _d_p;
    public final BlockingQueue<IRequest> u;
    public final BlockingQueue<IRequest> v;
    public volatile boolean w;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() throws InterruptedException, SecurityException, IllegalArgumentException {
        C0VRP c0vrp;
        Process.setThreadPriority(10);
        while (true) {
            try {
                IRequest iRequestTake = this.u.take();
                if ((iRequestTake instanceof C0VRP) && (c0vrp = (C0VRP) iRequestTake) != null) {
                    String name = ThreadMethodProxy.currentThread().getName();
                    String str = c0vrp.e;
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.api14", "com_bytedance_sdk_account_network_dispatcher_ApiLocalDispatcher_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                        C0VYC.LIZJ("ApiLocalDispatcher", "run: ", th);
                    }
                    if (!c0vrp.b.get()) {
                        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(name)) {
                            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                            new StringBuilder();
                            ThreadMethodProxy.setName(threadCurrentThread, O.C("ApiLocalDispatcher-", str));
                        }
                        TTAccountInit.getConfig().isLocalTest();
                        if (c0vrp.f == IRequest.Priority.IMMEDIATE) {
                            ThreadPlus.submitRunnable(c0vrp);
                        } else {
                            QmiHandler.removeMessages2(c0vrp.c, 0);
                            c0vrp.c.sendEmptyMessageDelayed(0, 1000L);
                            this.v.add(c0vrp);
                        }
                        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(name)) {
                            ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), name);
                        }
                    }
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.n.dis7.api14", "com_bytedance_sdk_account_network_dispatcher_ApiLocalDispatcher_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                if (this.w) {
                    return;
                }
            }
        }
    }

    public C813600Vp5(BlockingQueue<IRequest> blockingQueue, BlockingQueue<IRequest> blockingQueue2) {
        super("ApiLocalDispatcher-Thread");
        this.u = blockingQueue;
        this.v = blockingQueue2;
    }
}
