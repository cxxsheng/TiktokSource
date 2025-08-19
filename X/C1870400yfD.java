package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870400yfD {
    public static final C1870400yfD LIZ = new C1870400yfD();
    public static final TransmitHandler LIZIZ;
    public static final LinkedBlockingQueue<RunnableC1869780yeD> LIZJ;
    public static volatile boolean LIZLLL;
    public static final Map<String, Integer> LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AtFrontOfQueueMainScheduler_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = new LinkedBlockingQueue<>();
        LJ = new LinkedHashMap();
    }

    public final void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (LIZLLL && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZ(source);
        }
    }

    public final void LIZ(String source) {
        RunnableC1869780yeD runnableC1869780yeDPoll = LIZJ.poll();
        int iIntValue = 0;
        if (runnableC1869780yeDPoll != null) {
            Intrinsics.checkNotNullParameter(source, "source");
            runnableC1869780yeDPoll.c = source;
            runnableC1869780yeDPoll.run();
            if (source.length() > 0) {
                try {
                    Map<String, Integer> map = LJ;
                    Integer num = (Integer) ((LinkedHashMap) map).get(source);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    map.put(source, Integer.valueOf(iIntValue + 1));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.h.AtFrontOfQueueMainScheduler", "recordTaskRunSource", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            LIZ(source);
            return;
        }
        LIZLLL = false;
    }

    public static void LIZJ(final RunnableC1869780yeD command, boolean z) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (z) {
            LIZIZ.post(new Runnable() { // from class: X.0yeI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC1869780yeD runnableC1869780yeD = command;
                    runnableC1869780yeD.getClass();
                    runnableC1869780yeD.c = "normal_in_queue";
                    runnableC1869780yeD.run();
                }
            });
            return;
        }
        LinkedBlockingQueue<RunnableC1869780yeD> linkedBlockingQueue = LIZJ;
        linkedBlockingQueue.offer(command);
        if (LIZLLL) {
            LIZIZ.post(new Runnable() { // from class: X.0yfB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1870400yfD.LIZ.LIZ("normal_in_queue");
                }
            });
        } else {
            if (linkedBlockingQueue.peek() == null) {
                return;
            }
            LIZLLL = true;
            AsyncStackHandler.postAtFrontOfQueue(LIZIZ, new Runnable() { // from class: X.0yfC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1870400yfD.LIZ.LIZ("at_head_of_queue");
                }
            });
        }
    }
}
