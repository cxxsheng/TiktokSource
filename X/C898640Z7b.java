package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898640Z7b {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898640Z7b)) {
            return false;
        }
        C898640Z7b c898640Z7b = (C898640Z7b) obj;
        return this.LIZ == c898640Z7b.LIZ && this.LIZIZ == c898640Z7b.LIZIZ && Intrinsics.areEqual(this.LIZJ, c898640Z7b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c898640Z7b.LIZLLL) && Intrinsics.areEqual(this.LJ, c898640Z7b.LJ) && Intrinsics.areEqual(this.LJFF, c898640Z7b.LJFF) && Intrinsics.areEqual(this.LJI, c898640Z7b.LJI);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParallelRefreshInfo(rank=");
        sb.append(this.LIZ);
        sb.append(", isParallelRefresh=");
        sb.append(this.LIZIZ);
        sb.append(", cardTypeName=");
        sb.append(this.LIZJ);
        sb.append(", isDoubleColumn=");
        sb.append(this.LIZLLL);
        sb.append(", bindTime=");
        sb.append(this.LJ);
        sb.append(", costTime=");
        sb.append(this.LJFF);
        sb.append(", message=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C898640Z7b(int i, String str, Integer num, String str2) {
        this(i, false, str, num, -1L, -1L, str2);
    }

    public C898640Z7b(int i, boolean z, String str, Integer num, Long l, Long l2, String str2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = str2;
    }
}
