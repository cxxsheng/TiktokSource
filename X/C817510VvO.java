package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0VvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817510VvO {
    public boolean LIZ;
    public boolean LIZIZ;
    public RunnableC817520VvP LIZJ;
    public final TransmitHandler LIZLLL;
    public long LJ;

    public C817510VvO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayletFeedBindDelayController_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = 1000L;
    }
}
