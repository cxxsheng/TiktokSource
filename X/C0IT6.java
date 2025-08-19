package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0IT6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IT6 {
    public static final C0IT6 LIZ = new C0IT6();
    public static volatile TransmitHandler LIZIZ;
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnimExecutor_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }
}
