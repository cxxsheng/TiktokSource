package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWA {

    @SerializedName("show_days_without_click")
    public final int LIZ;

    @SerializedName("show_times_per_day")
    public final int LIZIZ;

    @SerializedName("guide_dialog_user_protocol_url")
    public final String LIZJ;

    @SerializedName("introduction_bg")
    public final String LIZLLL;

    @SerializedName("introduction_flower_bg")
    public final String LJ;

    @SerializedName("introduction_title")
    public final String LJFF;

    @SerializedName("introduction_desc")
    public final String LJI;

    @SerializedName("gold_like_btn_click_lottie")
    public final C1149790fuw LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AWA)) {
            return false;
        }
        C1AWA c1awa = (C1AWA) obj;
        return this.LIZ == c1awa.LIZ && this.LIZIZ == c1awa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1awa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1awa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1awa.LJ) && Intrinsics.areEqual(this.LJFF, c1awa.LJFF) && Intrinsics.areEqual(this.LJI, c1awa.LJI) && Intrinsics.areEqual(this.LJII, c1awa.LJII);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1149790fuw c1149790fuw = this.LJII;
        return iHashCode5 + (c1149790fuw != null ? c1149790fuw.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoldLikeSettingsConfig(showDaysWithoutClick=");
        sb.append(this.LIZ);
        sb.append(", showTimesPerDay=");
        sb.append(this.LIZIZ);
        sb.append(", userProtocolUrl=");
        sb.append(this.LIZJ);
        sb.append(", introductionBg=");
        sb.append(this.LIZLLL);
        sb.append(", introductionFlowerBg=");
        sb.append(this.LJ);
        sb.append(", introductionTitle=");
        sb.append(this.LJFF);
        sb.append(", introductionDesc=");
        sb.append(this.LJI);
        sb.append(", lottie=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final C1149790fuw LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public C1AWA() {
        this(3, 1, "", "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/social_interaction/resource/gold_booster_gold_like_introduction.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/social_interaction/resource/introduction_flower_bg.png", "金币赞越多，作品会有更多的曝光", "用户消耗自己的金币，才能给你送出金币赞哦", null);
    }

    public C1AWA(int i, int i2, String str, String str2, String str3, String str4, String str5, C1149790fuw c1149790fuw) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = c1149790fuw;
    }
}
