package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MemberInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.TicketInfo;
import com.ss.android.ugc.aweme.live.model.CardAtmosphere;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseCardNearStoreInfo;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseChannelSale;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale;
import com.ss.android.ugc.aweme.live.model.Lottery;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343151Gh4 {

    @SerializedName("button_image_url")
    public final String LIZ;

    @SerializedName("card_id")
    public final String LIZIZ;

    @SerializedName("groupon_id")
    public final String LIZJ;

    @SerializedName("image_url")
    public final UrlModel LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("top_text")
    public final String LJFF;

    @SerializedName("source")
    public final String LJI;

    @SerializedName("price")
    public final String LJII;

    @SerializedName("web_url")
    public final String LJIIIIZZ;

    @SerializedName("lynx_url")
    public final String LJIIIZ;

    @SerializedName("flash_sale")
    public final GroupPurchaseFlashSale LJIIJ;

    @SerializedName("tips_image_url")
    public final String LJIIJJI;

    @SerializedName("stock")
    public final long LJIIL;

    @SerializedName("button_text")
    public final String LJIILIIL;

    @SerializedName("live_card_type")
    public final Integer LJIILJJIL;

    @SerializedName("near_store")
    public final GroupPurchaseCardNearStoreInfo LJIILL;

    @SerializedName("place_order_url")
    public final String LJIILLIIL;

    @SerializedName("sold_start_time")
    public final long LJIIZILJ;

    @SerializedName("sold_end_time")
    public final long LJIJ;

    @SerializedName("product_type")
    public int LJIJI;

    @SerializedName("product_bizline")
    public int LJIJJ;

    @SerializedName("consumption_times")
    public int LJIJJLI;

    @SerializedName("card_type_name")
    public String LJIL;

    @SerializedName("display_control")
    public DisplayControl LJJ;

    @SerializedName("ticket")
    public List<TicketInfo> LJJI;

    @SerializedName("cec_poi_info")
    public String LJJIFFI;

    @SerializedName("minus_sale")
    public GroupPurchaseMinusSale LJJII;

    @SerializedName("enter_type")
    public Integer LJJIII;

    @SerializedName("auth_type")
    public Integer LJJIIJ;

    @SerializedName("account_id")
    public Long LJJIIJZLJL;

    @SerializedName("member_info")
    public MemberInfo LJJIIZ;

    @SerializedName("card_atmosphere")
    public CardAtmosphere LJJIIZI;

    @SerializedName("track_params")
    public Map<String, ? extends Object> LJJIJ;

    @SerializedName("common_session")
    public Map<String, ? extends Object> LJJIJIIJI;

    @SerializedName("lottery")
    public Lottery LJJIJIIJIL;

    @SerializedName("activity_config")
    public final C965840b8F LJJIJIL;

    @SerializedName("image_tag_url")
    public String LJJIJL;

    @SerializedName("is_multiday_tour")
    public final Boolean LJJIJLIJ;

    @SerializedName("channel_sale")
    public GroupPurchaseChannelSale LJJIL;

    @SerializedName("draw_ticket_params")
    public DrawTicketParamsInfo LJJIZ;

    @SerializedName("biz_attrs")
    public final List<C953090ang> LJJJ;

    @SerializedName("bottom_price_btn_max_width")
    public final Double LJJJI;

    @SerializedName("product_reward_task_info")
    public final C1GMY LJJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2343151Gh4)) {
            return false;
        }
        C2343151Gh4 c2343151Gh4 = (C2343151Gh4) obj;
        return Intrinsics.areEqual(this.LIZ, c2343151Gh4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2343151Gh4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2343151Gh4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2343151Gh4.LIZLLL) && Intrinsics.areEqual(this.LJ, c2343151Gh4.LJ) && Intrinsics.areEqual(this.LJFF, c2343151Gh4.LJFF) && Intrinsics.areEqual(this.LJI, c2343151Gh4.LJI) && Intrinsics.areEqual(this.LJII, c2343151Gh4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2343151Gh4.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2343151Gh4.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2343151Gh4.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2343151Gh4.LJIIJJI) && this.LJIIL == c2343151Gh4.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c2343151Gh4.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2343151Gh4.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2343151Gh4.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c2343151Gh4.LJIILLIIL) && this.LJIIZILJ == c2343151Gh4.LJIIZILJ && this.LJIJ == c2343151Gh4.LJIJ && this.LJIJI == c2343151Gh4.LJIJI && this.LJIJJ == c2343151Gh4.LJIJJ && this.LJIJJLI == c2343151Gh4.LJIJJLI && Intrinsics.areEqual(this.LJIL, c2343151Gh4.LJIL) && Intrinsics.areEqual(this.LJJ, c2343151Gh4.LJJ) && Intrinsics.areEqual(this.LJJI, c2343151Gh4.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c2343151Gh4.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c2343151Gh4.LJJII) && Intrinsics.areEqual(this.LJJIII, c2343151Gh4.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c2343151Gh4.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c2343151Gh4.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c2343151Gh4.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c2343151Gh4.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c2343151Gh4.LJJIJ) && Intrinsics.areEqual(this.LJJIJIIJI, c2343151Gh4.LJJIJIIJI) && Intrinsics.areEqual(this.LJJIJIIJIL, c2343151Gh4.LJJIJIIJIL) && Intrinsics.areEqual(this.LJJIJIL, c2343151Gh4.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, c2343151Gh4.LJJIJL) && Intrinsics.areEqual(this.LJJIJLIJ, c2343151Gh4.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, c2343151Gh4.LJJIL) && Intrinsics.areEqual(this.LJJIZ, c2343151Gh4.LJJIZ) && Intrinsics.areEqual(this.LJJJ, c2343151Gh4.LJJJ) && Intrinsics.areEqual((Object) this.LJJJI, (Object) c2343151Gh4.LJJJI) && Intrinsics.areEqual(this.LJJJIL, c2343151Gh4.LJJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        GroupPurchaseFlashSale groupPurchaseFlashSale = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (groupPurchaseFlashSale == null ? 0 : groupPurchaseFlashSale.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode12 = str10 == null ? 0 : str10.hashCode();
        long j = this.LJIIL;
        int i = (((iHashCode11 + iHashCode12) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str11 = this.LJIILIIL;
        int iHashCode13 = (i + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        GroupPurchaseCardNearStoreInfo groupPurchaseCardNearStoreInfo = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (groupPurchaseCardNearStoreInfo == null ? 0 : groupPurchaseCardNearStoreInfo.hashCode())) * 31;
        String str12 = this.LJIILLIIL;
        int iHashCode16 = str12 == null ? 0 : str12.hashCode();
        long j2 = this.LJIIZILJ;
        int i2 = (((iHashCode15 + iHashCode16) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIJ;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIJI) * 31) + this.LJIJJ) * 31) + this.LJIJJLI) * 31;
        String str13 = this.LJIL;
        int iHashCode17 = (i3 + (str13 == null ? 0 : str13.hashCode())) * 31;
        DisplayControl displayControl = this.LJJ;
        int iHashCode18 = (iHashCode17 + (displayControl == null ? 0 : displayControl.hashCode())) * 31;
        List<TicketInfo> list = this.LJJI;
        int iHashCode19 = (iHashCode18 + (list == null ? 0 : list.hashCode())) * 31;
        String str14 = this.LJJIFFI;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        GroupPurchaseMinusSale groupPurchaseMinusSale = this.LJJII;
        int iHashCode21 = (iHashCode20 + (groupPurchaseMinusSale == null ? 0 : groupPurchaseMinusSale.hashCode())) * 31;
        Integer num2 = this.LJJIII;
        int iHashCode22 = (iHashCode21 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJJIIJ;
        int iHashCode23 = (iHashCode22 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.LJJIIJZLJL;
        int iHashCode24 = (iHashCode23 + (l == null ? 0 : l.hashCode())) * 31;
        MemberInfo memberInfo = this.LJJIIZ;
        int iHashCode25 = (iHashCode24 + (memberInfo == null ? 0 : memberInfo.hashCode())) * 31;
        CardAtmosphere cardAtmosphere = this.LJJIIZI;
        int iHashCode26 = (iHashCode25 + (cardAtmosphere == null ? 0 : cardAtmosphere.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LJJIJ;
        int iHashCode27 = (iHashCode26 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.LJJIJIIJI;
        int iHashCode28 = (iHashCode27 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Lottery lottery = this.LJJIJIIJIL;
        int iHashCode29 = (iHashCode28 + (lottery == null ? 0 : lottery.hashCode())) * 31;
        C965840b8F c965840b8F = this.LJJIJIL;
        int iHashCode30 = (iHashCode29 + (c965840b8F == null ? 0 : c965840b8F.hashCode())) * 31;
        String str15 = this.LJJIJL;
        int iHashCode31 = (iHashCode30 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Boolean bool = this.LJJIJLIJ;
        int iHashCode32 = (iHashCode31 + (bool == null ? 0 : bool.hashCode())) * 31;
        GroupPurchaseChannelSale groupPurchaseChannelSale = this.LJJIL;
        int iHashCode33 = (iHashCode32 + (groupPurchaseChannelSale == null ? 0 : groupPurchaseChannelSale.hashCode())) * 31;
        DrawTicketParamsInfo drawTicketParamsInfo = this.LJJIZ;
        int iHashCode34 = (iHashCode33 + (drawTicketParamsInfo == null ? 0 : drawTicketParamsInfo.hashCode())) * 31;
        List<C953090ang> list2 = this.LJJJ;
        int iHashCode35 = (iHashCode34 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Double d = this.LJJJI;
        int iHashCode36 = (iHashCode35 + (d == null ? 0 : d.hashCode())) * 31;
        C1GMY c1gmy = this.LJJJIL;
        return iHashCode36 + (c1gmy != null ? c1gmy.hashCode() : 0);
    }

    public final String toString() {
        return "GroupPurchaseCardRawData(buttonImageUrl=" + this.LIZ + ", cardId=" + this.LIZIZ + ", grouponId=" + this.LIZJ + ", imageUrl=" + this.LIZLLL + ", title=" + this.LJ + ", topText=" + this.LJFF + ", source=" + this.LJI + ", price=" + this.LJII + ", webUrl=" + this.LJIIIIZZ + ", lynxUrl=" + this.LJIIIZ + ", flashSale=" + this.LJIIJ + ", tipsImageUrl=" + this.LJIIJJI + ", stock=" + this.LJIIL + ", buttonText=" + this.LJIILIIL + ", liveCardType=" + this.LJIILJJIL + ", nearStore=" + this.LJIILL + ", placeOrderUrl=" + this.LJIILLIIL + ", soldStartTime=" + this.LJIIZILJ + ", soldEndTime=" + this.LJIJ + ", productType=" + this.LJIJI + ", productBizline=" + this.LJIJJ + ", consumptionTimes=" + this.LJIJJLI + ", cardTypeName=" + this.LJIL + ", displayControl=" + this.LJJ + ", tickets=" + this.LJJI + ", cecPoiInfo=" + this.LJJIFFI + ", minusSale=" + this.LJJII + ", enterType=" + this.LJJIII + ", authType=" + this.LJJIIJ + ", merchantAccountId=" + this.LJJIIJZLJL + ", memberInfo=" + this.LJJIIZ + ", cardAtmosphere=" + this.LJJIIZI + ", trackParams=" + this.LJJIJ + ", commonSession=" + this.LJJIJIIJI + ", lottery=" + this.LJJIJIIJIL + ", activityConfig=" + this.LJJIJIL + ", imageTagUrl=" + this.LJJIJL + ", isMultidayTour=" + this.LJJIJLIJ + ", channelSale=" + this.LJJIL + ", drawTicketParams=" + this.LJJIZ + ", attrInfoList=" + this.LJJJ + ", bottomPriceBtnMaxWidth=" + this.LJJJI + ", coinInfo=" + this.LJJJIL + ')';
    }

    public final C965840b8F LIZ() {
        return this.LJJIJIL;
    }

    public final Integer LIZIZ() {
        return this.LJJIIJ;
    }

    public final Double LIZJ() {
        return this.LJJJI;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final CardAtmosphere LJFF() {
        return this.LJJIIZI;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJJIFFI;
    }

    public final GroupPurchaseChannelSale LJIIIIZZ() {
        return this.LJJIL;
    }

    public final C1GMY LJIIIZ() {
        return this.LJJJIL;
    }

    public final Map<String, Object> LJIIJ() {
        return this.LJJIJIIJI;
    }

    public final int LJIIJJI() {
        return this.LJIJJLI;
    }

    public final DisplayControl LJIIL() {
        return this.LJJ;
    }

    public final DrawTicketParamsInfo LJIILIIL() {
        return this.LJJIZ;
    }

    public final Integer LJIILJJIL() {
        return this.LJJIII;
    }

    public final GroupPurchaseFlashSale LJIILL() {
        return this.LJIIJ;
    }

    public final String LJIILLIIL() {
        return this.LIZJ;
    }

    public final String LJIIZILJ() {
        return this.LJJIJL;
    }

    public final UrlModel LJIJ() {
        return this.LIZLLL;
    }

    public final Integer LJIJI() {
        return this.LJIILJJIL;
    }

    public final Lottery LJIJJ() {
        return this.LJJIJIIJIL;
    }

    public final String LJIJJLI() {
        return this.LJIIIZ;
    }

    public final MemberInfo LJIL() {
        return this.LJJIIZ;
    }

    public final Long LJJ() {
        return this.LJJIIJZLJL;
    }

    public final GroupPurchaseMinusSale LJJI() {
        return this.LJJII;
    }

    public final GroupPurchaseCardNearStoreInfo LJJIFFI() {
        return this.LJIILL;
    }

    public final String LJJII() {
        return this.LJIILLIIL;
    }

    public final String LJJIII() {
        return this.LJII;
    }

    public final int LJJIIJ() {
        return this.LJIJJ;
    }

    public final int LJJIIJZLJL() {
        return this.LJIJI;
    }

    public final long LJJIIZ() {
        return this.LJIJ;
    }

    public final long LJJIIZI() {
        return this.LJIIZILJ;
    }

    public final String LJJIJ() {
        return this.LJI;
    }

    public final long LJJIJIIJI() {
        return this.LJIIL;
    }

    public final List<TicketInfo> LJJIJIIJIL() {
        return this.LJJI;
    }

    public final String LJJIJIL() {
        return this.LJIIJJI;
    }

    public final String LJJIJL() {
        return this.LJFF;
    }

    public final Map<String, Object> LJJIJLIJ() {
        return this.LJJIJ;
    }

    public final String LJJIL() {
        return this.LJIIIIZZ;
    }

    public C2343151Gh4() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, 0, null, null, 0L, 0L, 0, 0, 0, null, null, null, null, null, 1, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJJIZ(CardAtmosphere cardAtmosphere) {
        this.LJJIIZI = cardAtmosphere;
    }

    public C2343151Gh4(String str, String str2, String str3, UrlModel urlModel, String str4, String str5, String str6, String str7, String str8, String str9, GroupPurchaseFlashSale groupPurchaseFlashSale, String str10, long j, String str11, Integer num, GroupPurchaseCardNearStoreInfo groupPurchaseCardNearStoreInfo, String str12, long j2, long j3, int i, int i2, int i3, String str13, DisplayControl displayControl, List<TicketInfo> list, String str14, GroupPurchaseMinusSale groupPurchaseMinusSale, Integer num2, Integer num3, Long l, MemberInfo memberInfo, CardAtmosphere cardAtmosphere, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Lottery lottery, C965840b8F c965840b8F, String str15, Boolean bool, GroupPurchaseChannelSale groupPurchaseChannelSale, DrawTicketParamsInfo drawTicketParamsInfo, List<C953090ang> list2, Double d, C1GMY c1gmy) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = urlModel;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = groupPurchaseFlashSale;
        this.LJIIJJI = str10;
        this.LJIIL = j;
        this.LJIILIIL = str11;
        this.LJIILJJIL = num;
        this.LJIILL = groupPurchaseCardNearStoreInfo;
        this.LJIILLIIL = str12;
        this.LJIIZILJ = j2;
        this.LJIJ = j3;
        this.LJIJI = i;
        this.LJIJJ = i2;
        this.LJIJJLI = i3;
        this.LJIL = str13;
        this.LJJ = displayControl;
        this.LJJI = list;
        this.LJJIFFI = str14;
        this.LJJII = groupPurchaseMinusSale;
        this.LJJIII = num2;
        this.LJJIIJ = num3;
        this.LJJIIJZLJL = l;
        this.LJJIIZ = memberInfo;
        this.LJJIIZI = cardAtmosphere;
        this.LJJIJ = map;
        this.LJJIJIIJI = map2;
        this.LJJIJIIJIL = lottery;
        this.LJJIJIL = c965840b8F;
        this.LJJIJL = str15;
        this.LJJIJLIJ = bool;
        this.LJJIL = groupPurchaseChannelSale;
        this.LJJIZ = drawTicketParamsInfo;
        this.LJJJ = list2;
        this.LJJJI = d;
        this.LJJJIL = c1gmy;
    }
}
