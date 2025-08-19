package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.0Vp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813630Vp8 extends C813610Vp6 {
    public CallbackRunnable _d_p;

    @Override // X.C813610Vp6
    public final void LJ() {
        QmiHandler.removeMessages2(this.u, 1);
    }

    @Override // X.C813610Vp6
    public final void LJI() {
        LJ();
        this.u.sendEmptyMessageDelayed(1, 2000L);
    }

    @Override // X.C813610Vp6, com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final /* bridge */ /* synthetic */ void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public C813630Vp8(BlockingQueue blockingQueue) {
        super(blockingQueue, "Account-DownloadDispatcher-Thread", "DownloadDispatcher");
    }

    @Override // X.C813610Vp6
    public final void LIZLLL(C0VRP c0vrp) {
        QmiHandler.removeMessages2(c0vrp.c, 1);
    }

    @Override // X.C813610Vp6, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        try {
            if (message.what == 1) {
                C813610Vp6.z.LIZLLL();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.DownloadDispatcher", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
