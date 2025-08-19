package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18QL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QL {

    @SerializedName("page_name")
    public final String LIZ;

    @SerializedName("need_cache")
    public final boolean LIZIZ;

    @SerializedName("last_page_name")
    public final List<String> LIZJ;

    @SerializedName("extras_names")
    public final List<String> LIZLLL;

    @SerializedName("extras_list")
    public final List<String> LJ;

    @SerializedName("data_list")
    public final List<String> LJFF;

    @SerializedName("suffix")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18QL)) {
            return false;
        }
        C18QL c18ql = (C18QL) obj;
        return Intrinsics.areEqual(this.LIZ, c18ql.LIZ) && this.LIZIZ == c18ql.LIZIZ && Intrinsics.areEqual(this.LIZJ, c18ql.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18ql.LIZLLL) && Intrinsics.areEqual(this.LJ, c18ql.LJ) && Intrinsics.areEqual(this.LJFF, c18ql.LJFF) && Intrinsics.areEqual(this.LJI, c18ql.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialPageItem(pageName=");
        sb.append(this.LIZ);
        sb.append(", needCache=");
        sb.append(this.LIZIZ);
        sb.append(", lastPageNames=");
        sb.append(this.LIZJ);
        sb.append(", extrasNames=");
        sb.append(this.LIZLLL);
        sb.append(", extrasList=");
        sb.append(this.LJ);
        sb.append(", dataList=");
        sb.append(this.LJFF);
        sb.append(", suffix=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public C18QL() {
        this(null, false, null, null, null, null, null);
    }

    public C18QL(String str, boolean z, List<String> list, List<String> list2, List<String> list3, List<String> list4, String str2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
        this.LJI = str2;
    }
}
