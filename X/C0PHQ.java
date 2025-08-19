package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHQ {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchPerformanceDegradation_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static boolean LIZIZ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (1 <= j && j < 3001) {
            TransmitHandler transmitHandler = LIZ;
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            transmitHandler.postDelayed(runnable, j);
            return true;
        }
        runnable.run();
        return false;
    }

    public static void LIZ(long j, Runnable runnable, String function) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(function, "function");
        int iHashCode = function.hashCode();
        if (iHashCode != 95467907) {
            if (iHashCode != 165093911) {
                if (iHashCode == 1790164628 && function.equals("delay_main_thread")) {
                    if (1 <= j && j < 3001) {
                        Thread.sleep(j);
                        runnable.run();
                        return;
                    } else {
                        runnable.run();
                        return;
                    }
                }
            } else if (function.equals("delay_without_remove")) {
                if (1 <= j && j < 3001) {
                    LIZ.postDelayed(runnable, j);
                    return;
                } else {
                    runnable.run();
                    return;
                }
            }
        } else if (function.equals("delay")) {
            LIZIZ(j, runnable);
            return;
        }
        runnable.run();
    }
}
