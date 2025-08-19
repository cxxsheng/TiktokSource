package com.bytedance.android.ec.model.promotion;

import X.C0OJO;
import X.C0OJP;
import X.C0OP6;
import android.text.TextUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.response.ECAddCartParams;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECFloatWindowInfo;
import com.bytedance.android.ec.model.response.ECGivenProductStruck;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPopExtendInfo;
import com.bytedance.android.ec.model.response.ECPriceDescription;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionBottomBanner;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.ECPromotionPopHeader;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.ECSalePointCarouselData;
import com.bytedance.android.ec.model.response.ECSkinData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class ECUIPromotion extends C0OP6 implements Serializable {
    public ECAddCartParams addCartParams;
    public int appType;

    @SerializedName("auction_atmosphere")
    public ECAuctionAtmosphere auctionAtmosphere;

    @SerializedName("auction_v2")
    public ECAuctionInfo auctionV2;

    @SerializedName("background_button_icon")
    public String backgroundButtonIcon;
    public ECPromotionBottomBanner bottomBanner;
    public long buttomIconWide;
    public String buttonLabel;
    public ECUICampaign campaign;
    public boolean canExplain;
    public int checkedIndex;
    public String commentaryVideoData;
    public String directlyJumpUrl;
    public ECPopExtendInfo extendInfo;
    public String findGoodsInfo;
    public String flashIcon;
    public ECPromotion.FlickerIcon flickerIconV2;
    public ECFloatWindowInfo floatWindowInfo;
    public String fragmentId;
    public ECGivenProductStruck givenProduct;
    public String gmv;
    public boolean hasCommentaryVideo;
    public boolean hideCart;
    public HotAtmosphereState hotAtmosphereState;
    public String imageUrl;
    public boolean inStock;
    public boolean isCampaign;
    public boolean isFromPlayback;
    public int labelColor;
    public String labelIcon;
    public long logicalClock;
    public String marketPrice;
    public String maxPrice;
    public String minPriceStr;
    public String normalBottonIcon;
    public String opType;
    public String openDetailButtonText;
    public String orderNum;
    public String orderUrl;
    public int overlayType;
    public int platform;
    public ECUrlModel platformAtmosphere;
    public ECPromotionPopHeader popHeader;
    public String price;
    public ECPriceDescription priceDescription;
    public String priceHeader;
    public int productKind;
    public Long productType;
    public DynamicRegion promotionHeader;
    public String qIvIcon;
    public ECSalePointCarouselData recommendPointData;
    public String replaceRelatedInfo;
    public ECPromotion.ReservationInfo reservationInfo;
    public long reserveMinPrice;
    public ECSalePointCarouselData salePointData;
    public List<String> shopSource;
    public String shortTitle;
    public long showPriority;
    public ECSkinData skinData;
    public ECUISmallPopCard smallPopCard;
    public String soldHint;
    public long soldNum;
    public Map<String, String> statusImgMap;
    public ECUrlModel statusImgUrl;
    public ECPromotionCartStepperInfo stepperInfo;
    public long stockNum;
    public String title;
    public String titleLabel;
    public ECUrlModel topIcon;

    @SerializedName("transparent_button_icon")
    public String transparentBottonIcon;
    public String upDesc;
    public String userNum;
    public boolean canSold = true;
    public String similarLabel = "";
    public Long exposureTime = 0L;
    public Long showTimestamp = 0L;
    public boolean needUpdate = false;
    public boolean hasShowHaveSeenLabel = false;
    public int newIronIndex = -1;
    public long liveRoomType = -1;
    public int roomType = -1;
    public long showDuration = 10;
    public ECCurrentPromotion.ECPublicArea publicArea = null;
    public boolean showSalePoint = false;
    public long carouselTime = 0;
    public String tabName = "default";
    public boolean isAuctionFast = false;
    public boolean isShowUserRightsTag = false;
    public boolean isShowSimulateTag = false;
    public boolean isShowPopCardRightSimulateTag = false;
    public boolean isShowPopCardProductTag = false;

    /* loaded from: classes51.dex */
    public static class AtmosphereTopState implements Serializable {
        public List<ECPromotionInterationData> interactionData;
        public boolean interactionFull;
    }

    public static int getECUIPromotionStatus(int i, boolean z, boolean z2) {
        if (i == 1) {
            return 4;
        }
        if (i == 2) {
            if (z) {
                return z2 ? 1 : 5;
            }
            return 2;
        }
        if (i == 7000) {
            return 7000;
        }
        if (i == 8000) {
            return 8000;
        }
        if (i == 9000) {
            return 9000;
        }
        if (i == 10000) {
            return 10000;
        }
        if (i == 10) {
            return 10;
        }
        if (i < 20000 || i > 29999) {
            return 3;
        }
        return i;
    }

    @Override // X.C0OP6
    public ECAuctionAtmosphere getAuctionAtmosphere() {
        return this.auctionAtmosphere;
    }

    @Override // X.C0OP6
    public ECAuctionInfo getAuctionV2() {
        return this.auctionV2;
    }

    @Override // X.C0OP6
    public ECUICampaign getCampaign() {
        return this.campaign;
    }

    @Override // X.C0OP6
    public String getCover() {
        return this.imageUrl;
    }

    public String getMarketPrice() {
        return this.marketPrice;
    }

    public String getMaxPrice() {
        return this.maxPrice;
    }

    public String getPriceHeader() {
        return this.priceHeader;
    }

    @Override // X.C0OP6
    public ECPromotionCartStepperInfo getStepperInfo() {
        return this.stepperInfo;
    }

    @Override // X.C0OP6
    /* renamed from: getTitle */
    public String mo264getTitle() {
        return this.title;
    }

    @Override // X.C0OP6
    public int getEcomGoodsStatus() {
        return getStatus();
    }

    public String getImageUrl() {
        String str = this.imageUrl;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C0OP6
    /* renamed from: getPrice */
    public String mo263getPrice() {
        String str = this.price;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static class HotAtmosphereState implements Serializable {
        public boolean hasShown;
        public boolean isFold;
        public int lastNum;
        public int lastType;

        public void reset() {
            this.hasShown = false;
            this.lastNum = 0;
            this.isFold = false;
            this.lastType = 0;
        }
    }

    public Integer getCampaignType() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null) {
            return Integer.valueOf(campaign.campaignType);
        }
        return null;
    }

    public boolean isActivity() {
        if (getCampaign() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isAuction() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isAuction()) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isAuctionV2() {
        if (getAuctionV2() != null) {
            return true;
        }
        return false;
    }

    public boolean isBlocked() {
        if (getStatus() == 4) {
            return true;
        }
        return false;
    }

    public boolean isCampaignActive() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.inCampaignTime()) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isCrossborderProduct() {
        if (this.productKind == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isFlash() {
        return !TextUtils.isEmpty(this.flashIcon);
    }

    public boolean isHourArrivedRoom() {
        if (this.roomType == 2) {
            return true;
        }
        return false;
    }

    public boolean isLimitBuy() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isLimitBuy()) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isLottery() {
        if (getLotteryInfo() != null) {
            return true;
        }
        return false;
    }

    public boolean isOnExplain() {
        if (getExplainType() == 1 || getExplainType() == 2) {
            return true;
        }
        return false;
    }

    public boolean isOnTopExplain() {
        if (getExplainType() == 2) {
            return true;
        }
        return false;
    }

    public boolean isPreheat() {
        if (getStatus() == 7000) {
            return true;
        }
        return false;
    }

    public boolean isPriceDeduce() {
        if (getStatus() == 9000) {
            return true;
        }
        return false;
    }

    public boolean isPromotionNoStock() {
        if (getStatus() == 2) {
            return true;
        }
        return false;
    }

    public boolean shouldShowFindSimilarWithOtherStore() {
        if (getStatus() == 10) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean canShowAddCart() {
        if (!this.hideCart && !isFindGoods() && !shouldShowFindSimilar()) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public Integer getCampainExtraType() {
        ECUICampaign campaign = getCampaign();
        if (isAuction() && campaign != null) {
            return Integer.valueOf(campaign.auctionInfo.getBizId());
        }
        return null;
    }

    public String getLotteryElasticTitleText() {
        if (isScarceLottery()) {
            String scarceLotteryElasticTitle = getLotteryInfo().getScarceLotteryElasticTitle();
            if (!TextUtils.isEmpty(scarceLotteryElasticTitle)) {
                return scarceLotteryElasticTitle;
            }
            return null;
        }
        return null;
    }

    public boolean isCommonLottery() {
        if (getLotteryInfo() != null && !getLotteryInfo().isScarceLottery()) {
            return true;
        }
        return false;
    }

    public boolean isFindGoods() {
        Long l = this.productType;
        if (l != null && l.longValue() == 19) {
            return true;
        }
        return false;
    }

    public boolean isGoodsSubsidy() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isGoodsSubsidy().booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isInsuranceOrSaveRoom() {
        long j = this.liveRoomType;
        if (j != 1 && j != 2) {
            return false;
        }
        return true;
    }

    public boolean isInvalid() {
        if (getStatus() >= 20000 && getStatus() <= 29999) {
            return true;
        }
        return false;
    }

    public boolean isNormalProduct() {
        Long l = this.productType;
        if (l != null && l.longValue() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0OP6
    public boolean isPreSale() {
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isPreSale().booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isPromotionRemoved() {
        if (getStatus() != 4 && getStatus() != 3) {
            return false;
        }
        return true;
    }

    public boolean isScarceLottery() {
        if (getLotteryInfo() != null && getLotteryInfo().isScarceLottery()) {
            return true;
        }
        return false;
    }

    public boolean isScarceLotteryFinish() {
        if (getLotteryInfo() != null && getLotteryInfo().isScarceLottery() && getLotteryInfo().isScarceLotteryFinish()) {
            return true;
        }
        return false;
    }

    public Boolean isSecKill() {
        boolean z;
        ECUICampaign campaign = getCampaign();
        if (campaign != null && campaign.isSecKill().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean shouldCheckIfNotOnSale() {
        if (getJumpDestination() != null && getJumpDestination().getButton() == 7) {
            return true;
        }
        return false;
    }

    public boolean shouldShowGivenProduct() {
        if (this.givenProduct != null && isOnTopExplain() && isOnSale()) {
            return true;
        }
        return false;
    }

    public String getBorderImageUrl() {
        List<ECRitTag> listSafeGetTags;
        if (getRitTag() != null && (listSafeGetTags = safeGetTags("live_room_product_border")) != null && !listSafeGetTags.isEmpty()) {
            return listSafeGetTags.get(0).getFirstIconUrl();
        }
        return null;
    }

    public boolean shouldShowSimulateTag() {
        List<ECRitTag> listSafeGetTags;
        if (getRitTag() == null || (listSafeGetTags = safeGetTags("live_room_good_list_stimulate")) == null || listSafeGetTags.isEmpty() || listSafeGetTags.get(0).getFirstIconUrl() == null || listSafeGetTags.get(0).getFirstText() == null) {
            return false;
        }
        return true;
    }

    public boolean shouldShowUserRightsTag() {
        List<ECRitTag> listSafeGetTags;
        if (getRitTag() == null || (listSafeGetTags = safeGetTags("live_room_good_list_user_right")) == null || listSafeGetTags.isEmpty() || listSafeGetTags.get(0).getFirstText() == null) {
            return false;
        }
        return true;
    }

    public void tryToUpdateIronIndexAndResetAskExplainInfo() {
        int i = this.newIronIndex;
        if (i > -1 && i != getIronIndex()) {
            setIronIndex(this.newIronIndex);
            this.newIronIndex = -1;
        }
        if (isOnExplain() && getAskExplainInfo() != null && getAskExplainInfo().needResetAckExplainStatus()) {
            getAskExplainInfo().resetAckExplainStatus();
        }
    }

    public String getCampaignSubType() {
        ECUICampaign campaign = getCampaign();
        if (isAuction() && campaign != null) {
            if (campaign.auctionInfo.getStatus() != null) {
                return campaign.auctionInfo.getStatus().toString();
            }
            return "";
        }
        ECPromotion.ReservationInfo reservationInfo = this.reservationInfo;
        if (reservationInfo != null) {
            int i = reservationInfo.hasReserved;
            if (i != 0) {
                if (i == 1) {
                    return "reserved";
                }
                return null;
            }
            return "wait_reserve";
        }
        if (campaign != null && campaign.style == 10) {
            return "sale";
        }
        if (isSecKill().booleanValue()) {
            return "shop";
        }
        if (isGoodsSubsidy()) {
            return "platform";
        }
        return null;
    }

    public ECSalePointCarouselData getRealSalePointCarouselData() {
        ECSalePointCarouselData eCSalePointCarouselData = this.salePointData;
        if (eCSalePointCarouselData != null && eCSalePointCarouselData.getData() != null && !isOnTopExplain()) {
            ECSalePointCarouselData eCSalePointCarouselData2 = new ECSalePointCarouselData(this.salePointData.getCarouselTime(), new ArrayList(), this.salePointData.getLeftIcon());
            for (ECCarouselData eCCarouselData : this.salePointData.getData()) {
                if (eCCarouselData.getType() == 1 || eCCarouselData.getType() == 5 || eCCarouselData.getType() == 6) {
                    eCSalePointCarouselData2.getData().add(eCCarouselData);
                }
            }
            return eCSalePointCarouselData2;
        }
        return this.salePointData;
    }

    @Override // X.C0OP6
    public String getLabelNameLive() {
        String str;
        List<ECRitTag> listSafeGetTags;
        List<ECRitTag> listSafeGetTags2;
        String str2;
        List<ECRitTag> listSafeGetTags3;
        List<ECRitTag> listSafeGetTags4;
        HashSet hashSet = new HashSet();
        if (isPopCard()) {
            if (this.isShowPopCardRightSimulateTag && (listSafeGetTags4 = safeGetTags("live_room_pop_biz_under")) != null) {
                Iterator<ECRitTag> it = listSafeGetTags4.iterator();
                while (it.hasNext()) {
                    addTagToSet(hashSet, it.next().getLabelName());
                }
            }
            if (this.isShowPopCardProductTag && getRitTag() != null && (listSafeGetTags3 = safeGetTags("live_room_product_title_before")) != null && !listSafeGetTags3.isEmpty()) {
                addTagToSet(hashSet, listSafeGetTags3.get(0).getLabelName());
            }
            Map<String, C0OJP> blockTag = getBlockTag();
            if (blockTag != null) {
                C0OJP c0ojp = blockTag.get("live_room_product_title_before");
                if (c0ojp != null) {
                    Iterator<C0OJO> it2 = c0ojp.LIZ.iterator();
                    while (it2.hasNext()) {
                        addTagToSet(hashSet, it2.next().LIZIZ);
                    }
                }
                C0OJP c0ojp2 = blockTag.get("live_room_pop_biz_under");
                if (c0ojp2 != null) {
                    Iterator<C0OJO> it3 = c0ojp2.LIZ.iterator();
                    while (it3.hasNext()) {
                        addTagToSet(hashSet, it3.next().LIZIZ);
                    }
                }
            }
            ECPromotion.FlickerIcon flickerIcon = this.flickerIconV2;
            if (flickerIcon != null && (str2 = flickerIcon.eventTag) != null && !TextUtils.isEmpty(str2)) {
                addTagToSet(hashSet, this.flickerIconV2.eventTag);
            }
            if (!TextUtils.isEmpty(getLiveLabelNameFromEventParams())) {
                addTagToSet(hashSet, getLiveLabelNameFromEventParams());
            }
            return tagSetToString(hashSet);
        }
        if (this.isShowUserRightsTag && getRitTag() != null && (listSafeGetTags2 = safeGetTags("live_room_good_list_user_right")) != null) {
            for (ECRitTag eCRitTag : listSafeGetTags2) {
                if (!TextUtils.isEmpty(eCRitTag.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag.getLabelName());
                }
            }
        }
        if (this.isShowSimulateTag && getRitTag() != null && (listSafeGetTags = safeGetTags("live_room_good_list_stimulate")) != null) {
            for (ECRitTag eCRitTag2 : listSafeGetTags) {
                if (!TextUtils.isEmpty(eCRitTag2.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag2.getLabelName());
                }
            }
        }
        if (getRitTag() != null && safeGetTags("live_room_product_title_before") != null) {
            for (ECRitTag eCRitTag3 : safeGetTags("live_room_product_title_before")) {
                if (!TextUtils.isEmpty(eCRitTag3.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag3.getLabelName());
                }
            }
        }
        if (getHasFlagShopTag()) {
            addTagToSet(hashSet, "flagship_shop");
        }
        List<String> promotionListHeaderLabelNames = getPromotionListHeaderLabelNames();
        if (promotionListHeaderLabelNames != null) {
            for (String str3 : promotionListHeaderLabelNames) {
                if (!TextUtils.isEmpty(str3)) {
                    addTagToSet(hashSet, str3);
                }
            }
        }
        if (!TextUtils.isEmpty(getLiveLabelNameFromEventParams())) {
            addTagToSet(hashSet, getLiveLabelNameFromEventParams());
        }
        ECPromotion.FlickerIcon flickerIcon2 = this.flickerIconV2;
        if (flickerIcon2 != null && !TextUtils.isEmpty(flickerIcon2.eventTag)) {
            hashSet.add(this.flickerIconV2.eventTag);
        }
        ECSalePointCarouselData realSalePointCarouselData = getRealSalePointCarouselData();
        if (realSalePointCarouselData != null && realSalePointCarouselData.getData() != null) {
            for (ECCarouselData eCCarouselData : realSalePointCarouselData.getData()) {
                if (eCCarouselData.getEventParam() != null && (str = eCCarouselData.getEventParam().get("label_name_live")) != null) {
                    hashSet.add(str);
                }
            }
        }
        return tagSetToString(hashSet);
    }

    @Override // X.C0OP6
    public void setCover(String str) {
        this.imageUrl = str;
    }

    public void setNeedUpdateIronIndex(int i) {
        this.newIronIndex = i;
    }

    @Override // X.C0OP6
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // X.C0OP6
    public void updateHotAtmosphere(ECHotAtmosphere eCHotAtmosphere) {
        setHotAtmosphere(eCHotAtmosphere);
    }

    public void setShowSalePoint(Boolean bool) {
        this.showSalePoint = bool.booleanValue();
    }

    @Override // X.C0OP6
    public boolean containsIconTag(String str) {
        ECPromotion.FlickerIcon flickerIcon = this.flickerIconV2;
        if (flickerIcon != null && TextUtils.equals(flickerIcon.eventTag, str)) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public void copyIconDataFromPromotion(C0OP6 c0op6) {
        if (c0op6 instanceof ECUIPromotion) {
            this.flickerIconV2 = ((ECUIPromotion) c0op6).flickerIconV2;
        }
    }

    private List<ECRitTag> safeGetTags(String str) {
        Map<String, List<ECRitTag>> ritTag;
        if (str == null || TextUtils.isEmpty(str) || (ritTag = getRitTag()) == null) {
            return null;
        }
        return ritTag.get(str);
    }

    public void setIsInsurance(Map<String, String> map) {
        if (map != null && TextUtils.equals(map.get("insurance_commodity_flag"), ProfileManager.VERSION)) {
            setInsuranceProduct(true);
        } else {
            setInsuranceProduct(false);
        }
    }

    public void setCampaign(ECUICampaign eCUICampaign) {
        this.campaign = eCUICampaign;
        if (eCUICampaign != null) {
            if (eCUICampaign.isGroup().booleanValue()) {
                this.price = eCUICampaign.price;
                return;
            }
            if (eCUICampaign.isPreheat().booleanValue()) {
                this.price = eCUICampaign.price;
                this.maxPrice = eCUICampaign.maxPrice;
                this.priceHeader = eCUICampaign.priceHeader;
                this.marketPrice = eCUICampaign.marketPrice;
                return;
            }
            this.priceHeader = eCUICampaign.priceHeader;
        }
    }

    public void updateStatus(boolean z, boolean z2) {
        this.inStock = z;
        this.canSold = z2;
        if (getStatus() == 1 || getStatus() == 5 || getStatus() == 2) {
            if (z) {
                if (z2) {
                    setStatus(1);
                    return;
                } else {
                    setStatus(5);
                    return;
                }
            }
            setStatus(2);
        }
    }
}
