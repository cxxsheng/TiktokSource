package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0xJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818250xJ6 {
    public final TransmitHandler LIZ;
    public final RunnableC1818380xJJ LIZIZ;
    public final long LIZJ;
    public final RunnableC1818370xJI LIZLLL;

    public C1818250xJ6() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OptRoomLauncher_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = RunnableC1818380xJJ.a;
        this.LIZJ = 60000L;
        this.LIZLLL = RunnableC1818370xJI.a;
    }
}
