package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1764, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1764 {
    public final TransmitHandler LIZ;
    public Runnable LIZIZ;
    public MessageQueue.IdleHandler LIZJ;

    public AnonymousClass1764() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedInitHandler_<init>_mainHandler");
        this.LIZ = transmitHandler;
    }

    public final void LIZ() {
        Looper looper;
        MessageQueue queue;
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(this.LIZ, runnable);
        }
        this.LIZIZ = null;
        MessageQueue.IdleHandler idleHandler = this.LIZJ;
        if (idleHandler != null && (looper = this.LIZ.getLooper()) != null && (queue = looper.getQueue()) != null) {
            queue.removeIdleHandler(idleHandler);
        }
        this.LIZJ = null;
    }

    public final void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        long jLIZLLL = AnonymousClass1700.LIZ.LIZLLL();
        if (jLIZLLL <= 0) {
            runnable.run();
            return;
        }
        Runnable runnable2 = this.LIZIZ;
        if (runnable2 != null) {
            QmiHandler.removeCallbacks2(this.LIZ, runnable2);
        }
        this.LIZ.postDelayed(runnable, jLIZLLL);
        this.LIZIZ = runnable;
    }

    public final void LIZJ(MessageQueue.IdleHandler runnable) {
        MessageQueue queue;
        Looper looper;
        MessageQueue queue2;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        anonymousClass1700.getClass();
        if (((Boolean) AnonymousClass1700.LJIJJ.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[18])).booleanValue()) {
            MessageQueue.IdleHandler idleHandler = this.LIZJ;
            if (idleHandler != null && (looper = this.LIZ.getLooper()) != null && (queue2 = looper.getQueue()) != null) {
                queue2.removeIdleHandler(idleHandler);
            }
            Looper looper2 = this.LIZ.getLooper();
            if (looper2 != null && (queue = looper2.getQueue()) != null) {
                queue.addIdleHandler(runnable);
            }
            this.LIZJ = runnable;
            return;
        }
        runnable.queueIdle();
    }
}
