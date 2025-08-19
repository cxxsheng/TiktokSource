package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V49, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V49 {

    @SerializedName(Constants.APP_ID)
    public final Long LIZ;

    @SerializedName("screen_name")
    public final String LIZIZ;

    @SerializedName("sec_uid")
    public final String LIZJ;

    @SerializedName("avatar_url")
    public final String LIZLLL;

    @SerializedName("account_type")
    public String LJ;

    @SerializedName("passport_enterprise_user_type")
    public final Integer LJFF;

    @SerializedName("business_identity_name")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V49)) {
            return false;
        }
        C0V49 c0v49 = (C0V49) obj;
        return Intrinsics.areEqual(this.LIZ, c0v49.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v49.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v49.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0v49.LIZLLL) && Intrinsics.areEqual(this.LJ, c0v49.LJ) && Intrinsics.areEqual(this.LJFF, c0v49.LJFF) && Intrinsics.areEqual(this.LJI, c0v49.LJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BriefUserDataBean(appId=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", secUid=");
        sb.append(this.LIZJ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZLLL);
        sb.append(", accountType=");
        sb.append(this.LJ);
        sb.append(", enterpriseUserType=");
        sb.append(this.LJFF);
        sb.append(", businessIdentityName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final void LJII() {
        this.LJ = "sub";
    }

    public C0V49() {
        this(null, "", "", "", "", 0, "");
    }

    public final boolean LJI() {
        Long l = this.LIZ;
        if (l != null && l.longValue() == 1112) {
            return true;
        }
        return false;
    }

    public C0V49(Long l, String str, String str2, String str3, String str4, Integer num, String str5) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = num;
        this.LJI = str5;
    }
}
