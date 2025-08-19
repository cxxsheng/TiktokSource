package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV2 {

    @SerializedName("bg_img_single")
    public final ECUrlModel LIZ;

    @SerializedName("bg_img_double")
    public final ECUrlModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C0NV8 LIZJ;

    @SerializedName("sub_title")
    public final C0NV8 LIZLLL;

    @SerializedName("sub_title_double")
    public final C0NV8 LJ;

    @SerializedName("icon")
    public final ECUrlModel LJFF;

    @SerializedName("button")
    public final C0NV3 LJI;

    @SerializedName("log_extra")
    public final Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NV2)) {
            return false;
        }
        C0NV2 c0nv2 = (C0NV2) obj;
        return Intrinsics.areEqual(this.LIZ, c0nv2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nv2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nv2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nv2.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nv2.LJ) && Intrinsics.areEqual(this.LJFF, c0nv2.LJFF) && Intrinsics.areEqual(this.LJI, c0nv2.LJI) && Intrinsics.areEqual(this.LJII, c0nv2.LJII);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        C0NV8 c0nv8 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0nv8 == null ? 0 : c0nv8.hashCode())) * 31;
        C0NV8 c0nv82 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0nv82 == null ? 0 : c0nv82.hashCode())) * 31;
        C0NV8 c0nv83 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c0nv83 == null ? 0 : c0nv83.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        C0NV3 c0nv3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c0nv3 == null ? 0 : c0nv3.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopMemberDTO(bgImgSingle=");
        sb.append(this.LIZ);
        sb.append(", bgImgDouble=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", subTitleDouble=");
        sb.append(this.LJ);
        sb.append(", icon=");
        sb.append(this.LJFF);
        sb.append(", button=");
        sb.append(this.LJI);
        sb.append(", logExtra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZIZ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZ;
    }

    public final C0NV3 LIZJ() {
        return this.LJI;
    }

    public final ECUrlModel LIZLLL() {
        return this.LJFF;
    }

    public final Map<String, String> LJ() {
        return this.LJII;
    }

    public final C0NV8 LJFF() {
        return this.LIZLLL;
    }

    public final C0NV8 LJI() {
        return this.LJ;
    }

    public final C0NV8 LJII() {
        return this.LIZJ;
    }

    public C0NV2() {
        this(null, null, null, null, null, null, null, null);
    }

    public C0NV2(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, C0NV8 c0nv8, C0NV8 c0nv82, C0NV8 c0nv83, ECUrlModel eCUrlModel3, C0NV3 c0nv3, Map<String, String> map) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = c0nv8;
        this.LIZLLL = c0nv82;
        this.LJ = c0nv83;
        this.LJFF = eCUrlModel3;
        this.LJI = c0nv3;
        this.LJII = map;
    }
}
