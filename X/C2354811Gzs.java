package X;

import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Gzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354811Gzs implements InterfaceC2354781Gzp {
    public final /* synthetic */ C2354791Gzq LIZ;

    @Override // X.InterfaceC2354781Gzp
    public final int LIZ() {
        return this.LIZ.f.LJ();
    }

    public C2354811Gzs(C2354791Gzq c2354791Gzq) {
        this.LIZ = c2354791Gzq;
    }

    @Override // X.InterfaceC2354781Gzp
    public final void LIZIZ(Surface surface) {
        if (surface.isValid()) {
            Surface surface2 = this.LIZ.g;
            if (surface2 != null) {
                surface2.release();
            }
            C2354791Gzq c2354791Gzq = this.LIZ;
            c2354791Gzq.g = surface;
            c2354791Gzq.a = true;
            try {
                C2354791Gzq c2354791Gzq2 = this.LIZ;
                c2354791Gzq2.f.setSurface(c2354791Gzq2.g);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.AlphaVideoSurfaceView$5", "onSurfacePrepared", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ.f.resume();
        }
    }
}
