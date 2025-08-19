package X;

import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Gzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354821Gzt implements InterfaceC2354781Gzp {
    public final /* synthetic */ C2354801Gzr LIZ;

    @Override // X.InterfaceC2354781Gzp
    public final int LIZ() {
        return this.LIZ.r.LJ();
    }

    public C2354821Gzt(C2354801Gzr c2354801Gzr) {
        this.LIZ = c2354801Gzr;
    }

    @Override // X.InterfaceC2354781Gzp
    public final void LIZIZ(Surface surface) {
        if (surface.isValid()) {
            Surface surface2 = this.LIZ.s;
            if (surface2 != null) {
                surface2.release();
            }
            C2354801Gzr c2354801Gzr = this.LIZ;
            c2354801Gzr.s = surface;
            c2354801Gzr.f4951m = true;
            try {
                C2354801Gzr c2354801Gzr2 = this.LIZ;
                c2354801Gzr2.r.setSurface(c2354801Gzr2.s);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.AlphaVideoTextureView$5", "onSurfacePrepared", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ.r.resume();
        }
    }
}
