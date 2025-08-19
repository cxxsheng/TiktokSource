package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318391FiE {

    @SerializedName("duration")
    public final long LIZ;

    @SerializedName("provider")
    public final String LIZIZ;

    @SerializedName("aspect_ratio")
    public final String LIZJ;

    @SerializedName("nle_summary")
    public final String LIZLLL;

    @SerializedName("lang")
    public final String LJ;

    @SerializedName("region")
    public final String LJFF;

    @SerializedName("has_commercial_music")
    public final boolean LJI;

    @SerializedName("video_info")
    public final C320240CaB LJII;

    @SerializedName("dynamic_cover_info")
    public final C371101Pm LJIIIIZZ;

    @SerializedName("is_business")
    public final boolean LJIIIZ;

    @SerializedName("challenge")
    public final List<Long> LJIIJ;

    @SerializedName("recommend_music2")
    public final List<Long> LJIIJJI;

    @SerializedName("hint")
    public final String LJIIL;

    @SerializedName("related_words")
    public final List<String> LJIILIIL;

    @SerializedName("sdk_extra")
    public final String LJIILJJIL;

    @SerializedName("author_info")
    public final C1ERB LJIILL;

    @SerializedName("count")
    public final long LJIILLIIL;

    @SerializedName("is_collect")
    public final boolean LJIIZILJ;

    @SerializedName("share_id")
    public final String LJIJ;

    @SerializedName("client_key")
    public final String LJIJI;

    @SerializedName("fragment_count")
    public final int LJIJJ;

    @SerializedName("music")
    public final List<Long> LJIJJLI;

    @SerializedName("requirements")
    public final List<String> LJIL;

    @SerializedName("feature_bits")
    public final List<Long> LJJ;

    @SerializedName("mv_types")
    public final List<String> LJJI;

    @SerializedName("activity_info")
    public final WelfareActivity LJJIFFI;

    @SerializedName("url_prefix")
    public final List<String> LJJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318391FiE)) {
            return false;
        }
        C2318391FiE c2318391FiE = (C2318391FiE) obj;
        return this.LIZ == c2318391FiE.LIZ && Intrinsics.areEqual(this.LIZIZ, c2318391FiE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2318391FiE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2318391FiE.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318391FiE.LJ) && Intrinsics.areEqual(this.LJFF, c2318391FiE.LJFF) && this.LJI == c2318391FiE.LJI && Intrinsics.areEqual(this.LJII, c2318391FiE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2318391FiE.LJIIIIZZ) && this.LJIIIZ == c2318391FiE.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2318391FiE.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2318391FiE.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2318391FiE.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2318391FiE.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2318391FiE.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2318391FiE.LJIILL) && this.LJIILLIIL == c2318391FiE.LJIILLIIL && this.LJIIZILJ == c2318391FiE.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c2318391FiE.LJIJ) && Intrinsics.areEqual(this.LJIJI, c2318391FiE.LJIJI) && this.LJIJJ == c2318391FiE.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c2318391FiE.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c2318391FiE.LJIL) && Intrinsics.areEqual(this.LJJ, c2318391FiE.LJJ) && Intrinsics.areEqual(this.LJJI, c2318391FiE.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c2318391FiE.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c2318391FiE.LJJII);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C320240CaB c320240CaB = this.LJII;
        int iHashCode6 = (iHashCode5 + (c320240CaB == null ? 0 : c320240CaB.hashCode())) * 31;
        C371101Pm c371101Pm = this.LJIIIIZZ;
        int iHashCode7 = (((iHashCode6 + (c371101Pm == null ? 0 : c371101Pm.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        List<Long> list = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list3 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        C1ERB c1erb = this.LJIILL;
        int iHashCode13 = c1erb == null ? 0 : c1erb.hashCode();
        long j2 = this.LJIILLIIL;
        int i2 = (((((iHashCode12 + iHashCode13) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        String str8 = this.LJIJ;
        int iHashCode14 = (i2 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIJI;
        int iHashCode15 = (((iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.LJIJJ) * 31;
        List<Long> list4 = this.LJIJJLI;
        int iHashCode16 = (iHashCode15 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJIL;
        int iHashCode17 = (iHashCode16 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<Long> list6 = this.LJJ;
        int iHashCode18 = (iHashCode17 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.LJJI;
        int iHashCode19 = (iHashCode18 + (list7 == null ? 0 : list7.hashCode())) * 31;
        WelfareActivity welfareActivity = this.LJJIFFI;
        int iHashCode20 = (iHashCode19 + (welfareActivity == null ? 0 : welfareActivity.hashCode())) * 31;
        List<String> list8 = this.LJJII;
        return iHashCode20 + (list8 != null ? list8.hashCode() : 0);
    }

    public final String toString() {
        return "VideoTemplateInfoExt(duration=" + this.LIZ + ", provider=" + this.LIZIZ + ", aspectRatio=" + this.LIZJ + ", nleSummary=" + this.LIZLLL + ", lang=" + this.LJ + ", region=" + this.LJFF + ", hasCommercialMusic=" + this.LJI + ", videoInfo=" + this.LJII + ", dynamicCoverInfo=" + this.LJIIIIZZ + ", isBusiness=" + this.LJIIIZ + ", challenge=" + this.LJIIJ + ", recommendMusic2=" + this.LJIIJJI + ", hint=" + this.LJIIL + ", relatedWords=" + this.LJIILIIL + ", sdkExtra=" + this.LJIILJJIL + ", authorInfo=" + this.LJIILL + ", count=" + this.LJIILLIIL + ", isCollect=" + this.LJIIZILJ + ", shareId=" + this.LJIJ + ", clientKey=" + this.LJIJI + ", fragmentCount=" + this.LJIJJ + ", music=" + this.LJIJJLI + ", requirements=" + this.LJIL + ", featureBits=" + this.LJJ + ", mvTypes=" + this.LJJI + ", welfareActivity=" + this.LJJIFFI + ", urlPrefix=" + this.LJJII + ')';
    }

    public final C1ERB LIZ() {
        return this.LJIILL;
    }

    public final List<Long> LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIJI;
    }

    public final long LIZLLL() {
        return this.LJIILLIIL;
    }

    public final C371101Pm LJ() {
        return this.LJIIIIZZ;
    }

    public final int LJFF() {
        return this.LJIJJ;
    }

    public final String LJI() {
        return this.LJIIL;
    }

    public final List<Long> LJII() {
        return this.LJIJJLI;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final List<Long> LJIIIZ() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIJ() {
        return this.LJIL;
    }

    public final String LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final String LJIIL() {
        return this.LJIJ;
    }

    public final List<String> LJIILIIL() {
        return this.LJJII;
    }

    public final C320240CaB LJIILJJIL() {
        return this.LJII;
    }

    public final WelfareActivity LJIILL() {
        return this.LJJIFFI;
    }

    public final boolean LJIILLIIL() {
        return this.LJIIZILJ;
    }

    public C2318391FiE() {
        this(0L, "", "", "", "", "", false, null, null, false, null, null, "", null, "", null, 0L, false, "", "", 0, null, null, null, null, null, null);
    }

    public C2318391FiE(long j, String str, String str2, String str3, String str4, String str5, boolean z, C320240CaB c320240CaB, C371101Pm c371101Pm, boolean z2, List<Long> list, List<Long> list2, String str6, List<String> list3, String str7, C1ERB c1erb, long j2, boolean z3, String str8, String str9, int i, List<Long> list4, List<String> list5, List<Long> list6, List<String> list7, WelfareActivity welfareActivity, List<String> list8) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
        this.LJII = c320240CaB;
        this.LJIIIIZZ = c371101Pm;
        this.LJIIIZ = z2;
        this.LJIIJ = list;
        this.LJIIJJI = list2;
        this.LJIIL = str6;
        this.LJIILIIL = list3;
        this.LJIILJJIL = str7;
        this.LJIILL = c1erb;
        this.LJIILLIIL = j2;
        this.LJIIZILJ = z3;
        this.LJIJ = str8;
        this.LJIJI = str9;
        this.LJIJJ = i;
        this.LJIJJLI = list4;
        this.LJIL = list5;
        this.LJJ = list6;
        this.LJJI = list7;
        this.LJJIFFI = welfareActivity;
        this.LJJII = list8;
    }
}
