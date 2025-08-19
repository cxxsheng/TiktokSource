package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13E6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13E6 {

    @SerializedName("filter_live")
    public final int LIZ;

    @SerializedName("download_sdk_info")
    public final JsonObject LIZIZ;

    @SerializedName("qoe")
    public final Integer LIZJ;

    @SerializedName("har_info")
    public final JsonObject LIZLLL;

    @SerializedName("charging")
    public final Integer LJ;

    @SerializedName("is_wifi")
    public final Integer LJFF;

    @SerializedName("net_quality_level")
    public final Integer LJI;

    @SerializedName("last_ad_watch_time")
    public final Long LJII;

    @SerializedName("wifi_info")
    public final C13E7 LJIIIIZZ;

    @SerializedName("leftPercent")
    public final Float LJIIIZ;

    @SerializedName("business_extra_data")
    public final JsonObject LJIIJ;

    @SerializedName("har_status")
    public final Integer LJIIJJI;

    @SerializedName("hand_held")
    public final Integer LJIIL;

    @SerializedName("ohr_real_time")
    public final Integer LJIILIIL;

    @SerializedName("ohr_habit")
    public final Integer LJIILJJIL;

    @SerializedName("phone_stand")
    public final Integer LJIILL;

    @SerializedName("nearest_slip")
    public final Integer LJIILLIIL;

    @SerializedName("ad_times")
    public final Integer LJIIZILJ;

    @SerializedName("ad_times_without_change")
    public final Integer LJIJ;

    @SerializedName("pre_r_token")
    public final String LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13E6)) {
            return false;
        }
        C13E6 c13e6 = (C13E6) obj;
        return this.LIZ == c13e6.LIZ && Intrinsics.areEqual(this.LIZIZ, c13e6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c13e6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c13e6.LIZLLL) && Intrinsics.areEqual(this.LJ, c13e6.LJ) && Intrinsics.areEqual(this.LJFF, c13e6.LJFF) && Intrinsics.areEqual(this.LJI, c13e6.LJI) && Intrinsics.areEqual(this.LJII, c13e6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c13e6.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c13e6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c13e6.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c13e6.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c13e6.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c13e6.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c13e6.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c13e6.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c13e6.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c13e6.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c13e6.LJIJ) && Intrinsics.areEqual(this.LJIJI, c13e6.LJIJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode = (i + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        JsonObject jsonObject2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        C13E7 c13e7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (c13e7 == null ? 0 : c13e7.hashCode())) * 31;
        Float f = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        JsonObject jsonObject3 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (jsonObject3 == null ? 0 : jsonObject3.hashCode())) * 31;
        Integer num5 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.LJIIZILJ;
        int iHashCode17 = (iHashCode16 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.LJIJ;
        int iHashCode18 = (iHashCode17 + (num12 == null ? 0 : num12.hashCode())) * 31;
        String str = this.LJIJI;
        return iHashCode18 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ClientExtraParams(filterLive=" + this.LIZ + ", downloadSdkInfo=" + this.LIZIZ + ", batteryLevel=" + this.LIZJ + ", harInfo=" + this.LIZLLL + ", isCharging=" + this.LJ + ", isWiFi=" + this.LJFF + ", netQualityLevel=" + this.LJI + ", lastWatchAdDuration=" + this.LJII + ", wifiInfo=" + this.LJIIIIZZ + ", leftHandPercent=" + this.LJIIIZ + ", businessExtraData=" + this.LJIIJ + ", harStatus=" + this.LJIIJJI + ", handHeld=" + this.LJIIL + ", ohrStatus=" + this.LJIILIIL + ", ohrHabit=" + this.LJIILJJIL + ", phoneStand=" + this.LJIILL + ", nearestSlip=" + this.LJIILLIIL + ", adTimes=" + this.LJIIZILJ + ", adTimesWithoutChange=" + this.LJIJ + ", preRToken=" + this.LJIJI + ')';
    }

    public C13E6() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C13E6(int i, JsonObject jsonObject, Integer num, JsonObject jsonObject2, Integer num2, Integer num3, Integer num4, Long l, C13E7 c13e7, Float f, JsonObject jsonObject3, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, String str) {
        this.LIZ = i;
        this.LIZIZ = jsonObject;
        this.LIZJ = num;
        this.LIZLLL = jsonObject2;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = l;
        this.LJIIIIZZ = c13e7;
        this.LJIIIZ = f;
        this.LJIIJ = jsonObject3;
        this.LJIIJJI = num5;
        this.LJIIL = num6;
        this.LJIILIIL = num7;
        this.LJIILJJIL = num8;
        this.LJIILL = num9;
        this.LJIILLIIL = num10;
        this.LJIIZILJ = num11;
        this.LJIJ = num12;
        this.LJIJI = str;
    }
}
