package com.bytedance.als;

import X.C2269431DlS;
import Y.ARunnableS385S0100000_49;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ThreadUtility {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtility_<clinit>_sHandler");
        LIZ = transmitHandler;
    }

    public static boolean LIZIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static void LIZ() {
        if (LIZIZ()) {
            return;
        }
        IncorrectThreadException incorrectThreadException = new IncorrectThreadException("This method must call on main thread");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadUtility checkUIThread error ");
        sb.append(Log.getStackTraceString(incorrectThreadException));
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2269431DlS.LIZ.e(msg);
        AsyncStackHandler.postAtFrontOfQueue(LIZ, new ARunnableS385S0100000_49(incorrectThreadException, 3));
        throw incorrectThreadException;
    }

    public static class IncorrectThreadException extends RuntimeException {
        public IncorrectThreadException(String str) {
            super(str);
        }
    }
}
