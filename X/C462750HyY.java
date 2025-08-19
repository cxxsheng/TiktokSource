package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.interfaces.IExecutor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.0HyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462750HyY {
    public static TransmitHandler LIZ;

    public static boolean LJ() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    public static Handler LIZLLL() {
        if (LIZ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ThreadUtils_getHandler_mMainHandler");
            LIZ = transmitHandler;
        }
        return LIZ;
    }

    public static void LJFF(Runnable runnable) {
        LIZLLL().post(runnable);
    }

    public static void LJI(Runnable runnable) {
        if (LJ()) {
            runnable.run();
        } else {
            LJFF(runnable);
        }
    }

    public static void LIZ(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            LIZIZ(runnable);
        } else {
            runnable.run();
        }
    }

    public static void LIZIZ(Runnable runnable) {
        Executor executor = (Executor) C455620Hn3.LIZ(IExecutor.class);
        if (executor != null) {
            try {
                executor.execute(runnable);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.ThreadUtils", "executeAsyncWithNewThread", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void LIZJ(Runnable runnable) {
        IExecutor iExecutor = (IExecutor) C455620Hn3.LIZ(IExecutor.class);
        if (iExecutor != null) {
            try {
                iExecutor.executeWithSingleThread(runnable);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.ThreadUtils", "executeWithSingleThread", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
