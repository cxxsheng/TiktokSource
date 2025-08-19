package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.07jE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1984507jE {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExceptionsUtility_<clinit>_sHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sce.utlity.ExceptionsUtility", "invokeAndThrowExceptionToNextUILoop", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ.post(new Runnable() { // from class: X.07jF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }
}
