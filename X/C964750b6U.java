package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964750b6U {

    @SerializedName("personalized_recommendation_entrance_tranfer")
    public final Boolean LIZ;

    @SerializedName("add_self_info_inquire_text")
    public final String LIZIZ;

    @SerializedName("self_info_inquire_url")
    public final String LIZJ;

    @SerializedName("personalized_recommendation_retain_popup")
    public final Boolean LIZLLL;

    @SerializedName("personalized_recommendation_switch_desc")
    public final Boolean LJ;

    @SerializedName("add_self_info_personalized_recommendation")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964750b6U)) {
            return false;
        }
        C964750b6U c964750b6U = (C964750b6U) obj;
        return Intrinsics.areEqual(this.LIZ, c964750b6U.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964750b6U.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964750b6U.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964750b6U.LIZLLL) && Intrinsics.areEqual(this.LJ, c964750b6U.LJ) && Intrinsics.areEqual(this.LJFF, c964750b6U.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfInfoEntranceTransferConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", retainPop=");
        sb.append(this.LIZLLL);
        sb.append(", descSwitch=");
        sb.append(this.LJ);
        sb.append(", recommendation=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C964750b6U() {
        this(Boolean.TRUE, "个人信息管理", "https://api.amemv.com/ucenter_web/app/aweme/data_management/v2?hide_nav_bar=1&append_common_params=1&enter_from=settings_page", Boolean.TRUE, Boolean.FALSE, 2);
    }

    public C964750b6U(Boolean bool, String str, String str2, Boolean bool2, Boolean bool3, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = num;
    }
}
