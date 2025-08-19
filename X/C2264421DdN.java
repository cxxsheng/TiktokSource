package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264421DdN {
    public List<C1731730v3Y> LIZ;
    public List<Aweme> LIZIZ;
    public List<C1731730v3Y> LIZJ;
    public final boolean LIZLLL;
    public Set<Integer> LJ;
    public final IIMAwemeIdProvider.IMAwemeFrom LJFF;

    public C2264421DdN() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2264421DdN) {
            return CheckNpe.checkEqual(((C2264421DdN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IIMAwemeIdProvider$IMResponse:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2264421DdN(List imAwemesTotal, List awemeListCached, List imAwemeListUnCached, boolean z, Set unCachedPosSet) {
        IIMAwemeIdProvider.IMAwemeFrom from = IIMAwemeIdProvider.IMAwemeFrom.MESSAGE;
        Intrinsics.checkNotNullParameter(imAwemesTotal, "imAwemesTotal");
        Intrinsics.checkNotNullParameter(awemeListCached, "awemeListCached");
        Intrinsics.checkNotNullParameter(imAwemeListUnCached, "imAwemeListUnCached");
        Intrinsics.checkNotNullParameter(unCachedPosSet, "unCachedPosSet");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = imAwemesTotal;
        this.LIZIZ = awemeListCached;
        this.LIZJ = imAwemeListUnCached;
        this.LIZLLL = z;
        this.LJ = unCachedPosSet;
        this.LJFF = from;
    }
}
