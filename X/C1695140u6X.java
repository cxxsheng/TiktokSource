package X;

import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0u6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695140u6X {
    public final Aweme LIZ;

    public final List<Pair<String, Boolean>> LIZ() {
        boolean zLJIIL;
        boolean zLJIIIZ;
        boolean zLJIIJ;
        boolean zLIZIZ;
        Aweme aweme = this.LIZ;
        boolean zLIZLLL = false;
        if (aweme != null) {
            zLJIIL = C1693080u3D.LJIIL(aweme);
        } else {
            zLJIIL = false;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to(FreeBox.TYPE, Boolean.TRUE);
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null) {
            zLJIIIZ = C1692490u2G.LIZIZ.LJIIIZ(aweme2);
        } else {
            zLJIIIZ = false;
        }
        pairArr[1] = TuplesKt.to("play_ahead", Boolean.valueOf(zLJIIIZ));
        Aweme aweme3 = this.LIZ;
        if (aweme3 != null) {
            zLJIIJ = C1691500u0f.LIZIZ.LJIIJ(aweme3);
        } else {
            zLJIIJ = false;
        }
        pairArr[2] = TuplesKt.to("vmember", Boolean.valueOf(zLJIIJ));
        Aweme aweme4 = this.LIZ;
        if (aweme4 != null) {
            zLIZIZ = C1695170u6a.LIZIZ(aweme4);
        } else {
            zLIZIZ = false;
        }
        pairArr[3] = TuplesKt.to("iaa", Boolean.valueOf(zLIZIZ));
        pairArr[4] = TuplesKt.to("new_iaa_insert", Boolean.valueOf(zLJIIL));
        Aweme aweme5 = this.LIZ;
        if (aweme5 != null) {
            zLIZLLL = C1693080u3D.LIZLLL(aweme5);
        }
        pairArr[5] = TuplesKt.to("iap", Boolean.valueOf(zLIZLLL));
        return CollectionsKt__CollectionsKt.listOf((Object[]) pairArr);
    }

    public C1695140u6X(Aweme aweme) {
        this.LIZ = aweme;
    }
}
