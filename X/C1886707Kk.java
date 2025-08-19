package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886707Kk {
    public final long LIZ;
    public final List<Long> LIZIZ;
    public final long LIZJ;
    public final Long LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1886707Kk)) {
            return false;
        }
        C1886707Kk c1886707Kk = (C1886707Kk) obj;
        return this.LIZ == c1886707Kk.LIZ && Intrinsics.areEqual(this.LIZIZ, c1886707Kk.LIZIZ) && this.LIZJ == c1886707Kk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1886707Kk.LIZLLL) && this.LJ == c1886707Kk.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Long> list = this.LIZIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Long l = this.LIZLLL;
        return ((i2 + (l != null ? l.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchInfoWrapper(matchId=");
        sb.append(this.LIZ);
        sb.append(", eventId=");
        sb.append(this.LIZIZ);
        sb.append(", contentId=");
        sb.append(this.LIZJ);
        sb.append(", cameraId=");
        sb.append(this.LIZLLL);
        sb.append(", cameraType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1886707Kk(long j, List<Long> list, long j2, Long l, int i) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = j2;
        this.LIZLLL = l;
        this.LJ = i;
    }
}
