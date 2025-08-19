package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V52, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V52 {

    @SerializedName("sec_uid")
    public final String LIZ;

    @SerializedName("avatar")
    public final String LIZIZ;

    @SerializedName(Constants.APP_ID)
    public final Long LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("is_cur_login_user")
    public final Boolean LJ;

    @SerializedName("is_bind_login_mobile")
    public final Boolean LJFF;

    @SerializedName("register_new_user")
    public final Boolean LJI;

    @SerializedName("passport_enterprise_user_type")
    public final Integer LJII;

    @SerializedName("business_account_active")
    public Boolean LJIIIIZZ;

    @SerializedName("business_identity_name")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V52)) {
            return false;
        }
        C0V52 c0v52 = (C0V52) obj;
        return Intrinsics.areEqual(this.LIZ, c0v52.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v52.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v52.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0v52.LIZLLL) && Intrinsics.areEqual(this.LJ, c0v52.LJ) && Intrinsics.areEqual(this.LJFF, c0v52.LJFF) && Intrinsics.areEqual(this.LJI, c0v52.LJI) && Intrinsics.areEqual(this.LJII, c0v52.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0v52.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0v52.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseAccountInfo(secUid=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(", appId=");
        sb.append(this.LIZJ);
        sb.append(", nickname=");
        sb.append(this.LIZLLL);
        sb.append(", isCurrentUserLogin=");
        sb.append(this.LJ);
        sb.append(", isBindLoginMobile=");
        sb.append(this.LJFF);
        sb.append(", registerNewUser=");
        sb.append(this.LJI);
        sb.append(", enterpriseUserType=");
        sb.append(this.LJII);
        sb.append(", businessAccountActive=");
        sb.append(this.LJIIIIZZ);
        sb.append(", businessIdentityName=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Boolean LJI() {
        return this.LJFF;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJ;
    }

    public final boolean LJII() {
        Integer num = this.LJII;
        if (num != null && num.intValue() == 6) {
            return true;
        }
        return false;
    }

    public C0V52() {
        this("", "", null, "", Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, 0, Boolean.TRUE, "");
    }

    public final boolean LJIIIZ() {
        Long l = this.LIZJ;
        if (l != null && l.longValue() == 1112) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(Boolean bool) {
        this.LJIIIIZZ = bool;
    }

    public C0V52(String str, String str2, Long l, String str3, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Boolean bool4, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = str3;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = bool3;
        this.LJII = num;
        this.LJIIIIZZ = bool4;
        this.LJIIIZ = str4;
    }
}
