package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237270iC2 {

    @SerializedName("enable_abtest")
    public final boolean LIZ;

    @SerializedName("abtest_global_switch")
    public final Boolean LIZIZ;

    @SerializedName("abtest_risk_control")
    public final Map<String, String> LIZJ;

    @SerializedName("arbiter_control")
    public final Map<String, C1236580iAv> LIZLLL;

    @SerializedName("strict_reconfirm")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1237270iC2)) {
            return false;
        }
        C1237270iC2 c1237270iC2 = (C1237270iC2) obj;
        return this.LIZ == c1237270iC2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1237270iC2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1237270iC2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1237270iC2.LIZLLL) && this.LJ == c1237270iC2.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, C1236580iAv> map2 = this.LIZLLL;
        return ((iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecGatewayAB(enable_abtest=");
        sb.append(this.LIZ);
        sb.append(", abtest_global_switch=");
        sb.append(this.LIZIZ);
        sb.append(", riskControl=");
        sb.append(this.LIZJ);
        sb.append(", arbiterControl=");
        sb.append(this.LIZLLL);
        sb.append(", strictReconfirm=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C1236580iAv> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1237270iC2() {
        this(false, null, null, null, false);
    }

    public C1237270iC2(boolean z, Boolean bool, Map<String, String> map, Map<String, C1236580iAv> map2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = bool;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = z2;
    }
}
