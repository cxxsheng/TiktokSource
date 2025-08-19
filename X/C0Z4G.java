package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4G {

    @SerializedName("discuss_tab_name")
    public final String LIZ;

    @SerializedName("discuss_sort_type")
    public final Integer LIZIZ;

    @SerializedName("discuss_extra")
    public final String LIZJ;

    @SerializedName("is_hotspot")
    public final Boolean LIZLLL;

    @SerializedName("is_independent_recall")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4G)) {
            return false;
        }
        C0Z4G c0z4g = (C0Z4G) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0z4g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0z4g.LIZLLL) && this.LJ == c0z4g.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussFilterTab(tabName=");
        sb.append(this.LIZ);
        sb.append(", sortType=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", isHotspot=");
        sb.append(this.LIZLLL);
        sb.append(", isIndependentRecall=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public C0Z4G() {
        this(null, null, null, null, false);
    }

    public C0Z4G(String str, Integer num, String str2, Boolean bool, boolean z) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJ = z;
    }
}
