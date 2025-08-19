package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEZ {

    @SerializedName("strategy_id")
    public final String LIZ;

    @SerializedName("strategy_type")
    public final String LIZIZ;

    @SerializedName("tab_id")
    public final String LIZJ;

    @SerializedName("expiration_time")
    public final Long LIZLLL;

    @SerializedName("biz_params")
    public final Map<String, Object> LJ;

    @SerializedName("strategy_config")
    public final Map<String, Object> LJFF;
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DEZ)) {
            return false;
        }
        C1DEZ c1dez = (C1DEZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1dez.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1dez.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1dez.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1dez.LIZLLL) && Intrinsics.areEqual(this.LJ, c1dez.LJ) && Intrinsics.areEqual(this.LJFF, c1dez.LJFF) && Intrinsics.areEqual(this.LJI, c1dez.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralBootLandingStrategy(strategyId=");
        sb.append(this.LIZ);
        sb.append(", strategyType=");
        sb.append(this.LIZIZ);
        sb.append(", tabId=");
        sb.append(this.LIZJ);
        sb.append(", expirationTime=");
        sb.append(this.LIZLLL);
        sb.append(", bizParams=");
        sb.append(this.LJ);
        sb.append(", strategyConfig=");
        sb.append(this.LJFF);
        sb.append(", pitayaTraceId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C1DEZ() {
        this(null, null, null, null, null, null, null);
    }

    public C1DEZ(String str, String str2, String str3, Long l, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = str4;
    }
}
