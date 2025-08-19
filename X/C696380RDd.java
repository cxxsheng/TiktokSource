package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696380RDd {

    @SerializedName("record_sidebar_list")
    public final List<String> LIZ;

    @SerializedName("record_sidebar_section")
    public final Map<String, String> LIZIZ;

    @SerializedName("record_sidebar_reddot")
    public final List<String> LIZJ;

    @SerializedName("edit_sidebar_list")
    public final List<String> LIZLLL;

    @SerializedName("edit_sidebar_section")
    public final Map<String, String> LJ;

    @SerializedName("edit_sidebar_reddot")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C696380RDd)) {
            return false;
        }
        C696380RDd c696380RDd = (C696380RDd) obj;
        return Intrinsics.areEqual(this.LIZ, c696380RDd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c696380RDd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c696380RDd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c696380RDd.LIZLLL) && Intrinsics.areEqual(this.LJ, c696380RDd.LJ) && Intrinsics.areEqual(this.LJFF, c696380RDd.LJFF);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<String, String> map2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarSettingsList(recordList=");
        sb.append(this.LIZ);
        sb.append(", recordSection=");
        sb.append(this.LIZIZ);
        sb.append(", recordRedDot=");
        sb.append(this.LIZJ);
        sb.append(", editList=");
        sb.append(this.LIZLLL);
        sb.append(", editSection=");
        sb.append(this.LJ);
        sb.append(", editRedDot=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZIZ;
    }

    public C696380RDd() {
        this(null, null, null, null, null, null);
    }

    public C696380RDd(List<String> list, Map<String, String> map, List<String> list2, List<String> list3, Map<String, String> map2, List<String> list4) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = map2;
        this.LJFF = list4;
    }
}
