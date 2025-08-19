package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357950Dtu {
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;

    public C357950Dtu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C357950Dtu)) {
            return false;
        }
        C357950Dtu c357950Dtu = (C357950Dtu) obj;
        return Intrinsics.areEqual(this.LIZ, c357950Dtu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c357950Dtu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c357950Dtu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c357950Dtu.LIZLLL) && Intrinsics.areEqual(this.LJ, c357950Dtu.LJ) && Intrinsics.areEqual(this.LJFF, c357950Dtu.LJFF) && Intrinsics.areEqual(this.LJI, c357950Dtu.LJI) && Intrinsics.areEqual(this.LJII, c357950Dtu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c357950Dtu.LJIIIIZZ);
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
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIIIIZZ;
        return iHashCode8 + (l9 != null ? l9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlowTimestamp(starterStart=");
        sb.append(this.LIZ);
        sb.append(", queryFetchStart=");
        sb.append(this.LIZIZ);
        sb.append(", queryFetchEnd=");
        sb.append(this.LIZJ);
        sb.append(", containerStart=");
        sb.append(this.LIZLLL);
        sb.append(", buildRequestStart=");
        sb.append(this.LJ);
        sb.append(", buildRequestEnd=");
        sb.append(this.LJFF);
        sb.append(", protocolDispatchEnd=");
        sb.append(this.LJI);
        sb.append(", pageDidMount=");
        sb.append(this.LJII);
        sb.append(", renderFinished=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C357950Dtu(int i) {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C357950Dtu(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = l8;
        this.LJIIIIZZ = l9;
    }

    public static C357950Dtu LIZ(C357950Dtu c357950Dtu, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, int i) {
        Long l10 = l9;
        Long l11 = l8;
        Long l12 = l7;
        Long l13 = l6;
        Long l14 = l5;
        Long l15 = l4;
        Long l16 = l3;
        Long l17 = l2;
        Long l18 = l;
        if ((i & 1) != 0) {
            l18 = c357950Dtu.LIZ;
        }
        if ((i & 2) != 0) {
            l17 = c357950Dtu.LIZIZ;
        }
        if ((i & 4) != 0) {
            l16 = c357950Dtu.LIZJ;
        }
        if ((i & 8) != 0) {
            l15 = c357950Dtu.LIZLLL;
        }
        if ((i & 16) != 0) {
            l14 = c357950Dtu.LJ;
        }
        if ((i & 32) != 0) {
            l13 = c357950Dtu.LJFF;
        }
        if ((i & 64) != 0) {
            l12 = c357950Dtu.LJI;
        }
        if ((i & 128) != 0) {
            l11 = c357950Dtu.LJII;
        }
        if ((i & 256) != 0) {
            l10 = c357950Dtu.LJIIIIZZ;
        }
        return new C357950Dtu(l18, l17, l16, l15, l14, l13, l12, l11, l10);
    }
}
