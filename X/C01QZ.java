package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QZ {

    @SerializedName("enable_logout_did_update_remove")
    public final Boolean LIZ;

    @SerializedName("enable_clear_cache_call_compliance")
    public final Boolean LIZIZ;

    @SerializedName("enable_compliance_protection_refactor")
    public final Boolean LIZJ;

    @SerializedName("enable_compliance_protection_api_mob")
    public final Boolean LIZLLL;

    @SerializedName("teen_mode_alert_frequency_control_sec")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QZ)) {
            return false;
        }
        C01QZ c01qz = (C01QZ) obj;
        return Intrinsics.areEqual(this.LIZ, c01qz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01qz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01qz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01qz.LIZLLL) && this.LJ == c01qz.LJ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenModeSettingsConfig(LogOutDidUpdateRemove=");
        sb.append(this.LIZ);
        sb.append(", clearCacheCallCompliance=");
        sb.append(this.LIZIZ);
        sb.append(", complianceProtectionRefactor=");
        sb.append(this.LIZJ);
        sb.append(", complianceProtectionApiMob=");
        sb.append(this.LIZLLL);
        sb.append(", teenModeAlertFrequencyControlSec=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public C01QZ() {
        this(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, 0L);
    }

    public C01QZ(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, long j) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = j;
    }
}
