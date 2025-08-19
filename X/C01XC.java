package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XC {

    @SerializedName("not_req_follow_data")
    public Boolean LIZ;

    @SerializedName("not_req_familiar_data")
    public Boolean LIZIZ;

    @SerializedName("not_req_room_data")
    public Boolean LIZJ;

    @SerializedName("not_through_sort_limiter")
    public Boolean LIZLLL;

    @SerializedName("not_through_room_limiter")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XC)) {
            return false;
        }
        C01XC c01xc = (C01XC) obj;
        return Intrinsics.areEqual(this.LIZ, c01xc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01xc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01xc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01xc.LIZLLL) && Intrinsics.areEqual(this.LJ, c01xc.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJ;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCountOnDemandCtrlStruct(notReqFollowData=");
        sb.append(this.LIZ);
        sb.append(", notReqFamiliarData=");
        sb.append(this.LIZIZ);
        sb.append(", notReqRoomData=");
        sb.append(this.LIZJ);
        sb.append(", notThroughSortLimiter=");
        sb.append(this.LIZLLL);
        sb.append(", notThroughRoomLimiter=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01XC() {
        this(null, null, null, null, null);
    }

    public C01XC(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = bool5;
    }
}
