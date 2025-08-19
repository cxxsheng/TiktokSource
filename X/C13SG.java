package X;

import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;

/* renamed from: X.13SG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SG implements C13Z9 {
    @Override // X.C13Z9
    public final int LIZLLL() {
        return C01VX.LIZ().getSpeedInKBps();
    }

    @Override // X.C13Z9
    public final List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel) {
        return C13U1.LIZ().LIZ(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final int LJJJJL(SimVideoUrlModel simVideoUrlModel) {
        return (int) C13U1.LIZ().LJJJJL(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        return C13U1.LIZ().isCache(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final int LIZJ(SimVideoUrlModel simVideoUrlModel) {
        Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(simVideoUrlModel.getUri());
        if (sessionLIZJ != null) {
            return (int) ((sessionLIZJ.speed / 8.0f) / 1000.0f);
        }
        return -1;
    }

    @Override // X.C13Z9
    public final int LIZIZ(SimVideoUrlModel simVideoUrlModel) {
        if (C13U1.LIZ().isCache(simVideoUrlModel)) {
            return C13U1.LIZ().LJJLIIJ(simVideoUrlModel);
        }
        if (PreloadSessionManager.LIZIZ.LIZ(simVideoUrlModel.getSourceId()) == null) {
            return -2;
        }
        return -1;
    }

    @Override // X.C13Z9
    public final int LJ(SimVideoUrlModel simVideoUrlModel, int i) {
        PreloadSessionManager.PreloadSession preloadSessionLIZ = PreloadSessionManager.LIZIZ.LIZ(simVideoUrlModel.getSourceId());
        if (preloadSessionLIZ != null && i > 0) {
            return preloadSessionLIZ.speed;
        }
        return -1;
    }
}
