package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108820eqr {

    @SerializedName("round_robin_interval")
    public final Long LIZ;

    @SerializedName("version")
    public final Integer LIZIZ;

    @SerializedName("rand_time")
    public final Long LIZJ;

    @SerializedName("popups")
    public final C970060bF3[] LIZLLL;

    @SerializedName("notice")
    public final C2184181ATl[] LJ;

    @SerializedName("notice_multi")
    public final C2184181ATl[] LJFF;

    @SerializedName("feed_pendant")
    public final UgAwemeActivitySetting LJI;

    @SerializedName("activity_card_resource")
    public final ActivityCardResource[] LJII;

    @SerializedName("activity_video_resource")
    public final C1140990fgk[] LJIIIIZZ;

    @SerializedName("gold_coin_pendent_conf")
    public final C1107600eot LJIIIZ;

    @SerializedName("incentive_big_luck_draw_conf")
    public final C1125720fI7 LJIIJ;

    @SerializedName("not_login_conf")
    public C1107670ep0 LJIIJJI;

    @SerializedName("global_popups")
    public final C1108830eqs LJIIL;

    @SerializedName("activity_button")
    public C21643319gK[] LJIILIIL;

    @SerializedName("gold_feature")
    public final JsonObject LJIILJJIL;

    @SerializedName("gold_coin_pendent_new")
    public final JsonElement LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108820eqr)) {
            return false;
        }
        C1108820eqr c1108820eqr = (C1108820eqr) obj;
        return Intrinsics.areEqual(this.LIZ, c1108820eqr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108820eqr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1108820eqr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108820eqr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1108820eqr.LJ) && Intrinsics.areEqual(this.LJFF, c1108820eqr.LJFF) && Intrinsics.areEqual(this.LJI, c1108820eqr.LJI) && Intrinsics.areEqual(this.LJII, c1108820eqr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1108820eqr.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1108820eqr.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1108820eqr.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1108820eqr.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1108820eqr.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1108820eqr.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1108820eqr.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1108820eqr.LJIILL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        C970060bF3[] c970060bF3Arr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c970060bF3Arr == null ? 0 : Arrays.hashCode(c970060bF3Arr))) * 31;
        C2184181ATl[] c2184181ATlArr = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2184181ATlArr == null ? 0 : Arrays.hashCode(c2184181ATlArr))) * 31;
        C2184181ATl[] c2184181ATlArr2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2184181ATlArr2 == null ? 0 : Arrays.hashCode(c2184181ATlArr2))) * 31;
        UgAwemeActivitySetting ugAwemeActivitySetting = this.LJI;
        int iHashCode7 = (iHashCode6 + (ugAwemeActivitySetting == null ? 0 : ugAwemeActivitySetting.hashCode())) * 31;
        ActivityCardResource[] activityCardResourceArr = this.LJII;
        int iHashCode8 = (iHashCode7 + (activityCardResourceArr == null ? 0 : Arrays.hashCode(activityCardResourceArr))) * 31;
        C1140990fgk[] c1140990fgkArr = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1140990fgkArr == null ? 0 : Arrays.hashCode(c1140990fgkArr))) * 31;
        C1107600eot c1107600eot = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1107600eot == null ? 0 : c1107600eot.hashCode())) * 31;
        C1125720fI7 c1125720fI7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c1125720fI7 == null ? 0 : c1125720fI7.hashCode())) * 31;
        C1107670ep0 c1107670ep0 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c1107670ep0 == null ? 0 : c1107670ep0.hashCode())) * 31;
        C1108830eqs c1108830eqs = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c1108830eqs == null ? 0 : c1108830eqs.hashCode())) * 31;
        C21643319gK[] c21643319gKArr = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (c21643319gKArr == null ? 0 : Arrays.hashCode(c21643319gKArr))) * 31;
        JsonObject jsonObject = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonElement jsonElement = this.LJIILL;
        return iHashCode15 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        return "KproActivityResponseData(interval=" + this.LIZ + ", version=" + this.LIZIZ + ", randTime=" + this.LIZJ + ", popupSettings=" + Arrays.toString(this.LIZLLL) + ", mesEntraSettings=" + Arrays.toString(this.LJ) + ", mesEntraMultiSettings=" + Arrays.toString(this.LJFF) + ", pendantSettings=" + this.LJI + ", activityCardResource=" + Arrays.toString(this.LJII) + ", activityVideoResource=" + Arrays.toString(this.LJIIIIZZ) + ", coinConf=" + this.LJIIIZ + ", incentiveBigLuckDrawConf=" + this.LJIIJ + ", unloginCoinPendentConf=" + this.LJIIJJI + ", globalPopupSetting=" + this.LJIIL + ", activityButtonResource=" + Arrays.toString(this.LJIILIIL) + ", goldFeature=" + this.LJIILJJIL + ", crowdIncentiveConf=" + this.LJIILL + ')';
    }

    public final C21643319gK[] LIZ() {
        return this.LJIILIIL;
    }

    public final ActivityCardResource[] LIZIZ() {
        return this.LJII;
    }

    public final C1140990fgk[] LIZJ() {
        return this.LJIIIIZZ;
    }

    public final C1107600eot LIZLLL() {
        return this.LJIIIZ;
    }

    public final JsonElement LJ() {
        return this.LJIILL;
    }

    public final C1108830eqs LJFF() {
        return this.LJIIL;
    }

    public final JsonObject LJI() {
        return this.LJIILJJIL;
    }

    public final C1125720fI7 LJII() {
        return this.LJIIJ;
    }

    public final Long LJIIIIZZ() {
        return this.LIZ;
    }

    public final C2184181ATl[] LJIIIZ() {
        return this.LJFF;
    }

    public final C2184181ATl[] LJIIJ() {
        return this.LJ;
    }

    public final UgAwemeActivitySetting LJIIJJI() {
        return this.LJI;
    }

    public final C1107670ep0 LJIIL() {
        return this.LJIIJJI;
    }

    public final Integer LJIILIIL() {
        return this.LIZIZ;
    }

    public C1108820eqr() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIILJJIL(C1107670ep0 c1107670ep0) {
        this.LJIIJJI = c1107670ep0;
    }

    public C1108820eqr(Long l, Integer num, Long l2, C970060bF3[] c970060bF3Arr, C2184181ATl[] c2184181ATlArr, C2184181ATl[] c2184181ATlArr2, UgAwemeActivitySetting ugAwemeActivitySetting, ActivityCardResource[] activityCardResourceArr, C1140990fgk[] c1140990fgkArr, C1107600eot c1107600eot, C1125720fI7 c1125720fI7, C1107670ep0 c1107670ep0, C1108830eqs c1108830eqs, C21643319gK[] c21643319gKArr, JsonObject jsonObject, JsonElement jsonElement) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = l2;
        this.LIZLLL = c970060bF3Arr;
        this.LJ = c2184181ATlArr;
        this.LJFF = c2184181ATlArr2;
        this.LJI = ugAwemeActivitySetting;
        this.LJII = activityCardResourceArr;
        this.LJIIIIZZ = c1140990fgkArr;
        this.LJIIIZ = c1107600eot;
        this.LJIIJ = c1125720fI7;
        this.LJIIJJI = c1107670ep0;
        this.LJIIL = c1108830eqs;
        this.LJIILIIL = c21643319gKArr;
        this.LJIILJJIL = jsonObject;
        this.LJIILL = jsonElement;
    }
}
