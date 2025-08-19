package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037Q, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037Q {

    @SerializedName("dynamic_host_static_opt_enable")
    public final Integer LIZ;

    @SerializedName("dynamic_host_static_opt_disaster_recovery")
    public final Integer LIZIZ;

    @SerializedName("opt_cycle_time")
    public final Long LIZJ;

    @SerializedName("opt_ping_count")
    public final Integer LIZLLL;

    @SerializedName("service_hosts_record")
    public final Map<String, String[]> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037Q)) {
            return false;
        }
        C037Q c037q = (C037Q) obj;
        return Intrinsics.areEqual(this.LIZ, c037q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c037q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c037q.LIZLLL) && Intrinsics.areEqual(this.LJ, c037q.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Map<String, String[]> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageDynamicHostsOptConfig(dynamicHostStaticOptEnableValue=");
        sb.append(this.LIZ);
        sb.append(", dynamicHostStaticOptDisasterRecoveryValue=");
        sb.append(this.LIZIZ);
        sb.append(", optCycleTime=");
        sb.append(this.LIZJ);
        sb.append(", optPingCount=");
        sb.append(this.LIZLLL);
        sb.append(", serviceHostsRecord=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String[]> LJ() {
        return this.LJ;
    }

    public final boolean LIZ() {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public C037Q() {
        this(0, 0, 0L, 0, null);
    }

    public final long LIZJ() {
        Long l = this.LIZJ;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue <= 60000) {
                return 60000L;
            }
            return jLongValue;
        }
        return 900000L;
    }

    public final int LIZLLL() {
        Integer num = this.LIZLLL;
        if (num != null && num.intValue() > 0 && num.intValue() <= 100) {
            return num.intValue();
        }
        return 1;
    }

    public C037Q(Integer num, Integer num2, Long l, Integer num3, Map<String, String[]> map) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
        this.LIZLLL = num3;
        this.LJ = map;
    }
}
