package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IAQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAQ implements InterfaceC466540IBd {
    public final long LIZ;
    public InterfaceC466510IBa LIZIZ;
    public final TransmitHandler LIZJ;
    public final C466050I9g LIZLLL;

    public final void LIZIZ() {
        C466050I9g c466050I9g = this.LIZLLL;
        if (c466050I9g != null && !c466050I9g.LJJJI) {
            String strValueOf = String.valueOf(c466050I9g.LIZ);
            C466290IAe c466290IAe = C0IAF.LIZ;
            C466190I9u.LJI(strValueOf).LJIIJ.LIZJ(this);
            return;
        }
        C0IAF.LIZIZ.LJIIJ.LIZJ(this);
    }

    @Override // X.InterfaceC466540IBd
    public final void LIZ(final C466030I9e c466030I9e) {
        this.LIZJ.post(new Runnable() { // from class: X.0IB5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC466510IBa interfaceC466510IBa = this.b.LIZIZ;
                if (interfaceC466510IBa != null) {
                    interfaceC466510IBa.LIZ(c466030I9e);
                    this.b.LIZIZ();
                }
                this.b.LIZIZ = null;
            }
        });
    }

    public C0IAQ(long j, InterfaceC466510IBa interfaceC466510IBa, C466050I9g c466050I9g) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimeoutInstallListener_<init>_mHandler");
        this.LIZJ = transmitHandler;
        this.LIZ = j;
        this.LIZIZ = interfaceC466510IBa;
        this.LIZLLL = c466050I9g;
    }
}
