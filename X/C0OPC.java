package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPC {

    @SerializedName("event_item_type")
    public final String LIZ;

    @SerializedName("product_id")
    public final String LIZIZ;

    @SerializedName("promotion_id")
    public final String LIZJ;

    @SerializedName("status")
    public final Integer LIZLLL;

    @SerializedName("event_params")
    public final Map<String, String> LJ;

    @SerializedName("standard_event_track")
    public final StandardEventTrack LJFF;

    @SerializedName("channel_id")
    public final String LJI;

    @SerializedName("channel_type")
    public final Integer LJII;

    @SerializedName("scheme")
    public final String LJIIIIZZ;

    @SerializedName("shop_id")
    public final String LJIIIZ;

    @SerializedName("leaf_category")
    public final String LJIIJ;

    @SerializedName("detail_cover")
    public final ECUrlModel LJIIJJI;

    @SerializedName("cover")
    public final String LJIIL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIILIIL;

    @SerializedName("single_sku")
    public final boolean LJIILJJIL;

    @SerializedName("biz_identity")
    public String LJIILL;

    @SerializedName("check_callback")
    public String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OPC)) {
            return false;
        }
        C0OPC c0opc = (C0OPC) obj;
        return Intrinsics.areEqual(this.LIZ, c0opc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0opc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0opc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0opc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0opc.LJ) && Intrinsics.areEqual(this.LJFF, c0opc.LJFF) && Intrinsics.areEqual(this.LJI, c0opc.LJI) && Intrinsics.areEqual(this.LJII, c0opc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0opc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0opc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0opc.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0opc.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0opc.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0opc.LJIILIIL) && this.LJIILJJIL == c0opc.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c0opc.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0opc.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        StandardEventTrack standardEventTrack = this.LJFF;
        int iHashCode6 = (iHashCode5 + (standardEventTrack == null ? 0 : standardEventTrack.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode14 = (((iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        String str10 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILLIIL;
        return iHashCode15 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "ECLiveHybridPromotion(eventItemType=" + this.LIZ + ", productId=" + this.LIZIZ + ", promotionId=" + this.LIZJ + ", status=" + this.LIZLLL + ", eventParams=" + this.LJ + ", standardEventTrack=" + this.LJFF + ", channelId=" + this.LJI + ", channelType=" + this.LJII + ", scheme=" + this.LJIIIIZZ + ", shopId=" + this.LJIIIZ + ", leafCategory=" + this.LJIIJ + ", detailCover=" + this.LJIIJJI + ", cover=" + this.LJIIL + ", title=" + this.LJIILIIL + ", singleSku=" + this.LJIILJJIL + ", bizIdentity=" + this.LJIILL + ", checkCallback=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C0OPC() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null);
    }

    public final C0OP6 LIZIZ(C0OP6 c0op6) {
        int iIntValue;
        if (c0op6 == null) {
            c0op6 = new C0OQ1(this.LJIIL, this.LJIILIIL);
        }
        c0op6.setEventItemType(this.LIZ);
        String str = this.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c0op6.setProductId(str);
        String str3 = this.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        c0op6.setPromotionId(str3);
        Integer num = this.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c0op6.setStatus(iIntValue);
        c0op6.setEventParams(this.LJ);
        c0op6.setStandardEventTrack(this.LJFF);
        c0op6.setChannelId(this.LJI);
        c0op6.setChannelType(this.LJII);
        c0op6.setScheme(this.LJIIIIZZ);
        String str4 = this.LJIIIZ;
        if (str4 != null) {
            str2 = str4;
        }
        c0op6.setShopId(str2);
        c0op6.setLeafCategory(this.LJIIJ);
        c0op6.setDetailCover(this.LJIIJJI);
        c0op6.setSingleSku(this.LJIILJJIL);
        c0op6.setBizIdentity(this.LJIILL);
        c0op6.setCheckCallback(this.LJIILLIIL);
        return c0op6;
    }

    public C0OPC(String str, String str2, String str3, Integer num, Map<String, String> map, StandardEventTrack standardEventTrack, String str4, Integer num2, String str5, String str6, String str7, ECUrlModel eCUrlModel, String str8, String str9, boolean z, String str10, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = map;
        this.LJFF = standardEventTrack;
        this.LJI = str4;
        this.LJII = num2;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = eCUrlModel;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = z;
        this.LJIILL = str10;
        this.LJIILLIIL = str11;
    }
}
