package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Now, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609670Now {

    @SerializedName("follow_status")
    public Integer LIZ;

    @SerializedName("window_guide_display")
    public Boolean LIZIZ;

    @SerializedName("show_search")
    public Boolean LIZJ;

    @SerializedName("window_show_follow_button")
    public Boolean LIZLLL;

    @SerializedName("fans_info")
    public WindowFansClubInfo LJ;

    @SerializedName("follow_button_bubble")
    public ECUrlModel LJFF;

    @SerializedName("fans_redpack_apply_bubble")
    public ECUrlModel LJI;

    @SerializedName("new_reputation_style")
    public Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609670Now)) {
            return false;
        }
        C609670Now c609670Now = (C609670Now) obj;
        return Intrinsics.areEqual(this.LIZ, c609670Now.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609670Now.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609670Now.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609670Now.LIZLLL) && Intrinsics.areEqual(this.LJ, c609670Now.LJ) && Intrinsics.areEqual(this.LJFF, c609670Now.LJFF) && Intrinsics.areEqual(this.LJI, c609670Now.LJI) && Intrinsics.areEqual(this.LJII, c609670Now.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        WindowFansClubInfo windowFansClubInfo = this.LJ;
        int iHashCode5 = (iHashCode4 + (windowFansClubInfo == null ? 0 : windowFansClubInfo.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Boolean bool4 = this.LJII;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderControlDTO(followStatus=");
        sb.append(this.LIZ);
        sb.append(", windowGuideDisplay=");
        sb.append(this.LIZIZ);
        sb.append(", showSearch=");
        sb.append(this.LIZJ);
        sb.append(", showFollow=");
        sb.append(this.LIZLLL);
        sb.append(", fansInfo=");
        sb.append(this.LJ);
        sb.append(", followButtonBubble=");
        sb.append(this.LJFF);
        sb.append(", fansRedPackBubble=");
        sb.append(this.LJI);
        sb.append(", newReputationStyle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final WindowFansClubInfo LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LJII;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C609670Now() {
        this(null, null, Boolean.FALSE, Boolean.FALSE, null, null, null, Boolean.FALSE);
    }

    public C609670Now(Integer num, Boolean bool, Boolean bool2, Boolean bool3, WindowFansClubInfo windowFansClubInfo, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Boolean bool4) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = windowFansClubInfo;
        this.LJFF = eCUrlModel;
        this.LJI = eCUrlModel2;
        this.LJII = bool4;
    }
}
