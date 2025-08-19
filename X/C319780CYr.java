package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319780CYr {

    @SerializedName("can_create_paid_live")
    public final Boolean LIZ;

    @SerializedName("paid_live_permission")
    public final String LIZIZ;

    @SerializedName("replay_right")
    public final Boolean LIZJ;

    @SerializedName("right_details")
    public final Map<String, Boolean> LIZLLL;

    @SerializedName("has_subscription")
    public final Boolean LJ;

    @SerializedName("can_create_package_ticket")
    public final Boolean LJFF;

    @SerializedName("can_create_vip_live")
    public final Boolean LJI;

    @SerializedName("open_paid_live_subscribe_member_free")
    public final Boolean LJII;

    @SerializedName("can_create_paid_live_current")
    public final Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319780CYr)) {
            return false;
        }
        C319780CYr c319780CYr = (C319780CYr) obj;
        return Intrinsics.areEqual(this.LIZ, c319780CYr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319780CYr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319780CYr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319780CYr.LIZLLL) && Intrinsics.areEqual(this.LJ, c319780CYr.LJ) && Intrinsics.areEqual(this.LJFF, c319780CYr.LJFF) && Intrinsics.areEqual(this.LJI, c319780CYr.LJI) && Intrinsics.areEqual(this.LJII, c319780CYr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c319780CYr.LJIIIIZZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Map<String, Boolean> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.LJIIIIZZ;
        return iHashCode8 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorPermissionResponse_Data(canCreatePaidLive=");
        sb.append(this.LIZ);
        sb.append(", paidLivePermission=");
        sb.append(this.LIZIZ);
        sb.append(", replayRight=");
        sb.append(this.LIZJ);
        sb.append(", rightDetails=");
        sb.append(this.LIZLLL);
        sb.append(", hasSubscription=");
        sb.append(this.LJ);
        sb.append(", canCreatePackageTicket=");
        sb.append(this.LJFF);
        sb.append(", canCreateVipLive=");
        sb.append(this.LJI);
        sb.append(", openPaidLiveSubscribeMemberFree=");
        sb.append(this.LJII);
        sb.append(", canCreatePaidLiveCurrent=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public C319780CYr() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C319780CYr(Boolean bool, String str, Boolean bool2, Map<String, Boolean> map, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = bool2;
        this.LIZLLL = map;
        this.LJ = bool3;
        this.LJFF = bool4;
        this.LJI = bool5;
        this.LJII = bool6;
        this.LJIIIIZZ = bool7;
    }
}
