package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.145u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202515145u {
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public String LJI;
    public final String LJII;
    public final Aweme LJIIIIZZ;
    public final String LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;

    public C202515145u(String relatedAwemeId, String authorSecUid, String filterAuthorAwemeId, String entranceAwemeId, int i, String relatedExtra, String scene, Aweme aweme, int i2) {
        entranceAwemeId = (i2 & 8) != 0 ? "" : entranceAwemeId;
        i = (i2 & 16) != 0 ? 0 : i;
        relatedExtra = (i2 & 64) != 0 ? "" : relatedExtra;
        scene = (i2 & 128) != 0 ? "" : scene;
        aweme = (i2 & 256) != 0 ? null : aweme;
        Intrinsics.checkNotNullParameter(relatedAwemeId, "relatedAwemeId");
        Intrinsics.checkNotNullParameter(authorSecUid, "authorSecUid");
        Intrinsics.checkNotNullParameter(filterAuthorAwemeId, "filterAuthorAwemeId");
        Intrinsics.checkNotNullParameter(entranceAwemeId, "entranceAwemeId");
        Intrinsics.checkNotNullParameter(relatedExtra, "relatedExtra");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = relatedAwemeId;
        this.LIZIZ = authorSecUid;
        this.LIZJ = filterAuthorAwemeId;
        this.LIZLLL = entranceAwemeId;
        this.LJ = i;
        this.LJFF = null;
        this.LJI = relatedExtra;
        this.LJII = scene;
        this.LJIIIIZZ = aweme;
        this.LJIIIZ = null;
        this.LJIIJ = 0;
    }
}
