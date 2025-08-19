package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790020wZZ {

    @SerializedName("domain")
    public String LIZ;

    @SerializedName("locs")
    public final List<String> LIZIZ;

    @SerializedName("tags")
    public final List<String> LIZJ;

    @SerializedName("component_type")
    public final String LIZLLL;

    @SerializedName("component_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790020wZZ)) {
            return false;
        }
        C1790020wZZ c1790020wZZ = (C1790020wZZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1790020wZZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790020wZZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790020wZZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1790020wZZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1790020wZZ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzStrategyScope(domain=");
        sb.append(this.LIZ);
        sb.append(", locs=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(", componentType=");
        sb.append(this.LIZLLL);
        sb.append(", componentId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public C1790020wZZ() {
        this("", null, null, "", "");
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public C1790020wZZ(String str, List<String> list, List<String> list2, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
