package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFM {

    @SerializedName("na_image_preload")
    public final boolean LIZ;

    @SerializedName("na_load_more_image_preload")
    public final boolean LIZIZ;

    @SerializedName("slide_load_image_num")
    public final int LIZJ;

    @SerializedName("scroll_fast_load_image_num")
    public final int LIZLLL;

    @SerializedName("great_promotion_image_preload")
    public final boolean LJ;

    @SerializedName("load_more_radicalization_num")
    public final Integer LJFF;

    @SerializedName("load_more_radicalization_scope")
    public final Integer LJI;

    @SerializedName("na_load_more_request_image_num")
    public final Integer LJII;

    @SerializedName("pre_connect_domain")
    public final List<String> LJIIIIZZ;

    @SerializedName("pre_load_template_js")
    public final Integer LJIIIZ;

    @SerializedName("preload_template_js_cards_before_mall")
    public final List<Integer> LJIIJ;

    @SerializedName("preload_template_js_cards_enter_mall")
    public final List<Integer> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NFM)) {
            return false;
        }
        C0NFM c0nfm = (C0NFM) obj;
        return this.LIZ == c0nfm.LIZ && this.LIZIZ == c0nfm.LIZIZ && this.LIZJ == c0nfm.LIZJ && this.LIZLLL == c0nfm.LIZLLL && this.LJ == c0nfm.LJ && Intrinsics.areEqual(this.LJFF, c0nfm.LJFF) && Intrinsics.areEqual(this.LJI, c0nfm.LJI) && Intrinsics.areEqual(this.LJII, c0nfm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0nfm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0nfm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0nfm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0nfm.LJIIJJI);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<String> list = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<Integer> list2 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJIIJJI;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return "NAMallPrefetchConfig(naImagePreload=" + this.LIZ + ", naLoadMoreImagePreload=" + this.LIZIZ + ", slideLoadImageNum=" + this.LIZJ + ", scrollFastLoadImageNum=" + this.LIZLLL + ", greatPromotionImagePreload=" + this.LJ + ", loadMoreEndRadicalizationNum=" + this.LJFF + ", loadMoreEndRadicalizationScope=" + this.LJI + ", loadMoreImmLoadImage=" + this.LJII + ", preConnectDomain=" + this.LJIIIIZZ + ", preLoadTemplateJS=" + this.LJIIIZ + ", preloadTemplateByBeforeMall=" + this.LJIIJ + ", preloadTemplateByEnterMall=" + this.LJIIJJI + ')';
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final List<String> LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LIZJ;
    }

    public C0NFM() {
        this(false, false, -1, -1, false, -1, -1, null, new ArrayList(), null, null, null);
    }

    public C0NFM(boolean z, boolean z2, int i, int i2, boolean z3, Integer num, Integer num2, Integer num3, List<String> list, Integer num4, List<Integer> list2, List<Integer> list3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z3;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = list;
        this.LJIIIZ = num4;
        this.LJIIJ = list2;
        this.LJIIJJI = list3;
    }
}
