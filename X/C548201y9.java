package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C548201y9 {
    public static TransmitHandler LIZ;
    public static final C548201y9 LIZIZ = new C548201y9();

    @JvmStatic
    public static final TransmitHandler LIZ() {
        TransmitHandler transmitHandler;
        synchronized (C548201y9.class) {
            LIZIZ.getClass();
            if (LIZ == null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "MainHandler_ensureLocked_sHandler");
                LIZ = transmitHandler2;
            }
            transmitHandler = LIZ;
            if (transmitHandler == null) {
                Intrinsics.throwNpe();
            }
        }
        return transmitHandler;
    }
}
