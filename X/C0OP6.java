package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.promotion.ECUIActivity;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig;
import com.bytedance.android.ec.model.response.ECAtmosphere;
import com.bytedance.android.ec.model.response.ECAtmosphereItem;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.response.ECCategoryData;
import com.bytedance.android.ec.model.response.ECCombination;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECJumpDestination;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OP6, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0OP6 {
    public static final C0OQ6 Companion = new Object() { // from class: X.0OQ6
    };
    public ECUIActivity activity;
    public int applyCoupon;
    public ECUIAskExplainInfo askExplainInfo;
    public ECAtmosphere atmosphere;
    public ECUIPromotion.AtmosphereTopState atmosphereHeaderState;
    public ECPromotionAuctionInfo auctionInfo;

    @SerializedName("background")
    public ECCurrentPromotion.PopBackground background;
    public List<PromotionBenefitLabel> benefitLabels;
    public String bizIdentity;
    public Map<String, C0OJP> blockTag;
    public boolean canAddShopCart;
    public ECCategoryData categoryData;
    public String channelId;
    public Integer channelType;
    public String checkCallback;
    public ECCombination combination;
    public String costPrice;
    public String couponMinPrice;
    public ECUrlModel detailCover;
    public int dynamicRecommendIndex;
    public C624140OTh dynamicSlot;
    public String ecomGroupType;
    public String eventItemType;
    public String eventLabel;
    public Map<String, String> eventParams;
    public int explainType;
    public volatile Map<String, String> extraEventParams;
    public JSONObject extraTransmissibleLogParams;
    public int flashType;
    public boolean forcePriceModule;
    public String hasDiscountPrice;
    public boolean hasFlagShopTag;
    public boolean hasPriceModule;
    public ECHotAtmosphere hotAtmosphere;
    public int ironIndex;
    public boolean isInsuranceProduct;
    public boolean isMultiGroupBuy;
    public boolean isPopCard;
    public boolean isRelatedInfo;
    public boolean isShowCombination;
    public ECJumpDestination jumpDestination;
    public String leafCategory;
    public String liveLabelNameFromEventParams;
    public int localNum;
    public String logid;
    public ECUILotteryInfo lotteryInfo;
    public String originId;
    public String originType;
    public DynamicRegion promotionBottom;
    public List<String> promotionListHeaderLabelNames;
    public int realIndex;
    public String realPrice;
    public Map<String, ? extends List<ECRitTag>> ritTag;
    public String scheme;
    public String showNotice;
    public boolean singleSku;
    public StandardEventTrack standardEventTrack;
    public int status;
    public int ultimateBuyType;

    @SerializedName("up_icon_tag_track")
    public RitTagTrack upIconTagTrack;
    public String promotionId = "";
    public String productId = "";
    public String shopId = "";
    public final ECUIPromotionClientData clientData = new ECUIPromotionClientData();
    public String trackExtra = "{}";
    public String currentLabel = "";

    public boolean canShowAddCart() {
        return false;
    }

    public boolean containsIconTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return false;
    }

    public void copyIconDataFromPromotion(C0OP6 promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
    }

    public ECAuctionAtmosphere getAuctionAtmosphere() {
        return null;
    }

    public ECAuctionInfo getAuctionV2() {
        return null;
    }

    public ECUICampaign getCampaign() {
        return null;
    }

    public Integer getCampainExtraType() {
        return null;
    }

    public String getCover() {
        return "";
    }

    public int getEcomGoodsStatus() {
        return 0;
    }

    public String getLabelNameLive() {
        return "";
    }

    /* renamed from: getPrice */
    public String mo263getPrice() {
        return "";
    }

    public ECPromotionCartStepperInfo getStepperInfo() {
        return null;
    }

    /* renamed from: getTitle */
    public String mo264getTitle() {
        return null;
    }

    public boolean isAuction() {
        return false;
    }

    public boolean isAuctionV2() {
        return false;
    }

    public boolean isCrossborderProduct() {
        return false;
    }

    public boolean isFlash() {
        return false;
    }

    public boolean isLottery() {
        return false;
    }

    public boolean isPreSale() {
        return false;
    }

    public void setCover(String cover) {
        Intrinsics.checkNotNullParameter(cover, "cover");
    }

    public void setTitle(String str) {
    }

    public void updateHotAtmosphere(ECHotAtmosphere eCHotAtmosphere) {
    }

    public void updateV2AuctionAtmosphere(ECAuctionAtmosphere atmosphere) {
        Intrinsics.checkNotNullParameter(atmosphere, "atmosphere");
    }

    public void updateV2AuctionInfo(ECAuctionInfo auction) {
        Intrinsics.checkNotNullParameter(auction, "auction");
    }

    public final ECUIActivity getActivity() {
        return this.activity;
    }

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final ECUIAskExplainInfo getAskExplainInfo() {
        return this.askExplainInfo;
    }

    public final ECAtmosphere getAtmosphere() {
        return this.atmosphere;
    }

    public final ECUIPromotion.AtmosphereTopState getAtmosphereHeaderState() {
        return this.atmosphereHeaderState;
    }

    public final ECPromotionAuctionInfo getAuctionInfo() {
        return this.auctionInfo;
    }

    public final ECCurrentPromotion.PopBackground getBackground() {
        return this.background;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.benefitLabels;
    }

    public final String getBizIdentity() {
        return this.bizIdentity;
    }

    public final Map<String, C0OJP> getBlockTag() {
        return this.blockTag;
    }

    public final boolean getCanAddShopCart() {
        return this.canAddShopCart;
    }

    public final ECCategoryData getCategoryData() {
        return this.categoryData;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getCheckCallback() {
        return this.checkCallback;
    }

    public final ECUIPromotionClientData getClientData() {
        return this.clientData;
    }

    public final ECCombination getCombination() {
        return this.combination;
    }

    public final String getCostPrice() {
        return this.costPrice;
    }

    public final String getCouponMinPrice() {
        return this.couponMinPrice;
    }

    public final String getCurrentLabel() {
        return this.currentLabel;
    }

    public final ECUrlModel getDetailCover() {
        return this.detailCover;
    }

    public final int getDynamicRecommendIndex() {
        return this.dynamicRecommendIndex;
    }

    public final C624140OTh getDynamicSlot() {
        return this.dynamicSlot;
    }

    public final String getEcomGroupType() {
        return this.ecomGroupType;
    }

    public final String getEventItemType() {
        return this.eventItemType;
    }

    public final String getEventLabel() {
        return this.eventLabel;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final int getExplainType() {
        return this.explainType;
    }

    public final Map<String, String> getExtraEventParams() {
        return this.extraEventParams;
    }

    public final JSONObject getExtraTransmissibleLogParams() {
        return this.extraTransmissibleLogParams;
    }

    public final int getFlashType() {
        return this.flashType;
    }

    public final boolean getForcePriceModule() {
        return this.forcePriceModule;
    }

    public final String getHasDiscountPrice() {
        return this.hasDiscountPrice;
    }

    public final boolean getHasFlagShopTag() {
        return this.hasFlagShopTag;
    }

    public final boolean getHasPriceModule() {
        return this.hasPriceModule;
    }

    public final ECHotAtmosphere getHotAtmosphere() {
        return this.hotAtmosphere;
    }

    public final int getIronIndex() {
        return this.ironIndex;
    }

    public final ECJumpDestination getJumpDestination() {
        return this.jumpDestination;
    }

    public final String getLeafCategory() {
        return this.leafCategory;
    }

    public final String getLiveLabelNameFromEventParams() {
        return this.liveLabelNameFromEventParams;
    }

    public final int getLocalNum() {
        return this.localNum;
    }

    public final String getLogid() {
        return this.logid;
    }

    public final ECUILotteryInfo getLotteryInfo() {
        return this.lotteryInfo;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final DynamicRegion getPromotionBottom() {
        return this.promotionBottom;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final List<String> getPromotionListHeaderLabelNames() {
        return this.promotionListHeaderLabelNames;
    }

    public final int getRealIndex() {
        return this.realIndex;
    }

    public final String getRealPrice() {
        return this.realPrice;
    }

    public final Map<String, List<ECRitTag>> getRitTag() {
        return this.ritTag;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShowNotice() {
        return this.showNotice;
    }

    public final boolean getSingleSku() {
        return this.singleSku;
    }

    public final StandardEventTrack getStandardEventTrack() {
        return this.standardEventTrack;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final int getUltimateBuyType() {
        return this.ultimateBuyType;
    }

    public final RitTagTrack getUpIconTagTrack() {
        return this.upIconTagTrack;
    }

    public final boolean isInsuranceProduct() {
        return this.isInsuranceProduct;
    }

    public final boolean isMultiGroupBuy() {
        return this.isMultiGroupBuy;
    }

    public final boolean isPopCard() {
        return this.isPopCard;
    }

    public final boolean isRelatedInfo() {
        return this.isRelatedInfo;
    }

    public final boolean isShowCombination() {
        return this.isShowCombination;
    }

    public final JSONObject getTransmissibleJson() {
        return getTransmissibleJson(true);
    }

    public final boolean isDynamicRecommended() {
        if (this.dynamicRecommendIndex > 0) {
            return true;
        }
        return false;
    }

    public final boolean isOnSale() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public final ECUIPromotion.AtmosphereTopState getAtmosphereHeaderStateOrDefault() {
        if (this.atmosphereHeaderState == null) {
            this.atmosphereHeaderState = new ECUIPromotion.AtmosphereTopState();
        }
        return this.atmosphereHeaderState;
    }

    public final int getHotAtmosphereSaleNum() {
        ECHotAtmosphere eCHotAtmosphere = this.hotAtmosphere;
        if (eCHotAtmosphere != null) {
            return eCHotAtmosphere.getNumInt();
        }
        return 0;
    }

    public final String getHotSaleTypeStr() {
        String typeStr;
        ECHotAtmosphere eCHotAtmosphere = this.hotAtmosphere;
        if (eCHotAtmosphere == null || (typeStr = eCHotAtmosphere.getTypeStr()) == null) {
            return "";
        }
        return typeStr;
    }

    public final String getLiveProductType() {
        int i = this.flashType;
        if (i == 1) {
            return "buynow_all";
        }
        if (i == 2) {
            return "buynow_part";
        }
        return null;
    }

    public final boolean isOnExplaining() {
        int i = this.explainType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final boolean isOnTopExplaining() {
        if (this.explainType == 2) {
            return true;
        }
        return false;
    }

    public final boolean shouldShowStepper() {
        if (getStepperInfo() != null) {
            return true;
        }
        return false;
    }

    public final String getBaseVerifiedCategory() {
        ECRitTag baseSelection = getBaseSelection();
        if (baseSelection != null && baseSelection.getTrackTag() != null) {
            return baseSelection.getTrackTag();
        }
        return "";
    }

    public final String getGroupId() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isGroup().booleanValue()) {
            return campaign.groupData.getGroupId();
        }
        return null;
    }

    public final String getIsGroupBuying() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isGroup().booleanValue() && campaign.inCampaignTime()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final Map<String, String> getNewUserActivity() {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.eventParams;
        if (map2 != null) {
            String str = map2.get("new_user_activity");
            String str2 = map2.get("new_user_activity_id");
            if (str != null && str2 != null) {
                map.put("new_user_activity", str);
                map.put("new_user_activity_id", str2);
            }
        }
        return map;
    }

    public final String getUniTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.promotionId);
        sb.append(this.explainType);
        return StringBuilderCache.release(sb);
    }

    public final boolean isDiscountPrice() {
        Integer intOrNull;
        String str = this.hasDiscountPrice;
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final void processEventParams() {
        Map<String, String> map = this.eventParams;
        if (map != null) {
            this.liveLabelNameFromEventParams = map.remove("label_name_live");
            map.remove("v3_events_additions");
            map.remove("entrance_info");
        }
    }

    public final boolean canShowHotAtmosphere() {
        ECHotAtmosphere eCHotAtmosphere;
        if ((isOnTopExplaining() && ((!isFlash() || this.isPopCard) && isOnSale() && (eCHotAtmosphere = this.hotAtmosphere) != null && eCHotAtmosphere.type != 0)) || isAuction()) {
            return true;
        }
        return false;
    }

    public final boolean canShowOtherAtmosphere() {
        ECAtmosphere eCAtmosphere;
        List<ECAtmosphereItem> atmosphereItems;
        if ((!isOnTopExplaining() || ((isFlash() && !this.isPopCard) || !isOnSale() || (eCAtmosphere = this.atmosphere) == null || (atmosphereItems = eCAtmosphere.getAtmosphereItems()) == null || atmosphereItems.isEmpty())) && !isAuction()) {
            return false;
        }
        return true;
    }

    public final ECRitTag getBaseSelection() {
        List<ECRitTag> list;
        Map<String, ? extends List<ECRitTag>> map = this.ritTag;
        if (map != null && (list = map.get("live_room_product_title_before")) != null) {
            for (ECRitTag eCRitTag : list) {
                if (eCRitTag.getTagId() != null && Intrinsics.areEqual(eCRitTag.getTagId(), "101")) {
                    return eCRitTag;
                }
            }
            return null;
        }
        return null;
    }

    public final String getInventoryStatus() {
        int i = this.status;
        if (i == 1) {
            return "0";
        }
        if (i == 2) {
            return ProfileManager.VERSION;
        }
        if (i == 5) {
            return "2";
        }
        if (i != 4 && i != 3) {
            if (i != 7000 && i != 8000) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return "4";
        }
        return "3";
    }

    public final boolean isAutoApplyCoupon() {
        try {
            String str = this.couponMinPrice;
            if (str == null) {
                str = "0";
            }
            if (Integer.parseInt(str) / 100 <= Float.parseFloat(mo263getPrice())) {
                if (1 != this.applyCoupon) {
                    return false;
                }
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.mo.pro17.ecb4", "isautapp1cou1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return false;
    }

    public final boolean shouldShowFindSimilar() {
        ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig;
        int i = this.status;
        if ((i != 2 && i != 5 && i != 3) || isOnExplaining() || (eCUIPromotionLiveListConfig = this.clientData.LJII) == null || !eCUIPromotionLiveListConfig.getShouldShowFindSimilar()) {
            return false;
        }
        return true;
    }

    public final String getTrackLabelName() {
        List<ECRitTag> listEmptyList;
        C0OJP c0ojp;
        List<C0OJO> list;
        StringBuilder sb = new StringBuilder();
        Map<String, C0OJP> map = this.blockTag;
        if (map != null && (c0ojp = map.get("live_room_product_title_before")) != null && (list = c0ojp.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((C0OJO) it.next()).LIZIZ;
                if (str != null && str.length() > 0) {
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        Map<String, ? extends List<ECRitTag>> map2 = this.ritTag;
        if (map2 != null && map2.get("live_room_product_title_before") != null) {
            Map<String, ? extends List<ECRitTag>> map3 = this.ritTag;
            if (map3 == null || (listEmptyList = map3.get("live_room_product_title_before")) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<ECRitTag> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                String labelName = it2.next().getLabelName();
                if (!TextUtils.isEmpty(labelName)) {
                    sb.append(labelName);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0) {
            sb.delete(sb.length() - 1, sb.length());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setActivity(ECUIActivity eCUIActivity) {
        this.activity = eCUIActivity;
    }

    public final void setApplyCoupon(int i) {
        this.applyCoupon = i;
    }

    public final void setAskExplainInfo(ECUIAskExplainInfo eCUIAskExplainInfo) {
        this.askExplainInfo = eCUIAskExplainInfo;
    }

    public final void setAtmosphere(ECAtmosphere eCAtmosphere) {
        this.atmosphere = eCAtmosphere;
    }

    public final void setAtmosphereHeaderState(ECUIPromotion.AtmosphereTopState atmosphereTopState) {
        this.atmosphereHeaderState = atmosphereTopState;
    }

    public final void setAuctionInfo(ECPromotionAuctionInfo eCPromotionAuctionInfo) {
        this.auctionInfo = eCPromotionAuctionInfo;
    }

    public final void setBackground(ECCurrentPromotion.PopBackground popBackground) {
        this.background = popBackground;
    }

    public final void setBenefitLabels(List<PromotionBenefitLabel> list) {
        this.benefitLabels = list;
    }

    public final void setBizIdentity(String str) {
        this.bizIdentity = str;
    }

    public final void setBlockTag(Map<String, C0OJP> map) {
        this.blockTag = map;
    }

    public final void setCanAddShopCart(boolean z) {
        this.canAddShopCart = z;
    }

    public final void setCategoryData(ECCategoryData eCCategoryData) {
        this.categoryData = eCCategoryData;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setCheckCallback(String str) {
        this.checkCallback = str;
    }

    public final void setCombination(ECCombination eCCombination) {
        this.combination = eCCombination;
    }

    public final void setCostPrice(String str) {
        this.costPrice = str;
    }

    public final void setCouponMinPrice(String str) {
        this.couponMinPrice = str;
    }

    public final void setDetailCover(ECUrlModel eCUrlModel) {
        this.detailCover = eCUrlModel;
    }

    public final void setDynamicRecommendIndex(int i) {
        this.dynamicRecommendIndex = i;
    }

    public final void setDynamicSlot(C624140OTh c624140OTh) {
        this.dynamicSlot = c624140OTh;
    }

    public final void setEcomGroupType(String str) {
        this.ecomGroupType = str;
    }

    public final void setEventItemType(String str) {
        this.eventItemType = str;
    }

    public final void setEventLabel(String str) {
        this.eventLabel = str;
    }

    public final void setEventParams(Map<String, String> map) {
        this.eventParams = map;
    }

    public final void setExplainType(int i) {
        this.explainType = i;
    }

    public final void setExtraEventParams(Map<String, String> map) {
        this.extraEventParams = map;
    }

    public final void setExtraTransmissibleLogParams(JSONObject jSONObject) {
        this.extraTransmissibleLogParams = jSONObject;
    }

    public final void setFlashType(int i) {
        this.flashType = i;
    }

    public final void setForcePriceModule(boolean z) {
        this.forcePriceModule = z;
    }

    public final void setHasDiscountPrice(String str) {
        this.hasDiscountPrice = str;
    }

    public final void setHasFlagShopTag(boolean z) {
        this.hasFlagShopTag = z;
    }

    public final void setHasPriceModule(boolean z) {
        this.hasPriceModule = z;
    }

    public final void setHotAtmosphere(ECHotAtmosphere eCHotAtmosphere) {
        this.hotAtmosphere = eCHotAtmosphere;
    }

    public final void setInsuranceProduct(boolean z) {
        this.isInsuranceProduct = z;
    }

    public final void setIronIndex(int i) {
        this.ironIndex = i;
    }

    public final void setJumpDestination(ECJumpDestination eCJumpDestination) {
        this.jumpDestination = eCJumpDestination;
    }

    public final void setLeafCategory(String str) {
        this.leafCategory = str;
    }

    public final void setLiveLabelNameFromEventParams(String str) {
        this.liveLabelNameFromEventParams = str;
    }

    public final void setLocalNum(int i) {
        this.localNum = i;
    }

    public final void setLogid(String str) {
        this.logid = str;
    }

    public final void setLotteryInfo(ECUILotteryInfo eCUILotteryInfo) {
        this.lotteryInfo = eCUILotteryInfo;
    }

    public final void setMultiGroupBuy(boolean z) {
        this.isMultiGroupBuy = z;
    }

    public final void setOriginId(String str) {
        this.originId = str;
    }

    public final void setOriginType(String str) {
        this.originType = str;
    }

    public final void setPopCard(boolean z) {
        this.isPopCard = z;
    }

    public final void setPromotionBottom(DynamicRegion dynamicRegion) {
        this.promotionBottom = dynamicRegion;
    }

    public final void setPromotionListHeaderLabelNames(List<String> list) {
        this.promotionListHeaderLabelNames = list;
    }

    public final void setRealIndex(int i) {
        this.realIndex = i;
    }

    public final void setRealPrice(String str) {
        this.realPrice = str;
    }

    public final void setRelatedInfo(boolean z) {
        this.isRelatedInfo = z;
    }

    public final void setRitTag(Map<String, ? extends List<ECRitTag>> map) {
        this.ritTag = map;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setShowCombination(boolean z) {
        this.isShowCombination = z;
    }

    public final void setShowNotice(String str) {
        this.showNotice = str;
    }

    public final void setSingleSku(boolean z) {
        this.singleSku = z;
    }

    public final void setStandardEventTrack(StandardEventTrack standardEventTrack) {
        this.standardEventTrack = standardEventTrack;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUltimateBuyType(int i) {
        this.ultimateBuyType = i;
    }

    public final void setUpIconTagTrack(RitTagTrack ritTagTrack) {
        this.upIconTagTrack = ritTagTrack;
    }

    public final void setCurrentLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentLabel = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.promotionId = str;
    }

    public final void setShopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shopId = str;
    }

    public final void setTrackExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trackExtra = str;
    }

    public final String tagSetToString(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        if (set != null) {
            for (String str : set) {
                if (sb.length() > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(str);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final JSONObject getTransmissibleJson(boolean z) throws JSONException {
        String str;
        int i;
        Integer numValueOf;
        String activityId;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.extraTransmissibleLogParams;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObject2.opt(next));
                }
            }
            for (Map.Entry<String, String> entry : getNewUserActivity().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("inventory_status", getInventoryStatus());
            jSONObject.put("real_price", this.realPrice);
            jSONObject.put("cost_price", this.costPrice);
            jSONObject.put("list_num", this.ironIndex);
            jSONObject.put("promotion_id", this.promotionId);
            if (this.isShowCombination) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_exist_matching_button", str);
            if (isLottery()) {
                ECUILotteryInfo eCUILotteryInfo = this.lotteryInfo;
                Integer numValueOf2 = null;
                if (eCUILotteryInfo != null) {
                    numValueOf = Integer.valueOf(eCUILotteryInfo.getLotteryType());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("lottery_type", numValueOf);
                ECUILotteryInfo eCUILotteryInfo2 = this.lotteryInfo;
                if (eCUILotteryInfo2 != null) {
                    activityId = eCUILotteryInfo2.getActivityId();
                } else {
                    activityId = null;
                }
                jSONObject.put("lottery_activity_id", activityId);
                ECUILotteryInfo eCUILotteryInfo3 = this.lotteryInfo;
                if (eCUILotteryInfo3 != null) {
                    numValueOf2 = Integer.valueOf(eCUILotteryInfo3.getUserActivityStatus());
                }
                jSONObject.put("lottery_status", numValueOf2);
            }
            Map<String, String> map = this.eventParams;
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (canShowHotAtmosphere()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_hot_sale", i);
            if (z) {
                jSONObject.put("hot_sale_num", getHotAtmosphereSaleNum());
            }
            jSONObject.put("hot_sale_type", getHotSaleTypeStr());
            C0OM2 c0om2 = this.clientData.LJI;
            if (c0om2 != null) {
                String str2 = c0om2.LIZ;
                if (str2 != null) {
                    jSONObject.put("live_tab_id", str2);
                }
                String str3 = c0om2.LIZIZ;
                if (str3 != null) {
                    jSONObject.put("tab_type", str3);
                }
                String str4 = c0om2.LIZJ;
                if (str4 != null) {
                    jSONObject.put("tab_rank", str4);
                    return jSONObject;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.mo.pro17.ecb4", "gtra11j", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final void addTagToSet(Set<String> set, String tagStr) {
        Intrinsics.checkNotNullParameter(set, "set");
        Intrinsics.checkNotNullParameter(tagStr, "tagStr");
        if (TextUtils.isEmpty(tagStr)) {
            return;
        }
        for (String str : (String[]) StringsKt__StringsKt.split$default((CharSequence) tagStr, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0])) {
            if (!TextUtils.isEmpty(str)) {
                set.add(str);
            }
        }
    }

    public final synchronized void appendExtraEventParams(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap map = new HashMap();
        Map<String, String> map2 = this.extraEventParams;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put(key, value);
        this.extraEventParams = map;
    }
}
