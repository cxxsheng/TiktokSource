package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036740cyb {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036740cyb)) {
            return false;
        }
        C1036740cyb c1036740cyb = (C1036740cyb) obj;
        return Intrinsics.areEqual(this.LIZ, c1036740cyb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1036740cyb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1036740cyb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1036740cyb.LIZLLL) && this.LJ == c1036740cyb.LJ && Intrinsics.areEqual(this.LJFF, c1036740cyb.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.LJFF;
        return i + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLiveMobParam(liveLoadResult=");
        sb.append(this.LIZ);
        sb.append(", liveLoadErrorCode=");
        sb.append(this.LIZIZ);
        sb.append(", liveVideoDuration=");
        sb.append(this.LIZJ);
        sb.append(", liveSize=");
        sb.append(this.LIZLLL);
        sb.append(", liveLoadDuration=");
        sb.append(this.LJ);
        sb.append(", liveFinished=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1036740cyb(String str, Integer num, String str2, String str3, long j, String str4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = str4;
    }
}
