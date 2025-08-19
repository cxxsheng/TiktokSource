package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584280Mp5 {

    @SerializedName("preload_switch")
    public final Integer LIZ;

    @SerializedName("page_name")
    public final ArrayList<String> LIZIZ;

    @SerializedName("remain_num_of_use_cache")
    public final Integer LIZJ;

    @SerializedName("remain_num_of_first_use_cache")
    public final Integer LIZLLL;

    @SerializedName("wait_new_or_ues_old")
    public final Integer LJ;

    @SerializedName("fetch_on_first_screen")
    public final Integer LJFF;

    @SerializedName("load_more_only_by_manual")
    public final Integer LJI;

    @SerializedName("remove_unused_cache")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584280Mp5)) {
            return false;
        }
        C584280Mp5 c584280Mp5 = (C584280Mp5) obj;
        return Intrinsics.areEqual(this.LIZ, c584280Mp5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584280Mp5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584280Mp5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584280Mp5.LIZLLL) && Intrinsics.areEqual(this.LJ, c584280Mp5.LJ) && Intrinsics.areEqual(this.LJFF, c584280Mp5.LJFF) && Intrinsics.areEqual(this.LJI, c584280Mp5.LJI) && Intrinsics.areEqual(this.LJII, c584280Mp5.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJII;
        return iHashCode7 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GulPrefetchConfig(switch=");
        sb.append(this.LIZ);
        sb.append(", pageName=");
        sb.append(this.LIZIZ);
        sb.append(", remainNumOfUseCache=");
        sb.append(this.LIZJ);
        sb.append(", remainNumOfFirstUseCache=");
        sb.append(this.LIZLLL);
        sb.append(", waitStrategy=");
        sb.append(this.LJ);
        sb.append(", fetchOnFirstScreen=");
        sb.append(this.LJFF);
        sb.append(", loadMoreOnlyByManual=");
        sb.append(this.LJI);
        sb.append(", removeUnusedCache=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public C584280Mp5() {
        this(null, null, null, null, null, null, null, null);
    }

    public final boolean LIZ(String str) {
        ArrayList<String> arrayList;
        Integer num;
        if (str == null || (arrayList = this.LIZIZ) == null || !arrayList.contains(str) || (num = this.LJFF) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(String str) {
        ArrayList<String> arrayList;
        if (str == null || (arrayList = this.LIZIZ) == null || !arrayList.contains(str)) {
            return false;
        }
        return true;
    }

    public final Integer LJI(String str) {
        ArrayList<String> arrayList;
        if (str == null || (arrayList = this.LIZIZ) == null || !arrayList.contains(str)) {
            return null;
        }
        return this.LIZJ;
    }

    public final Integer LJII(String str) {
        ArrayList<String> arrayList;
        if (str == null || (arrayList = this.LIZIZ) == null || !arrayList.contains(str)) {
            return null;
        }
        return this.LIZLLL;
    }

    public C584280Mp5(Integer num, ArrayList<String> arrayList, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.LIZ = num;
        this.LIZIZ = arrayList;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = num7;
    }
}
