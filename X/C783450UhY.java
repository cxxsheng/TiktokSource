package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0UhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783450UhY {
    public static final C783450UhY LIZ = new C783450UhY();
    public static volatile TransmitHandler LIZIZ;
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AtomicTaskExecutor_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }
}
