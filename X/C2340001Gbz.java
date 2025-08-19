package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340001Gbz {

    @SerializedName("coupon_amount")
    public final Long LIZ;

    @SerializedName("coupon_id")
    public final Long LIZIZ;

    @SerializedName("coupon_period_type")
    public final Long LIZJ;

    @SerializedName("draw_start_time")
    public final Long LIZLLL;

    @SerializedName("full_amount")
    public final Long LJ;

    @SerializedName("draw_end_time")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2340001Gbz)) {
            return false;
        }
        C2340001Gbz c2340001Gbz = (C2340001Gbz) obj;
        return Intrinsics.areEqual(this.LIZ, c2340001Gbz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2340001Gbz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2340001Gbz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2340001Gbz.LIZLLL) && Intrinsics.areEqual(this.LJ, c2340001Gbz.LJ) && Intrinsics.areEqual(this.LJFF, c2340001Gbz.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        return iHashCode5 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCouponInfo(couponAmount=");
        sb.append(this.LIZ);
        sb.append(", couponId=");
        sb.append(this.LIZIZ);
        sb.append(", couponType=");
        sb.append(this.LIZJ);
        sb.append(", drawStartTime=");
        sb.append(this.LIZLLL);
        sb.append(", fullAmount=");
        sb.append(this.LJ);
        sb.append(", drawEndTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public C2340001Gbz() {
        this(0L, 0L, 0L, 0L, 0L, 0L);
    }

    public C2340001Gbz(Long l, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
    }
}
