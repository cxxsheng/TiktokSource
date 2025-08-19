package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024850cfQ {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;

    public C1024850cfQ() {
        this(null, null, false, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public C1024850cfQ(String showAid, String showUid, boolean z, List list, List list2, String hideAid, String hideSource, int i) {
        showAid = (i & 1) != 0 ? "" : showAid;
        showUid = (i & 2) != 0 ? "" : showUid;
        list = (i & 4) != 0 ? null : list;
        list2 = (i & 8) != 0 ? null : list2;
        hideAid = (i & 16) != 0 ? "" : hideAid;
        hideSource = (i & 32) != 0 ? "" : hideSource;
        z = (i & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(showAid, "showAid");
        Intrinsics.checkNotNullParameter(showUid, "showUid");
        Intrinsics.checkNotNullParameter(hideAid, "hideAid");
        Intrinsics.checkNotNullParameter(hideSource, "hideSource");
        this.LIZ = showAid;
        this.LIZIZ = showUid;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = hideAid;
        this.LJFF = hideSource;
        this.LJI = z;
    }
}
