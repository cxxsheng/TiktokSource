package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV3 {

    @SerializedName("bg_img")
    public final ECUrlModel LIZ;

    @SerializedName("text")
    public final C0NV8 LIZIZ;

    @SerializedName("action_type")
    public final Integer LIZJ;

    @SerializedName("jump_schema")
    public final String LIZLLL;

    @SerializedName("coupon_meta_id")
    public final String LJ;

    @SerializedName("coupon_info")
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NV3)) {
            return false;
        }
        C0NV3 c0nv3 = (C0NV3) obj;
        return Intrinsics.areEqual(this.LIZ, c0nv3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nv3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nv3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nv3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nv3.LJ) && Intrinsics.areEqual(this.LJFF, c0nv3.LJFF);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        C0NV8 c0nv8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0nv8 == null ? 0 : c0nv8.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopMemberButton(bgImg=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", couponMetaId=");
        sb.append(this.LJ);
        sb.append(", couponInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final C0NV8 LJFF() {
        return this.LIZIZ;
    }

    public C0NV3(ECUrlModel eCUrlModel, C0NV8 c0nv8, Integer num, String str, String str2, Map<String, String> couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        this.LIZ = eCUrlModel;
        this.LIZIZ = c0nv8;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = couponInfo;
    }
}
