package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1922, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1922 {
    public Aweme LIZ;
    public boolean LJI;
    public long LJIIIIZZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJII = "";
    public String LJIIIZ = "";
    public Map<String, ? extends Object> LJIIJ = MapsKt__MapsKt.emptyMap();

    public final C215245195k LIZLLL() {
        return new C215245195k(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
    }

    public final void LIZ(Map adExtraData) {
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        this.LJIIJ = adExtraData;
    }

    public final void LIZIZ(String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LJII = anchorId;
    }

    public final void LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
