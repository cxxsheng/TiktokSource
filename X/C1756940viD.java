package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0viD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1756940viD {
    public static final TransmitHandler LIZ;
    public static final RunnableC1756950viE LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveAnimDelayOptSwitch_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = RunnableC1756950viE.a;
    }
}
