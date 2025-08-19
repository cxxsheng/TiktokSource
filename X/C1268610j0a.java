package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedTransferQueue;

/* renamed from: X.0j0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268610j0a {
    public final BlockingQueue<Runnable> LIZIZ = new LinkedTransferQueue();
    public final TransmitThread LIZ = new TransmitThread(new Runnable() { // from class: X.0j0Z
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    ((Runnable) ((LinkedTransferQueue) this.a.LIZIZ).take()).run();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.thr2.ThreadWithBlockingQueue$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }, "looper_monitor");

    public C1268610j0a() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        QmiHandler.setName2(new TransmitHandler(this, looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0j0b
            public final C1268610j0a r;

            {
                this.r = this;
            }

            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final boolean sendMessageAtTime(Message message, long j) {
                if (message.getCallback() != null) {
                    this.r.LIZ(message.getCallback());
                    return true;
                }
                return true;
            }
        }, "ThreadWithBlockingQueue_<init>_mHandler");
    }

    public final void LIZ(Runnable runnable) {
        ((LinkedTransferQueue) this.LIZIZ).offer(runnable);
    }
}
