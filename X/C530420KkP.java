package X;

import Y.AObjectS494S0100000_12;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0KkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530420KkP {
    public static boolean LIZ() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Runnable runnable) {
        AObjectS494S0100000_12 aObjectS494S0100000_12 = new AObjectS494S0100000_12(runnable, 9);
        TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
        ThreadExtensionKt.LIZLLL(0L, aObjectS494S0100000_12);
    }
}
