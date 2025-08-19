package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0KfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527320KfP {
    public static TransmitHandler LIZ;

    public static Handler LIZ() {
        if (LIZ == null) {
            synchronized (C527320KfP.class) {
                if (LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GlobalHandler_getMainHandler_sMainHandler");
                    LIZ = transmitHandler;
                }
            }
        }
        return LIZ;
    }
}
