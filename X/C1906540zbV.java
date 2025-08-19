package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906540zbV {
    public transient Integer LIZ;
    public transient Integer LIZIZ;
    public transient List<C969520bEB> LIZJ;
    public final transient List<Long> LIZLLL;

    @SerializedName("url")
    public String LJ;

    @SerializedName("card_create_time")
    public long LJFF;

    @SerializedName("bind_card_time")
    public Long LJI;

    @SerializedName("bind_finish_time")
    public Long LJII;

    @SerializedName("last_size_change_time")
    public Long LJIIIIZZ;

    @SerializedName("duration_create_to_stable")
    public Long LJIIIZ;

    @SerializedName("duration_bind_to_stable")
    public Long LJIIJ;

    @SerializedName("duration_stable_to_fmp")
    public Long LJIIJJI;

    @SerializedName("duration_last_change_before_fmp")
    public Long LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1906540zbV)) {
            return false;
        }
        C1906540zbV c1906540zbV = (C1906540zbV) obj;
        return Intrinsics.areEqual(this.LIZ, c1906540zbV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1906540zbV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1906540zbV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1906540zbV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1906540zbV.LJ) && this.LJFF == c1906540zbV.LJFF && Intrinsics.areEqual(this.LJI, c1906540zbV.LJI) && Intrinsics.areEqual(this.LJII, c1906540zbV.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1906540zbV.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1906540zbV.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1906540zbV.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1906540zbV.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1906540zbV.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C969520bEB> list = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LJI;
        int iHashCode5 = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJIIL;
        return iHashCode10 + (l7 != null ? l7.hashCode() : 0);
    }

    public final String toString() {
        return "PoiCardSizeChangeInfo(measuredWidth=" + this.LIZ + ", measuredHeight=" + this.LIZIZ + ", leafViewGroups=" + this.LIZJ + ", changeTimeList=" + this.LIZLLL + ", url=" + this.LJ + ", cardCreateTime=" + this.LJFF + ", bindCardTime=" + this.LJI + ", bindFinishTime=" + this.LJII + ", lastSizeChangeTime=" + this.LJIIIIZZ + ", durationCreateToStable=" + this.LJIIIZ + ", durationBindToStable=" + this.LJIIJ + ", durationStableToFmp=" + this.LJIIJJI + ", durationLastChangeBeforeFmp=" + this.LJIIL + ')';
    }

    public final Long LIZ() {
        return this.LJI;
    }

    public final Long LIZIZ() {
        return this.LJII;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1906540zbV() {
        this(null, null, null, new ArrayList(), null, System.currentTimeMillis(), null, null, null, null, null, null, null);
    }

    public final void LJII(Long l) {
        this.LJII = l;
    }

    public final void LJIIIIZZ(Long l) {
        this.LJIIL = l;
    }

    public final void LJIIIZ(Long l) {
        this.LJIIJJI = l;
    }

    public final void LJFF(String str) {
        if (this.LJI == null) {
            this.LJI = Long.valueOf(System.currentTimeMillis());
            this.LJ = str;
        }
    }

    public final boolean LJI(Long l) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l2 = this.LJIIIIZZ;
        if (l2 != null && l != null && jCurrentTimeMillis - l2.longValue() >= 1000) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(int i, int i2, String nodeTag, List list) {
        boolean z;
        Integer num;
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Integer num2 = this.LIZ;
        if (num2 != null && num2.intValue() == i && (num = this.LIZIZ) != null && num.intValue() == i2 && list == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nodeTag: ");
        sb.append(nodeTag);
        sb.append(", size: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", leafViewGroups: ");
        if (list != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        this.LIZ = Integer.valueOf(i);
        this.LIZIZ = Integer.valueOf(i2);
        this.LIZJ = list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIIIZZ = Long.valueOf(jCurrentTimeMillis);
        this.LIZLLL.add(Long.valueOf(jCurrentTimeMillis));
        Long l = this.LJI;
        if (l != null) {
            this.LJIIJ = Long.valueOf(jCurrentTimeMillis - l.longValue());
        }
        this.LJIIIZ = Long.valueOf(jCurrentTimeMillis - this.LJFF);
    }

    public C1906540zbV(Integer num, Integer num2, List<C969520bEB> list, List<Long> changeTimeList, String str, long j, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        Intrinsics.checkNotNullParameter(changeTimeList, "changeTimeList");
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = changeTimeList;
        this.LJ = str;
        this.LJFF = j;
        this.LJI = l;
        this.LJII = l2;
        this.LJIIIIZZ = l3;
        this.LJIIIZ = l4;
        this.LJIIJ = l5;
        this.LJIIJJI = l6;
        this.LJIIL = l7;
    }
}
