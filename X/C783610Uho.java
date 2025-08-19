package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Uho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783610Uho {
    public static final C1637550sbe LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AndroidSchedulers$MainHolder_<clinit>");
        LIZ = new C1637550sbe(transmitHandler, false);
    }
}
