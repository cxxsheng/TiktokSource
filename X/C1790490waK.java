package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790490waK {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("locs")
    public final List<String> LIZJ;

    @SerializedName("tags")
    public final List<String> LIZLLL;

    @SerializedName("strategies")
    public final List<String> LJ;

    @SerializedName("data")
    public final Map<Object, Object> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790490waK)) {
            return false;
        }
        C1790490waK c1790490waK = (C1790490waK) obj;
        return Intrinsics.areEqual(this.LIZ, c1790490waK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790490waK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790490waK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1790490waK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1790490waK.LJ) && Intrinsics.areEqual(this.LJFF, c1790490waK.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<Object, Object> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzComponentModel(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", locs=");
        sb.append(this.LIZJ);
        sb.append(", tags=");
        sb.append(this.LIZLLL);
        sb.append(", strategies=");
        sb.append(this.LJ);
        sb.append(", data=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Object, Object> LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1790490waK() {
        this("", "", null, null, null, null);
    }

    public C1790490waK(String str, String str2, List<String> list, List<String> list2, List<String> list3, Map<Object, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = map;
    }
}
