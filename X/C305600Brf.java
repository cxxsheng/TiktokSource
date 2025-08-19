package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Brf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305600Brf {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadHandlerUtils_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(Runnable runnable, long j) {
        LIZ.postDelayed(runnable, Math.max(j, 0L));
    }
}
