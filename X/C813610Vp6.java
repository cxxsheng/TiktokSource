package X;

import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0Vp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C813610Vp6 extends TransmitThread implements WeakHandler.IHandler {
    public CallbackRunnable _d_p;
    public final WeakHandler u;
    public final BlockingQueue<IRequest> v;
    public volatile boolean w;
    public volatile boolean x;
    public final String y;
    public static final C813620Vp7 z = C813620Vp7.LIZ();
    public static final AtomicInteger A = new AtomicInteger();

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJFF();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public void LJ() {
        QmiHandler.removeMessages2(this.u, 0);
    }

    public void LJI() {
        LJ();
        this.u.sendEmptyMessageDelayed(0, 2000L);
    }

    public final void LJFF() throws InterruptedException, SecurityException, IllegalArgumentException {
        String str;
        Process.setThreadPriority(10);
        while (true) {
            try {
                IRequest iRequestTake = this.v.take();
                LJ();
                if (iRequestTake != null && (iRequestTake instanceof C0VRP)) {
                    C0VRP c0vrp = (C0VRP) iRequestTake;
                    String str2 = null;
                    try {
                        this.x = true;
                        LIZLLL(c0vrp);
                    } catch (Throwable th) {
                        th = th;
                        str = null;
                    }
                    if (c0vrp.b.get()) {
                        this.x = false;
                    } else {
                        String name = ThreadMethodProxy.currentThread().getName();
                        try {
                            str2 = c0vrp.e;
                            if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(name)) {
                                ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), str2);
                            }
                            C0VYC.LIZ(this.y, "thread (inc) count: " + A.incrementAndGet());
                            c0vrp.run();
                            LJI();
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                            str2 = name;
                            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.api9", "prleapith", "java/lang/Throwable", ProfileManager.VERSION);
                            C0VYC.LIZJ(this.y, "processLegacyApiThread: ", th);
                            name = str2;
                            str2 = str;
                            this.x = false;
                            if (!StringUtils.isEmpty(str2)) {
                                ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), name);
                            }
                            C0VYC.LIZ(this.y, "thread (dec) count: " + A.decrementAndGet());
                        }
                        this.x = false;
                        if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(name)) {
                            ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), name);
                        }
                        C0VYC.LIZ(this.y, "thread (dec) count: " + A.decrementAndGet());
                    }
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.n.dis7.api9", "com_bytedance_sdk_account_network_dispatcher_ApiDispatcher_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                if (this.w) {
                    return;
                }
            }
        }
    }

    public void LIZLLL(C0VRP c0vrp) {
        QmiHandler.removeMessages2(c0vrp.c, 0);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        try {
            if (message.what == 0) {
                z.LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.api9", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C813610Vp6(BlockingQueue<IRequest> blockingQueue, String str, String str2) {
        super(TextUtils.isEmpty(str) ? "ApiDispatcher-Thread" : str);
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ApiDispatcher_<init>_mHandler");
        this.u = weakHandler;
        this.w = false;
        this.x = false;
        this.y = "ApiDispatcher";
        this.v = blockingQueue;
        this.y = str2;
    }
}
