package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870460yfJ {
    public static final TransmitHandler LIZ;
    public static final LinkedBlockingQueue<Runnable> LIZIZ;
    public static volatile boolean LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AtFrontOfQueueMainScheduler_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = new LinkedBlockingQueue<>();
    }

    public static void LIZ() {
        Runnable runnablePoll = LIZIZ.poll();
        if (runnablePoll != null) {
            runnablePoll.run();
            LIZ();
        } else {
            LIZJ = false;
        }
    }

    public static void LIZIZ(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        LinkedBlockingQueue<Runnable> linkedBlockingQueue = LIZIZ;
        linkedBlockingQueue.offer(command);
        if (LIZJ) {
            LIZ.post(new Runnable() { // from class: X.0yfL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1870460yfJ.LIZ();
                }
            });
            return;
        }
        final Runnable runnablePoll = linkedBlockingQueue.poll();
        if (runnablePoll == null) {
            return;
        }
        LIZJ = true;
        AsyncStackHandler.postAtFrontOfQueue(LIZ, new Runnable() { // from class: X.0yfK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                runnablePoll.run();
                C1870460yfJ.LIZ();
            }
        });
    }
}
