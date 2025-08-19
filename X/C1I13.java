package X;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I13, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I13 {
    public static final TransmitHandler LIZ;
    public static final C1I14 LIZIZ;
    public static final LinkedList<AbstractRunnableC344010DTw> LIZJ;
    public static boolean LIZLLL;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1I14] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECIdleTaskManager_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new MessageQueue.IdleHandler() { // from class: X.1I14
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                TransmitHandler transmitHandler2 = C1I13.LIZ;
                AbstractRunnableC344010DTw abstractRunnableC344010DTwPoll = C1I13.LIZJ.poll();
                if (abstractRunnableC344010DTwPoll == null) {
                    Looper.myQueue().removeIdleHandler(C1I13.LIZIZ);
                    C1I13.LIZLLL = false;
                    return true;
                }
                SystemClock.uptimeMillis();
                abstractRunnableC344010DTwPoll.run();
                return true;
            }
        };
        LIZJ = new LinkedList<>();
    }

    @JvmStatic
    public static final void LIZ(final AbstractRunnableC344010DTw task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZ.post(new Runnable() { // from class: X.1I15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler = C1I13.LIZ;
                if (!C1I13.LIZLLL) {
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    C1I14 c1i14 = C1I13.LIZIZ;
                    messageQueueMyQueue.removeIdleHandler(c1i14);
                    Looper.myQueue().addIdleHandler(c1i14);
                    C1I13.LIZLLL = true;
                }
                C1I13.LIZJ.offer(task);
            }
        });
    }
}
