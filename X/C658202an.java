package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.02an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C658202an {
    public static TransmitHandler LIZ() {
        if (Looper.myLooper() == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CalleeHandler_create_handler");
            return transmitHandler;
        }
        TransmitHandler transmitHandler2 = new TransmitHandler();
        QmiHandler.setName2(transmitHandler2, "CalleeHandler_create_handler");
        return transmitHandler2;
    }
}
