package X;

import Y.ARunnableS355S0100000_19;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uhk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783570Uhk {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KmpToastUtil_androidKt_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static final void LIZ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ.post(new ARunnableS355S0100000_19(action, 24));
    }
}
