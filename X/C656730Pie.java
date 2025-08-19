package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656730Pie {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C656730Pie)) {
            return false;
        }
        C656730Pie c656730Pie = (C656730Pie) obj;
        return Intrinsics.areEqual(this.LIZ, c656730Pie.LIZ) && this.LIZIZ == c656730Pie.LIZIZ && this.LIZJ == c656730Pie.LIZJ && Intrinsics.areEqual(this.LIZLLL, c656730Pie.LIZLLL) && Intrinsics.areEqual(this.LJ, c656730Pie.LJ) && Intrinsics.areEqual(this.LJFF, c656730Pie.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricDisplayRequest(url=");
        sb.append(this.LIZ);
        sb.append(", mId=");
        sb.append(this.LIZIZ);
        sb.append(", lyricType=");
        sb.append(this.LIZJ);
        sb.append(", lyricPath=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(", endTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C656730Pie(long j, int i, Long l, Long l2, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = l;
        this.LJFF = l2;
    }
}
