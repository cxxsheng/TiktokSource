package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiCommodity;
import com.ss.android.ugc.aweme.poi.model.PoiDetailCouponShareSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20745115zq {

    @SerializedName("commodity")
    public final PoiCommodity LIZ;

    @SerializedName("coupon_share_setting")
    public final PoiDetailCouponShareSetting LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20745115zq)) {
            return false;
        }
        C20745115zq c20745115zq = (C20745115zq) obj;
        return Intrinsics.areEqual(this.LIZ, c20745115zq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20745115zq.LIZIZ);
    }

    public final int hashCode() {
        PoiCommodity poiCommodity = this.LIZ;
        int iHashCode = (poiCommodity == null ? 0 : poiCommodity.hashCode()) * 31;
        PoiDetailCouponShareSetting poiDetailCouponShareSetting = this.LIZIZ;
        return iHashCode + (poiDetailCouponShareSetting != null ? poiDetailCouponShareSetting.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCouponData(poiCommodity=");
        sb.append(this.LIZ);
        sb.append(", couponShareSetting=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiDetailCouponShareSetting LIZ() {
        return this.LIZIZ;
    }

    public final PoiCommodity LIZIZ() {
        return this.LIZ;
    }

    public C20745115zq() {
        this(null, null);
    }

    public C20745115zq(PoiCommodity poiCommodity, PoiDetailCouponShareSetting poiDetailCouponShareSetting) {
        this.LIZ = poiCommodity;
        this.LIZIZ = poiDetailCouponShareSetting;
    }
}
