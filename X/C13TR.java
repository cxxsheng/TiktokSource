package X;

import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13TR, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13TR implements C13TT {
    public C20042513Nk LIZ;
    public final /* synthetic */ SimVideoUrlModel LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ C20061513Us LIZLLL;

    public final String[] LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = this.LIZLLL.z.LJ.createVideoUrlProcessor().LIZLLL(this.LIZIZ, Config.getInstance().getPlayerType());
        }
        C20042513Nk c20042513Nk = this.LIZ;
        if (c20042513Nk != null) {
            return c20042513Nk.LIZ;
        }
        return null;
    }

    public final int LIZ() {
        if (this.LIZ == null) {
            LIZIZ();
        }
        long size = this.LIZJ;
        if (this.LIZ != null) {
            int iPlayerAbPreloadSizeOffsetThresholdExp = this.LIZLLL.z.LJ.getExperiment().PlayerAbPreloadSizeOffsetThresholdExp();
            C13NO c13no = this.LIZ.LIZLLL;
            if (c13no != null) {
                if (c13no.getSize() > this.LIZJ && this.LIZ.LIZLLL.getSize() - this.LIZJ <= iPlayerAbPreloadSizeOffsetThresholdExp) {
                    size = this.LIZ.LIZLLL.getSize();
                }
            } else if (this.LIZIZ.getSize() > this.LIZJ && this.LIZIZ.getSize() - this.LIZJ <= iPlayerAbPreloadSizeOffsetThresholdExp) {
                size = this.LIZIZ.getSize();
            }
        }
        if (size > 2147483647L) {
            size = 2147483647L;
        }
        return (int) size;
    }

    public C13TR(C20061513Us c20061513Us, SimVideoUrlModel simVideoUrlModel, long j) {
        this.LIZLLL = c20061513Us;
        this.LIZIZ = simVideoUrlModel;
        this.LIZJ = j;
    }
}
