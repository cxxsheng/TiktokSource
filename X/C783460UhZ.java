package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;

/* renamed from: X.0UhZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783460UhZ {
    public static final TransmitHandler LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerCallbackKt_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = ThreadUtil.LIZ();
    }
}
