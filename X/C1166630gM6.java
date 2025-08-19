package X;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.SearchGoldFinishLinkInfo;
import com.ss.android.ugc.aweme.profile.jsonadapter.JsonToStringAdapter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166630gM6 {

    @SerializedName("search_status")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("search_source")
    public ArrayList<String> LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    @SerializedName("award_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJ;

    @SerializedName("sug_award_info")
    public final C1166350gLe LJFF;

    @SerializedName("finish_link_info")
    public final SearchGoldFinishLinkInfo LJI;

    @SerializedName("search_toast")
    public final String LJII;

    @SerializedName("total_time")
    public final int LJIIIIZZ;

    @SerializedName("total_time_normal_task")
    public final Integer LJIIIZ;

    @SerializedName("remain_time")
    public int LJIIJ;

    @SerializedName("remain_time_normal_task")
    public Integer LJIIJJI;

    @SerializedName("every_time_with_coin")
    public final int LJIIL;

    @SerializedName("current_task_coin_count")
    public int LJIILIIL;

    @SerializedName("current_manual_coin_count")
    public int LJIILJJIL;

    @SerializedName("max_amount")
    public final int LJIILL;

    @SerializedName("second_limit")
    public final int LJIILLIIL;

    @SerializedName("is_show_gold_tips")
    public final int LJIIZILJ;

    @SerializedName("has_search_middle_page")
    public final boolean LJIJ;

    @SerializedName("total_times_in_detail_page")
    public int LJIJI;

    @SerializedName("total_times_in_search_bar")
    public int LJIJJ;

    @SerializedName("token")
    public String LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1166630gM6)) {
            return false;
        }
        C1166630gM6 c1166630gM6 = (C1166630gM6) obj;
        return this.LIZ == c1166630gM6.LIZ && Intrinsics.areEqual(this.LIZIZ, c1166630gM6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1166630gM6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1166630gM6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1166630gM6.LJ) && Intrinsics.areEqual(this.LJFF, c1166630gM6.LJFF) && Intrinsics.areEqual(this.LJI, c1166630gM6.LJI) && Intrinsics.areEqual(this.LJII, c1166630gM6.LJII) && this.LJIIIIZZ == c1166630gM6.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1166630gM6.LJIIIZ) && this.LJIIJ == c1166630gM6.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1166630gM6.LJIIJJI) && this.LJIIL == c1166630gM6.LJIIL && this.LJIILIIL == c1166630gM6.LJIILIIL && this.LJIILJJIL == c1166630gM6.LJIILJJIL && this.LJIILL == c1166630gM6.LJIILL && this.LJIILLIIL == c1166630gM6.LJIILLIIL && this.LJIIZILJ == c1166630gM6.LJIIZILJ && this.LJIJ == c1166630gM6.LJIJ && this.LJIJI == c1166630gM6.LJIJI && this.LJIJJ == c1166630gM6.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c1166630gM6.LJIJJLI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<String> arrayList = this.LIZJ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1166350gLe c1166350gLe = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c1166350gLe == null ? 0 : c1166350gLe.hashCode())) * 31;
        SearchGoldFinishLinkInfo searchGoldFinishLinkInfo = this.LJI;
        int iHashCode6 = (iHashCode5 + (searchGoldFinishLinkInfo == null ? 0 : searchGoldFinishLinkInfo.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode8 = (((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIJ) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode9 = (((((((((((((((((((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + this.LJIJI) * 31) + this.LJIJJ) * 31;
        String str5 = this.LJIJJLI;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "SearchTaskModel(searchStatus=" + this.LIZ + ", title=" + this.LIZIZ + ", searchSource=" + this.LIZJ + ", desc=" + this.LIZLLL + ", awardInfo=" + this.LJ + ", sugAwardInfo=" + this.LJFF + ", finishLinkInfo=" + this.LJI + ", searchToast=" + this.LJII + ", totalTime=" + this.LJIIIIZZ + ", totalTimeNormalTask=" + this.LJIIIZ + ", remainTime=" + this.LJIIJ + ", remainTimeNormalTask=" + this.LJIIJJI + ", everyTimeWithCoin=" + this.LJIIL + ", currentTaskCoinCount=" + this.LJIILIIL + ", currentManualCoinCount=" + this.LJIILJJIL + ", maxAmount=" + this.LJIILL + ", secondLimit=" + this.LJIILLIIL + ", isShowGoldTips=" + this.LJIIZILJ + ", hasSearchMiddlePage=" + this.LJIJ + ", totalTimesInDetailPage=" + this.LJIJI + ", totalTimesInSearchBar=" + this.LJIJJ + ", token=" + this.LJIJJLI + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJIILJJIL;
    }

    public final int LIZJ() {
        return this.LJIILIIL;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final SearchGoldFinishLinkInfo LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJIJ;
    }

    public final int LJII() {
        return this.LJIILL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Integer LJIIIZ() {
        return this.LJIIJJI;
    }

    public final ArrayList<String> LJIIJ() {
        return this.LIZJ;
    }

    public final int LJIIJJI() {
        return this.LIZ;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final int LJIILIIL() {
        return this.LJIILLIIL;
    }

    public final C1166350gLe LJIILJJIL() {
        return this.LJFF;
    }

    public final String LJIILL() {
        return this.LIZIZ;
    }

    public final String LJIILLIIL() {
        return this.LJIJJLI;
    }

    public final int LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIJ() {
        return this.LJIIIZ;
    }

    public final int LJIJI() {
        return this.LJIJI;
    }

    public final int LJIJJ() {
        return this.LJIJJ;
    }

    public final int LJIJJLI() {
        return this.LJIIZILJ;
    }

    public C1166630gM6() {
        this(-1, "搜索赚金币", null, "搜索一次并游览15s可得金币", null, null, null, "搜索赚金币", 0, null, 0, null, CameraPositionSearchWaitTime.DEFAULT, 0, 0, 0, 15, 0, false, 10, 40, null);
    }

    public final void LJIL(int i) {
        this.LJIILJJIL = i;
    }

    public final void LJJ(int i) {
        this.LJIILIIL = i;
    }

    public final void LJJI(int i) {
        this.LJIIJ = i;
    }

    public final void LJJIFFI(Integer num) {
        this.LJIIJJI = num;
    }

    public final void LJJII(int i) {
        this.LIZ = i;
    }

    public final void LJJIII(String str) {
        this.LJIJJLI = str;
    }

    public final void LJJIIJ(int i) {
        this.LJIJI = i;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJIJJ = i;
    }

    public C1166630gM6(int i, String str, ArrayList<String> arrayList, String str2, String str3, C1166350gLe c1166350gLe, SearchGoldFinishLinkInfo searchGoldFinishLinkInfo, String str4, int i2, Integer num, int i3, Integer num2, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, int i10, int i11, String str5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c1166350gLe;
        this.LJI = searchGoldFinishLinkInfo;
        this.LJII = str4;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = num;
        this.LJIIJ = i3;
        this.LJIIJJI = num2;
        this.LJIIL = i4;
        this.LJIILIIL = i5;
        this.LJIILJJIL = i6;
        this.LJIILL = i7;
        this.LJIILLIIL = i8;
        this.LJIIZILJ = i9;
        this.LJIJ = z;
        this.LJIJI = i10;
        this.LJIJJ = i11;
        this.LJIJJLI = str5;
    }
}
