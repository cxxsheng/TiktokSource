package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693650u48 {
    public final C1693640u47 LIZ;
    public final long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public String LJFF;
    public Long LJI;
    public Long LJII;
    public Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1693650u48)) {
            return false;
        }
        C1693650u48 c1693650u48 = (C1693650u48) obj;
        return Intrinsics.areEqual(this.LIZ, c1693650u48.LIZ) && this.LIZIZ == c1693650u48.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1693650u48.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1693650u48.LIZLLL) && Intrinsics.areEqual(this.LJ, c1693650u48.LJ) && Intrinsics.areEqual(this.LJFF, c1693650u48.LJFF) && Intrinsics.areEqual(this.LJI, c1693650u48.LJI) && Intrinsics.areEqual(this.LJII, c1693650u48.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1693650u48.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Long l4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJIIIIZZ;
        return iHashCode7 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentPaySuccessParam(result=");
        sb.append(this.LIZ);
        sb.append(", eventArriveTs=");
        sb.append(this.LIZIZ);
        sb.append(", startLoadTs=");
        sb.append(this.LIZJ);
        sb.append(", startLoadMultiTs=");
        sb.append(this.LIZLLL);
        sb.append(", loadSuccessTs=");
        sb.append(this.LJ);
        sb.append(", loadType=");
        sb.append(this.LJFF);
        sb.append(", startPlayTs=");
        sb.append(this.LJI);
        sb.append(", leaveCardTs=");
        sb.append(this.LJII);
        sb.append(", cardShowTs=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1693650u48(C1693640u47 result, long j) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = j;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJ = -1L;
        this.LJFF = "";
        this.LJI = -1L;
        this.LJII = -1L;
        this.LJIIIIZZ = -1L;
    }
}
