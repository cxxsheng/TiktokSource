package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699440uDT {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1699440uDT)) {
            return false;
        }
        C1699440uDT c1699440uDT = (C1699440uDT) obj;
        return Intrinsics.areEqual(this.LIZ, c1699440uDT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1699440uDT.LIZIZ) && this.LIZJ == c1699440uDT.LIZJ && this.LIZLLL == c1699440uDT.LIZLLL && Intrinsics.areEqual(this.LJ, c1699440uDT.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Map<String, String> map = this.LJ;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompilationListParam(eventType=");
        sb.append(this.LIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZIZ);
        sb.append(", latestWatchedEpisode=");
        sb.append(this.LIZJ);
        sb.append(", justWatchedEpisode=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1699440uDT(long j, long j2, String eventType, String previousPage, Map map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = eventType;
        this.LIZIZ = previousPage;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1699440uDT(String str, String str2, long j, long j2, Map map, int i) {
        Map map2 = map;
        long j3 = j2;
        long j4 = j;
        this((i & 4) != 0 ? 0L : j4, (i & 8) != 0 ? 0L : j3, str, (i & 2) != 0 ? "" : str2, (i & 16) != 0 ? null : map2);
    }
}
