package X;

import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Gw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435770Gw8 {
    public static Handler LIZ() {
        if (Build.VERSION.SDK_INT >= 28) {
            return C435780Gw9.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ConcurrencyHelpers_mainHandlerAsync");
        return transmitHandler;
    }
}
