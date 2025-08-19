package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWK {
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final Long LJII;
    public final List<Long> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VWK)) {
            return false;
        }
        C0VWK c0vwk = (C0VWK) obj;
        return Intrinsics.areEqual(this.LIZ, c0vwk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vwk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vwk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vwk.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vwk.LJ) && Intrinsics.areEqual(this.LJFF, c0vwk.LJFF) && Intrinsics.areEqual(this.LJI, c0vwk.LJI) && Intrinsics.areEqual(this.LJII, c0vwk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0vwk.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Long> list = this.LJIIIIZZ;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginRecorderModel(currentShowCount=");
        sb.append(this.LIZ);
        sb.append(", lastShowTime=");
        sb.append(this.LIZIZ);
        sb.append(", periodCount=");
        sb.append(this.LIZJ);
        sb.append(", historicalShowCount=");
        sb.append(this.LIZLLL);
        sb.append(", currentFailCount=");
        sb.append(this.LJ);
        sb.append(", lastFailTime=");
        sb.append(this.LJFF);
        sb.append(", currentNoOperationCount=");
        sb.append(this.LJI);
        sb.append(", lastNoOperationTime=");
        sb.append(this.LJII);
        sb.append(", timeList=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VWK() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C0VWK(Integer num, Long l, Integer num2, Integer num3, Integer num4, Long l2, Integer num5, Long l3, List<Long> list) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = l2;
        this.LJI = num5;
        this.LJII = l3;
        this.LJIIIIZZ = list;
    }
}
