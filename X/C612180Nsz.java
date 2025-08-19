package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612180Nsz {

    @SerializedName("video_cover")
    public final ECUrlModel LIZ;

    @SerializedName("video_play_addr")
    public final ECUrlModel LIZIZ;

    @SerializedName("product")
    public final WindowV2ProductItemDTO LIZJ;

    @SerializedName("comment_tags")
    public final List<C02M5> LIZLLL;

    @SerializedName("shop_name")
    public final String LJ;

    @SerializedName("shop_brand_icon")
    public final ECUrlModel LJFF;

    @SerializedName("comments")
    public final List<C0AQ6> LJI;

    @SerializedName("product_comment_button")
    public final C086Y LJII;

    @SerializedName("recommend_tag")
    public final List<String> LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final List<String> LJIIIZ;

    @SerializedName("type")
    public final int LJIIJ;

    @SerializedName("buy_button")
    public final C320090CZw LJIIJJI;

    @SerializedName("buy_share_id")
    public final Integer LJIIL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIILIIL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C612180Nsz)) {
            return false;
        }
        C612180Nsz c612180Nsz = (C612180Nsz) obj;
        return Intrinsics.areEqual(this.LIZ, c612180Nsz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c612180Nsz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c612180Nsz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c612180Nsz.LIZLLL) && Intrinsics.areEqual(this.LJ, c612180Nsz.LJ) && Intrinsics.areEqual(this.LJFF, c612180Nsz.LJFF) && Intrinsics.areEqual(this.LJI, c612180Nsz.LJI) && Intrinsics.areEqual(this.LJII, c612180Nsz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c612180Nsz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c612180Nsz.LJIIIZ) && this.LJIIJ == c612180Nsz.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c612180Nsz.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c612180Nsz.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c612180Nsz.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c612180Nsz.LJIILJJIL);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        WindowV2ProductItemDTO windowV2ProductItemDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (windowV2ProductItemDTO == null ? 0 : windowV2ProductItemDTO.hashCode())) * 31;
        List<C02M5> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        List<C0AQ6> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C086Y c086y = this.LJII;
        int iHashCode8 = (iHashCode7 + (c086y == null ? 0 : c086y.hashCode())) * 31;
        List<String> list3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.LJIIJ) * 31;
        C320090CZw c320090CZw = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (c320090CZw == null ? 0 : c320090CZw.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILJJIL;
        return iHashCode13 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "ECShopInnerFlowVideoDTO(videoCover=" + this.LIZ + ", videoPlayAddr=" + this.LIZIZ + ", product=" + this.LIZJ + ", commentTags=" + this.LIZLLL + ", shopName=" + this.LJ + ", shopBrandIcon=" + this.LJFF + ", comments=" + this.LJI + ", productCommentButton=" + this.LJII + ", recommendTag=" + this.LJIIIIZZ + ", description=" + this.LJIIIZ + ", type=" + this.LJIIJ + ", buyButton=" + this.LJIIJJI + ", buyShareId=" + this.LJIIL + ", title=" + this.LJIILIIL + ", content=" + this.LJIILJJIL + ')';
    }

    public final C320090CZw LIZ() {
        return this.LJIIJJI;
    }

    public final List<C02M5> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C0AQ6> LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIILJJIL;
    }

    public final List<String> LJ() {
        return this.LJIIIZ;
    }

    public final WindowV2ProductItemDTO LJFF() {
        return this.LIZJ;
    }

    public final C086Y LJI() {
        return this.LJII;
    }

    public final List<String> LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJIILIIL;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    public final ECUrlModel LJIIJJI() {
        return this.LIZ;
    }

    public final ECUrlModel LJIIL() {
        return this.LIZIZ;
    }

    public C612180Nsz() {
        this(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null);
    }

    public C612180Nsz(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, WindowV2ProductItemDTO windowV2ProductItemDTO, List<C02M5> list, String str, ECUrlModel eCUrlModel3, List<C0AQ6> list2, C086Y c086y, List<String> list3, List<String> list4, int i, C320090CZw c320090CZw, Integer num, String str2, String str3) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = windowV2ProductItemDTO;
        this.LIZLLL = list;
        this.LJ = str;
        this.LJFF = eCUrlModel3;
        this.LJI = list2;
        this.LJII = c086y;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = list4;
        this.LJIIJ = i;
        this.LJIIJJI = c320090CZw;
        this.LJIIL = num;
        this.LJIILIIL = str2;
        this.LJIILJJIL = str3;
    }
}
