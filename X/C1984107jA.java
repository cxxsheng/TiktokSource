package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.07jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1984107jA {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils$LazyHolder_<clinit>_sUiThreadHandler");
        LIZ = transmitHandler;
    }
}
