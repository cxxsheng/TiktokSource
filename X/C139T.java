package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.139T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139T {
    public InterfaceC200058139h LIZ;
    public volatile boolean LIZIZ;
    public final TransmitHandler LIZJ;
    public final C200054139d<InterfaceC200055139e> LIZLLL;
    public final C139W LJ;
    public C139Z LJFF;
    public C139P LJI;
    public C962240b2R LJII;

    public C139T() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OHRService_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new C200054139d<>();
        this.LJ = new C139W();
    }
}
