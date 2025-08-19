package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.FollowStatus;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847420y49 {

    @SerializedName("user_info")
    public final C970180bFF LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("follow_status")
    public final Integer LIZJ;

    @SerializedName("has_invite_before")
    public final Boolean LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("btn_text")
    public final String LJFF;

    @SerializedName("card_img_url")
    public final String LJI;

    @SerializedName("label")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1847420y49)) {
            return false;
        }
        C1847420y49 c1847420y49 = (C1847420y49) obj;
        return Intrinsics.areEqual(this.LIZ, c1847420y49.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1847420y49.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1847420y49.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1847420y49.LIZLLL) && Intrinsics.areEqual(this.LJ, c1847420y49.LJ) && Intrinsics.areEqual(this.LJFF, c1847420y49.LJFF) && Intrinsics.areEqual(this.LJI, c1847420y49.LJI) && Intrinsics.areEqual(this.LJII, c1847420y49.LJII);
    }

    public final int hashCode() {
        C970180bFF c970180bFF = this.LIZ;
        int iHashCode = (c970180bFF == null ? 0 : c970180bFF.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateShareInfo(userInfo=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", followStatus=");
        sb.append(this.LIZJ);
        sb.append(", hasInviteBefore=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", btnText=");
        sb.append(this.LJFF);
        sb.append(", cardImgUrl=");
        sb.append(this.LJI);
        sb.append(", labelText=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final C970180bFF LJII() {
        return this.LIZ;
    }

    public C1847420y49() {
        this(null, null, Integer.valueOf(FollowStatus.NOT_FOLLOWED.getValue()), Boolean.FALSE, null, null, null, null);
    }

    public C1847420y49(C970180bFF c970180bFF, String str, Integer num, Boolean bool, String str2, String str3, String str4, String str5) {
        this.LIZ = c970180bFF;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = bool;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
