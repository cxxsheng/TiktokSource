package X;

import Y.AObjectS12S0100001_17;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;

/* renamed from: X.0SXM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SXM implements InterfaceC727150SXm {
    public final /* synthetic */ C0SXL LIZ;

    public C0SXM(C0SXL c0sxl) {
        this.LIZ = c0sxl;
    }

    public final void LIZ(float f) {
        C0S1H c0s1h = this.LIZ.LIZIZ;
        if (c0s1h != null) {
            c0s1h.LLJILLL(f / 720.0f);
            this.LIZ.LJFF = f;
        }
        CreativeMonitorExperiment.LJII("select_brush_style", new AObjectS12S0100001_17(this, f, 6));
    }
}
