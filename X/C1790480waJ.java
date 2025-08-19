package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790480waJ {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("scopes")
    public final List<C1790020wZZ> LIZJ;

    @SerializedName("excluded_scopes")
    public final List<C1790020wZZ> LIZLLL;

    @SerializedName("data")
    public final Map<Object, Object> LJ;
    public int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790480waJ)) {
            return false;
        }
        C1790480waJ c1790480waJ = (C1790480waJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1790480waJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790480waJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790480waJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1790480waJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1790480waJ.LJ) && this.LJFF == c1790480waJ.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1790020wZZ> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1790020wZZ> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Object, Object> map = this.LJ;
        return ((iHashCode4 + (map != null ? map.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzStrategyModel(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", scopes=");
        sb.append(this.LIZJ);
        sb.append(", excludedScopes=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(", priority=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Object, Object> LIZ() {
        return this.LJ;
    }

    public final List<C1790020wZZ> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<C1790020wZZ> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1790480waJ() {
        this("", "", null, null, null, 0);
    }

    public C1790480waJ(String str, String str2, List<C1790020wZZ> list, List<C1790020wZZ> list2, Map<Object, ? extends Object> map, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = map;
        this.LJFF = i;
    }
}
