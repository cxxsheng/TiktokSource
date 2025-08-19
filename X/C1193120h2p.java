package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193120h2p {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final C901180ZGv LJIIL;
    public final boolean LJIILIIL;

    public C1193120h2p() {
        this(null, false, false, false, false, null, false, 16383);
    }

    public C1193120h2p(List observePathList, boolean z, boolean z2, boolean z3, boolean z4, C901180ZGv c901180ZGv, boolean z5, int i) {
        List<String> observeRefreshRequest;
        String triggerNodeType;
        boolean z6;
        observePathList = (i & 1) != 0 ? CollectionsKt__CollectionsJVMKt.listOf("/aweme/v2/search/multi/query/") : observePathList;
        if ((i & 2) != 0) {
            observeRefreshRequest = CollectionsKt__CollectionsJVMKt.listOf("");
        } else {
            observeRefreshRequest = null;
        }
        if ((i & 4) != 0) {
            triggerNodeType = "foldable_place_holder";
        } else {
            triggerNodeType = null;
        }
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? false : z3;
        z4 = (i & 512) != 0 ? false : z4;
        if ((i & 1024) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        c901180ZGv = (i & 4096) != 0 ? null : c901180ZGv;
        z5 = (i & 8192) != 0 ? false : z5;
        Intrinsics.checkNotNullParameter(observePathList, "observePathList");
        Intrinsics.checkNotNullParameter(observeRefreshRequest, "observeRefreshRequest");
        Intrinsics.checkNotNullParameter(triggerNodeType, "triggerNodeType");
        this.LIZ = observePathList;
        this.LIZIZ = observeRefreshRequest;
        this.LIZJ = triggerNodeType;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z4;
        this.LJIIJ = z6;
        this.LJIIJJI = false;
        this.LJIIL = c901180ZGv;
        this.LJIILIIL = z5;
    }
}
