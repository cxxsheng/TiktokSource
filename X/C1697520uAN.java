package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697520uAN {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1697520uAN)) {
            return false;
        }
        C1697520uAN c1697520uAN = (C1697520uAN) obj;
        return Intrinsics.areEqual(this.LIZ, c1697520uAN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1697520uAN.LIZIZ) && this.LIZJ == c1697520uAN.LIZJ && this.LIZLLL == c1697520uAN.LIZLLL && Intrinsics.areEqual(this.LJ, c1697520uAN.LJ) && Intrinsics.areEqual(this.LJFF, c1697520uAN.LJFF) && Intrinsics.areEqual(this.LJI, c1697520uAN.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJ;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJI;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("History(awemeId=");
        sb.append(this.LIZ);
        sb.append(", seriesId=");
        sb.append(this.LIZIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(", videoDuration=");
        sb.append(this.LIZLLL);
        sb.append(", seriesName=");
        sb.append(this.LJ);
        sb.append(", currentUserId=");
        sb.append(this.LJFF);
        sb.append(", watchedEpisode=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1697520uAN(long j, long j2, Long l, String awemeId, String seriesId, String str, String str2) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        this.LIZ = awemeId;
        this.LIZIZ = seriesId;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = l;
    }
}
