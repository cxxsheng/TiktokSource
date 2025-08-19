package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578370r4C {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("request_source")
    public final String LIZIZ;

    @SerializedName("message_source")
    public final String LIZJ;

    @SerializedName("emoji_display")
    public final Boolean LIZLLL;

    @SerializedName("topic_id")
    public final List<String> LJ;

    @SerializedName("from_vs_discussion")
    public final Integer LJFF;

    @SerializedName("reply_user_id")
    public final String LJI;

    @SerializedName("reply_user_name")
    public final String LJII;

    @SerializedName("switch_type")
    public final String LJIIIIZZ;

    @SerializedName("pre_at_user_id")
    public final String LJIIIZ;

    @SerializedName("pre_at_sec_user_id")
    public final String LJIIJ;

    @SerializedName("pre_at_user_name")
    public final String LJIIJJI;

    @SerializedName("comment_id")
    public final String LJIIL;

    @SerializedName("at_info")
    public final String LJIILIIL;

    @SerializedName("vs_event_page")
    public final String LJIILJJIL;

    @SerializedName("to_comment_category")
    public final String LJIILL;

    @SerializedName("vs_reply_click_position")
    public final String LJIILLIIL;

    @SerializedName("default_panel")
    public final String LJIIZILJ;

    @SerializedName("track_params")
    public final JsonObject LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578370r4C)) {
            return false;
        }
        C1578370r4C c1578370r4C = (C1578370r4C) obj;
        return Intrinsics.areEqual(this.LIZ, c1578370r4C.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1578370r4C.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1578370r4C.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1578370r4C.LIZLLL) && Intrinsics.areEqual(this.LJ, c1578370r4C.LJ) && Intrinsics.areEqual(this.LJFF, c1578370r4C.LJFF) && Intrinsics.areEqual(this.LJI, c1578370r4C.LJI) && Intrinsics.areEqual(this.LJII, c1578370r4C.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1578370r4C.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1578370r4C.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1578370r4C.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1578370r4C.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1578370r4C.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1578370r4C.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1578370r4C.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1578370r4C.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1578370r4C.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1578370r4C.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1578370r4C.LJIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        JsonObject jsonObject = this.LJIJ;
        return iHashCode18 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        return "Params(content=" + this.LIZ + ", requestSource=" + this.LIZIZ + ", source=" + this.LIZJ + ", emojiDisplay=" + this.LIZLLL + ", topicIds=" + this.LJ + ", fromVsDiscussion=" + this.LJFF + ", replyUserId=" + this.LJI + ", replyUserName=" + this.LJII + ", switchType=" + this.LJIIIIZZ + ", preAtUserId=" + this.LJIIIZ + ", preAtSecUserId=" + this.LJIIJ + ", preAtUserName=" + this.LJIIJJI + ", commentId=" + this.LJIIL + ", atInfo=" + this.LJIILIIL + ", pageName=" + this.LJIILJJIL + ", toCommentCategory=" + this.LJIILL + ", replyClickPosition=" + this.LJIILLIIL + ", defaultPanel=" + this.LJIIZILJ + ", trackParams=" + this.LJIJ + ')';
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    public final String LIZIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIIZILJ;
    }

    public final Boolean LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJIILJJIL;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LJIILLIIL;
    }

    public final String LJIIJJI() {
        return this.LJI;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LIZIZ;
    }

    public final String LJIILJJIL() {
        return this.LIZJ;
    }

    public final String LJIILL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILLIIL() {
        return this.LJIILL;
    }

    public final List<String> LJIIZILJ() {
        return this.LJ;
    }

    public final JsonObject LJIJ() {
        return this.LJIJ;
    }

    public C1578370r4C(String str, String str2, String str3, Boolean bool, List<String> list, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
        this.LJ = list;
        this.LJFF = num;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
        this.LJIILJJIL = str12;
        this.LJIILL = str13;
        this.LJIILLIIL = str14;
        this.LJIIZILJ = str15;
        this.LJIJ = jsonObject;
    }
}
