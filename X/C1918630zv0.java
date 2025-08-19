package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918630zv0 {

    @SerializedName("edit_mode")
    public Long LIZ;

    @SerializedName("long_press_edit")
    public Long LIZIZ;

    @SerializedName("hot_switch_type")
    public Integer LIZJ;

    @SerializedName("available_req_interval")
    public Long LIZLLL;

    @SerializedName("bottom_2tab_replaceable")
    public Long LJ;

    @SerializedName("bottom_2tab_replaceable_home_tabs")
    public List<String> LJFF;

    @SerializedName("recommend_sort_list")
    public List<C394101Yi> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918630zv0)) {
            return false;
        }
        C1918630zv0 c1918630zv0 = (C1918630zv0) obj;
        return Intrinsics.areEqual(this.LIZ, c1918630zv0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918630zv0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918630zv0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918630zv0.LIZLLL) && Intrinsics.areEqual(this.LJ, c1918630zv0.LJ) && Intrinsics.areEqual(this.LJFF, c1918630zv0.LJFF) && Intrinsics.areEqual(this.LJI, c1918630zv0.LJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<C394101Yi> list2 = this.LJI;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabConfig(editMode=");
        sb.append(this.LIZ);
        sb.append(", longpressEdit=");
        sb.append(this.LIZIZ);
        sb.append(", hotSwitchType=");
        sb.append(this.LIZJ);
        sb.append(", availableReqInterval=");
        sb.append(this.LIZLLL);
        sb.append(", bottom2TabReplaceable=");
        sb.append(this.LJ);
        sb.append(", bottom2TabReplaceableHomeTabs=");
        sb.append(this.LJFF);
        sb.append(", recommendSortList=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final Long LJFF() {
        return this.LIZIZ;
    }

    public final List<C394101Yi> LJI() {
        return this.LJI;
    }

    public C1918630zv0() {
        this(null, null, null, -1L, -1L, null, null);
    }

    public C1918630zv0(Long l, Long l2, Integer num, Long l3, Long l4, List<String> list, List<C394101Yi> list2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = list;
        this.LJI = list2;
    }
}
