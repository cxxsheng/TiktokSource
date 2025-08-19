package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NG5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG5 {
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;
    public Long LJII;
    public int LJIIIIZZ;

    public C0NG5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NG5)) {
            return false;
        }
        C0NG5 c0ng5 = (C0NG5) obj;
        return Intrinsics.areEqual(this.LIZ, c0ng5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ng5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ng5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ng5.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ng5.LJ) && Intrinsics.areEqual(this.LJFF, c0ng5.LJFF) && Intrinsics.areEqual(this.LJI, c0ng5.LJI) && Intrinsics.areEqual(this.LJII, c0ng5.LJII) && this.LJIIIIZZ == c0ng5.LJIIIIZZ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJII;
        return ((iHashCode7 + (l8 != null ? l8.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageRecordData(onCreateStart=");
        sb.append(this.LIZ);
        sb.append(", onCreateEnd=");
        sb.append(this.LIZIZ);
        sb.append(", onCreateViewStart=");
        sb.append(this.LIZJ);
        sb.append(", onCreateViewEnd=");
        sb.append(this.LIZLLL);
        sb.append(", onViewCreatedStart=");
        sb.append(this.LJ);
        sb.append(", onViewCreatedEnd=");
        sb.append(this.LJFF);
        sb.append(", onResumeStart=");
        sb.append(this.LJI);
        sb.append(", onResumeEnd=");
        sb.append(this.LJII);
        sb.append(", flag=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        int i = this.LJIIIIZZ;
        if ((i & 2) != 0 && (i & 4) != 0 && (i & 8) != 0 && (i & 16) != 0) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C0NG5(int i) {
        this(null, null, null, null, null, null, null, null, 0);
    }

    public C0NG5(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, int i) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = l8;
        this.LJIIIIZZ = i;
    }
}
