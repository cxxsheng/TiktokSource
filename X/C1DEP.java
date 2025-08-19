package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEP {

    @SerializedName("uid")
    public String LIZ;

    @SerializedName("action_name")
    public final String LIZIZ;

    @SerializedName("pitaya_trace_id")
    public final String LIZJ;

    @SerializedName("strategy_limit_landing_count")
    public final Integer LIZLLL;

    @SerializedName("record_time")
    public Long LJ;

    @SerializedName("strategys")
    public final List<C1DEZ> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DEP)) {
            return false;
        }
        C1DEP c1dep = (C1DEP) obj;
        return Intrinsics.areEqual(this.LIZ, c1dep.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1dep.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1dep.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1dep.LIZLLL) && Intrinsics.areEqual(this.LJ, c1dep.LJ) && Intrinsics.areEqual(this.LJFF, c1dep.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        List<C1DEZ> list = this.LJFF;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaUpdateLandingConfigMessage(uid=");
        sb.append(this.LIZ);
        sb.append(", actionName=");
        sb.append(this.LIZIZ);
        sb.append(", pitayaTraceId=");
        sb.append(this.LIZJ);
        sb.append(", strategyLimitLandingCount=");
        sb.append(this.LIZLLL);
        sb.append(", recordTime=");
        sb.append(this.LJ);
        sb.append(", strategyList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final List<C1DEZ> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1DEP() {
        this(null, null, null, null, null, null);
    }

    public final void LJI(Long l) {
        this.LJ = l;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public C1DEP(String str, String str2, String str3, Integer num, Long l, List<C1DEZ> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = l;
        this.LJFF = list;
    }
}
