package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWK {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("disable_text")
    public final String LIZIZ;

    @SerializedName("group_min_participants")
    public final int LIZJ;

    @SerializedName("update_stage_config")
    public final HashMap<Integer, Long> LIZLLL;

    @SerializedName("submit_limit_count")
    public final int LJ;

    @SerializedName("compensation_interval")
    public final long LJFF;

    @SerializedName("support_adjust_timer")
    public final int LJI;

    @SerializedName("success_resource_name")
    public final String LJII;

    @SerializedName("fail_resource_name")
    public final String LJIIIIZZ;

    @SerializedName("activity_ad_params")
    public final HashMap<String, String> LJIIIZ;

    @SerializedName("group_question_create_schema")
    public final String LJIIJ;

    @SerializedName("card_icon")
    public final String LJIIJJI;

    @SerializedName("single_waiting_time")
    public final long LJIIL;

    @SerializedName("answer_right_icon")
    public final String LJIILIIL;

    @SerializedName("answer_wrong_icon")
    public final String LJIILJJIL;

    @SerializedName("group_aq_page_prepare_config")
    public final C369501Ow LJIILL;

    @SerializedName("support_destroy_release_update")
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MWK)) {
            return false;
        }
        C0MWK c0mwk = (C0MWK) obj;
        return this.LIZ == c0mwk.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mwk.LIZIZ) && this.LIZJ == c0mwk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0mwk.LIZLLL) && this.LJ == c0mwk.LJ && this.LJFF == c0mwk.LJFF && this.LJI == c0mwk.LJI && Intrinsics.areEqual(this.LJII, c0mwk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0mwk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0mwk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0mwk.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0mwk.LJIIJJI) && this.LJIIL == c0mwk.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c0mwk.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0mwk.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0mwk.LJIILL) && this.LJIILLIIL == c0mwk.LJIILLIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        HashMap<Integer, Long> map = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode3 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap<String, String> map2 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        long j2 = this.LJIIL;
        int i2 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode8 = (i2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C369501Ow c369501Ow = this.LJIILL;
        return ((iHashCode9 + (c369501Ow != null ? c369501Ow.hashCode() : 0)) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "GroupAQConfig(enable=" + this.LIZ + ", disableText=" + this.LIZIZ + ", groupMinParticipants=" + this.LIZJ + ", updateStageConfig=" + this.LIZLLL + ", submitLimitCount=" + this.LJ + ", compensationInterval=" + this.LJFF + ", supportAdjustTimer=" + this.LJI + ", successResourceName=" + this.LJII + ", failResourceName=" + this.LJIIIIZZ + ", activityAdParams=" + this.LJIIIZ + ", groupQuestionCreateSchema=" + this.LJIIJ + ", cardIcon=" + this.LJIIJJI + ", singleWaitingTime=" + this.LJIIL + ", answerRightIcon=" + this.LJIILIIL + ", answerWrongIcon=" + this.LJIILJJIL + ", groupAQPagePrepare=" + this.LJIILL + ", supportDestroyReleaseUpdate=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public C0MWK() {
        this(1, "操作失败", 3, null, 3, 5000L, 1, "庆祝", "转便便", null, null, "https://p6.douyinpic.com/obj/im-resource/pitaya_quiz.png", 2000L, "https://p6.douyinpic.com/obj/im-resource/quiz_right_v3.webp", "https://p6.douyinpic.com/obj/im-resource/quiz_wrong.png", null, 1);
    }

    public C0MWK(int i, String disableText, int i2, HashMap<Integer, Long> map, int i3, long j, int i4, String str, String str2, HashMap<String, String> map2, String str3, String str4, long j2, String str5, String str6, C369501Ow c369501Ow, int i5) {
        Intrinsics.checkNotNullParameter(disableText, "disableText");
        this.LIZ = i;
        this.LIZIZ = disableText;
        this.LIZJ = i2;
        this.LIZLLL = map;
        this.LJ = i3;
        this.LJFF = j;
        this.LJI = i4;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = map2;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
        this.LJIIL = j2;
        this.LJIILIIL = str5;
        this.LJIILJJIL = str6;
        this.LJIILL = c369501Ow;
        this.LJIILLIIL = i5;
    }
}
