package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0H1G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H1G {
    public final Set<C0H1A> LIZ = new HashSet();
    public final TransmitHandler LIZIZ;
    public final C435880GwJ LIZJ;
    public final C0H1J LIZLLL;
    public C0H12 LJ;
    public boolean LJFF;
    public int LJI;
    public final long LJII;
    public final int LJIIIIZZ;

    public final void LIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        C435880GwJ c435880GwJ = this.LIZJ;
        c435880GwJ.LIZ.execute(new C0H1H(this));
    }

    public C0H1G(C435880GwJ c435880GwJ, C0H1J c0h1j, long j, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveSettingsApi_<init>_uiHandler");
        this.LIZIZ = transmitHandler;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = 0;
        this.LJII = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIIIZZ = 5;
        this.LIZJ = c435880GwJ;
        this.LIZLLL = c0h1j;
        this.LJII = j;
        this.LJIIIIZZ = i;
    }
}
