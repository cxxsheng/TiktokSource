package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVR {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final boolean LJIIJ;
    public final Map<String, Object> LJIIJJI;
    public final Integer LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BVR)) {
            return false;
        }
        C1BVR c1bvr = (C1BVR) obj;
        return Intrinsics.areEqual(this.LIZ, c1bvr.LIZ) && this.LIZIZ == c1bvr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1bvr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bvr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1bvr.LJ) && Intrinsics.areEqual(this.LJFF, c1bvr.LJFF) && Intrinsics.areEqual(this.LJI, c1bvr.LJI) && Intrinsics.areEqual(this.LJII, c1bvr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1bvr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1bvr.LJIIIZ) && this.LJIIJ == c1bvr.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1bvr.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1bvr.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode9 = (((iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num4 = this.LJIIL;
        return iHashCode10 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "LastBadgeData(componentId=" + this.LIZ + ", hasUsed=" + this.LIZIZ + ", badgeState=" + this.LIZJ + ", startTime=" + this.LIZLLL + ", degradeTime=" + this.LJ + ", hideTime=" + this.LJFF + ", dotType=" + this.LJI + ", dotNumber=" + this.LJII + ", dotText=" + this.LJIIIIZZ + ", downgradeType=" + this.LJIIIZ + ", isDowngradeFromPizza=" + this.LJIIJ + ", mobExtra=" + this.LJIIJJI + ", badgeBackgroundStyle=" + this.LJIIL + ')';
    }

    public /* synthetic */ C1BVR(String str, Integer num, Long l, Integer num2, String str2, String str3, Integer num3, Map map, Integer num4) {
        this(str, false, num, l, null, null, num2, str2, str3, num3, false, map, num4);
    }

    public C1BVR(String componentId, boolean z, Integer num, Long l, Long l2, Long l3, Integer num2, String str, String str2, Integer num3, boolean z2, Map<String, ? extends Object> map, Integer num4) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = componentId;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = l3;
        this.LJI = num2;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = num3;
        this.LJIIJ = z2;
        this.LJIIJJI = map;
        this.LJIIL = num4;
    }

    public static C1BVR LIZ(C1BVR c1bvr, String str, boolean z, Integer num, Long l, Long l2, Integer num2, String str2, String str3, Integer num3, boolean z2, Map map, Integer num4, int i) {
        Long l3;
        Integer num5 = num4;
        Map map2 = map;
        boolean z3 = z2;
        Integer num6 = num3;
        String str4 = str3;
        String str5 = str2;
        Integer num7 = num2;
        Long l4 = l2;
        Long l5 = l;
        Integer num8 = num;
        boolean z4 = z;
        String componentId = str;
        if ((i & 1) != 0) {
            componentId = c1bvr.LIZ;
        }
        if ((i & 2) != 0) {
            z4 = c1bvr.LIZIZ;
        }
        if ((i & 4) != 0) {
            num8 = c1bvr.LIZJ;
        }
        if ((i & 8) != 0) {
            l3 = c1bvr.LIZLLL;
        } else {
            l3 = null;
        }
        if ((i & 16) != 0) {
            l5 = c1bvr.LJ;
        }
        if ((i & 32) != 0) {
            l4 = c1bvr.LJFF;
        }
        if ((i & 64) != 0) {
            num7 = c1bvr.LJI;
        }
        if ((i & 128) != 0) {
            str5 = c1bvr.LJII;
        }
        if ((i & 256) != 0) {
            str4 = c1bvr.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            num6 = c1bvr.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z3 = c1bvr.LJIIJ;
        }
        if ((i & 2048) != 0) {
            map2 = c1bvr.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            num5 = c1bvr.LJIIL;
        }
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return new C1BVR(componentId, z4, num8, l3, l5, l4, num7, str5, str4, num6, z3, map2, num5);
    }
}
