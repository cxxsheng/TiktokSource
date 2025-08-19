package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777280UUh {

    @SerializedName("data_type")
    public final Integer LIZ;

    @SerializedName("exp_value")
    public final Integer LIZIZ;

    @SerializedName("is_rendered")
    public final Boolean LIZJ;

    @SerializedName("trace_info")
    public final Object LIZLLL;

    @SerializedName("bottom_tabs")
    public final List<String> LJ;

    @SerializedName("top_tabs")
    public final C777290UUi LJFF;

    @SerializedName("side_tabs")
    public final List<String> LJI;

    @SerializedName("xtab_tabs")
    public final List<String> LJII;

    @SerializedName("xtab_show")
    public final String LJIIIIZZ;

    @SerializedName("rec_subtabs")
    public final List<String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777280UUh)) {
            return false;
        }
        C777280UUh c777280UUh = (C777280UUh) obj;
        return Intrinsics.areEqual(this.LIZ, c777280UUh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777280UUh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777280UUh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777280UUh.LIZLLL) && Intrinsics.areEqual(this.LJ, c777280UUh.LJ) && Intrinsics.areEqual(this.LJFF, c777280UUh.LJFF) && Intrinsics.areEqual(this.LJI, c777280UUh.LJI) && Intrinsics.areEqual(this.LJII, c777280UUh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c777280UUh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c777280UUh.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Object obj = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C777290UUi c777290UUi = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c777290UUi == null ? 0 : c777290UUi.hashCode())) * 31;
        List<String> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list4 = this.LJIIIZ;
        return iHashCode9 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportBody(data_type=");
        sb.append(this.LIZ);
        sb.append(", exp_value=");
        sb.append(this.LIZIZ);
        sb.append(", is_rendered=");
        sb.append(this.LIZJ);
        sb.append(", trace_info=");
        sb.append(this.LIZLLL);
        sb.append(", bottom_tabs=");
        sb.append(this.LJ);
        sb.append(", top_tabs=");
        sb.append(this.LJFF);
        sb.append(", side_tabs=");
        sb.append(this.LJI);
        sb.append(", xtab_tabs=");
        sb.append(this.LJII);
        sb.append(", xtab_show=");
        sb.append(this.LJIIIIZZ);
        sb.append(", rec_subtabs=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777280UUh() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C777280UUh(Integer num, Integer num2, Boolean bool, Object obj, List<String> list, C777290UUi c777290UUi, List<String> list2, List<String> list3, String str, List<String> list4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = bool;
        this.LIZLLL = obj;
        this.LJ = list;
        this.LJFF = c777290UUi;
        this.LJI = list2;
        this.LJII = list3;
        this.LJIIIIZZ = str;
        this.LJIIIZ = list4;
    }
}
