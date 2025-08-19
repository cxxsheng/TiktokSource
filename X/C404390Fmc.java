package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404390Fmc {

    @SerializedName("default_count")
    public final Integer LIZ;

    @SerializedName("default_dispersed")
    public final Boolean LIZIZ;

    @SerializedName("default_dispersed_interval")
    public final Long LIZJ;

    @SerializedName("default_offset")
    public final Integer LIZLLL;

    @SerializedName("page_config_map")
    public final Map<String, C586060Mrx> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404390Fmc)) {
            return false;
        }
        C404390Fmc c404390Fmc = (C404390Fmc) obj;
        return Intrinsics.areEqual(this.LIZ, c404390Fmc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404390Fmc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404390Fmc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404390Fmc.LIZLLL) && Intrinsics.areEqual(this.LJ, c404390Fmc.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, C586060Mrx> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFeedPreBindOnLoadMoreSuccessConfig(defaultCount=");
        sb.append(this.LIZ);
        sb.append(", defaultDispersed=");
        sb.append(this.LIZIZ);
        sb.append(", defaultDispersedInterval=");
        sb.append(this.LIZJ);
        sb.append(", defaultOffset=");
        sb.append(this.LIZLLL);
        sb.append(", pageConfigMap=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Map<String, C586060Mrx> LJ() {
        return this.LJ;
    }

    public C404390Fmc() {
        this(null, null, null, null, null);
    }

    public C404390Fmc(Integer num, Boolean bool, Long l, Integer num2, Map<String, C586060Mrx> map) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = l;
        this.LIZLLL = num2;
        this.LJ = map;
    }
}
