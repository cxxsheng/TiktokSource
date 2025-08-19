package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608740NnR {

    @SerializedName("coupon_meta_id")
    public final String LIZ;

    @SerializedName("promotion_id")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C608740NnR) {
            return CheckNpe.checkEqual(((C608740NnR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneParamFansCoupon:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C608740NnR(String couponMetaId, String promotionId) {
        Intrinsics.checkNotNullParameter(couponMetaId, "couponMetaId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        this.LIZ = couponMetaId;
        this.LIZIZ = promotionId;
    }
}
