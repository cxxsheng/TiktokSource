package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1Fju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319431Fju {
    public static volatile C2319431Fju LJI;
    public final TransmitHandler LIZ;
    public RunnableC2319451Fjw LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public InterfaceC1690550tz8 LJFF;

    public C2319431Fju() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentListenerHelper_<init>_mMainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = null;
    }
}
