package X;

import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13SF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SF implements C13Z9 {
    @Override // X.C13Z9
    public final int LIZLLL() {
        return C01VX.LIZ().getSpeedInKBps();
    }

    @Override // X.C13Z9
    public final List<C20117813gr> LIZ(SimVideoUrlModel simVideoUrlModel) {
        return C13J7.LIZ().LIZ(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final int LJJJJL(SimVideoUrlModel simVideoUrlModel) {
        return (int) C13J7.LIZ().LJJJJL(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        return C13J7.LIZ().isCache(simVideoUrlModel);
    }

    @Override // X.C13Z9
    public final int LIZJ(SimVideoUrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Session sessionLIZJ = SessionManager.LJJIIZ.LIZJ(urlModel.getUri());
        if (sessionLIZJ != null) {
            return (int) ((sessionLIZJ.speed / 8) / 1000);
        }
        return -1;
    }

    @Override // X.C13Z9
    public final int LIZIZ(SimVideoUrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        if (C13J7.LIZ().isCache(urlModel)) {
            return C13J7.LIZ().LJJLIIJ(urlModel);
        }
        if (PreloadSessionManager.LIZIZ.LIZ(urlModel.getSourceId()) == null) {
            return -2;
        }
        return -1;
    }

    @Override // X.C13Z9
    public final int LJ(SimVideoUrlModel urlModel, int i) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        PreloadSessionManager.PreloadSession preloadSessionLIZ = PreloadSessionManager.LIZIZ.LIZ(urlModel.getSourceId());
        if (preloadSessionLIZ != null && i > 0) {
            return preloadSessionLIZ.speed;
        }
        return -1;
    }
}
