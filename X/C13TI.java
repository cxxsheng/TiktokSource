package X;

import com.ss.android.ugc.aweme.feed.panel.Operation;
import com.ss.android.ugc.aweme.feed.panel.OperationError;
import com.ss.android.ugc.aweme.feed.panel.SyncStatus;
import com.ss.android.ugc.aweme.feed.panel.VideoInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13TI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TI {
    public final String LIZ;
    public SyncStatus LIZIZ;
    public SyncStatus LIZJ;
    public int LIZLLL;
    public final List<String> LJ;
    public int LJFF;
    public final List<String> LJI;
    public int LJII;
    public final List<String> LJIIIIZZ;
    public final List<VideoInfo> LJIIIZ;
    public final List<Operation> LJIIJ;
    public final List<OperationError> LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;

    public C13TI(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = sceneId;
        SyncStatus syncStatus = SyncStatus.NONE;
        this.LIZIZ = syncStatus;
        this.LIZJ = syncStatus;
        this.LIZLLL = -1;
        this.LJ = new ArrayList();
        this.LJFF = -1;
        this.LJI = new ArrayList();
        this.LJII = -1;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = -1;
        this.LJIILIIL = -1L;
    }
}
