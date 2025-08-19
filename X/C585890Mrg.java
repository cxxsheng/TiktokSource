package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585890Mrg {

    @SerializedName("product_max_filters")
    public final Integer LIZ;

    @SerializedName("live_max_filters")
    public final Integer LIZIZ;

    @SerializedName("product_filters_timestamp")
    public final Integer LIZJ;

    @SerializedName("live_filters_timestamp")
    public final Integer LIZLLL;

    @SerializedName("active_refresh_enable")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C585890Mrg)) {
            return false;
        }
        C585890Mrg c585890Mrg = (C585890Mrg) obj;
        return Intrinsics.areEqual(this.LIZ, c585890Mrg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c585890Mrg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c585890Mrg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c585890Mrg.LIZLLL) && Intrinsics.areEqual(this.LJ, c585890Mrg.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFeedImpressionConfig(productMaxFilters=");
        sb.append(this.LIZ);
        sb.append(", liveMaxFilters=");
        sb.append(this.LIZIZ);
        sb.append(", productFiltersTimestamp=");
        sb.append(this.LIZJ);
        sb.append(", liveFiltersTimestamp=");
        sb.append(this.LIZLLL);
        sb.append(", activeRefreshEnable=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public C585890Mrg() {
        this(null, null, null, null, null);
    }

    public C585890Mrg(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = bool;
    }
}
