package com.bytedance.android.ec.model.promotion;

import X.C23582095t;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.CampaignProgress;
import com.bytedance.android.ec.model.response.CountDown;
import com.bytedance.android.ec.model.response.ECPreSaleData;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.MultiGroupInfo;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ECUICampaign implements Serializable {
    public ECPromotionAuctionInfo auctionInfo;
    public int campaignType;
    public long endTime;
    public boolean fakeSecKill;
    public ECUIPingGroup groupData;
    public boolean isPreheat;
    public String label;
    public long leftStock;
    public long logicalClock;
    public String marketPrice;
    public String maxPrice;
    public MultiGroupInfo multiGroupInfo;
    public long originPrice;
    public String pic;
    public ECPreSaleData preSaleData;
    public String price;
    public String priceHeader;
    public String priceStr;
    public CampaignProgress progress;
    public long progressEndTime;
    public String progressText;
    public String secIcon;
    public ECUrlModel skillIcon;
    public long startTime;
    public long stock;
    public int style;
    public String timeEndLabel;
    public String timeStartLabel;

    public boolean isCampaignNotStarted() {
        if (this.startTime > SystemClock.elapsedRealtime()) {
            return true;
        }
        return false;
    }

    public boolean isLimitQuantityBuy() {
        if (this.campaignType == Campaign.LIMIT_QUANTITY_BUY.getRaw()) {
            return true;
        }
        return false;
    }

    public boolean isLimitTimeBuy() {
        if (this.campaignType == Campaign.LIMIT_BUY.getRaw()) {
            return true;
        }
        return false;
    }

    public boolean inCampaignForetime() {
        if (SystemClock.elapsedRealtime() < this.startTime && this.isPreheat) {
            return true;
        }
        return false;
    }

    public boolean inCampaignTime() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime >= this.startTime && jElapsedRealtime <= this.endTime) {
            return true;
        }
        return false;
    }

    public boolean isAuction() {
        if (this.campaignType == Campaign.AUCTION.getRaw() && this.auctionInfo != null) {
            return true;
        }
        return false;
    }

    public Boolean isCampaign() {
        boolean z;
        if (this.campaignType == Campaign.SECKILL.getRaw()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isGoodsSubsidy() {
        boolean z;
        if (this.campaignType == Campaign.PLATFORM.getRaw()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isGroup() {
        boolean z;
        if (inCampaignTime() && this.campaignType == Campaign.GROUP.getRaw() && this.groupData != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isInSecKillOrLimitBuy() {
        boolean z = true;
        if ((this.campaignType != Campaign.SECKILL.getRaw() || this.fakeSecKill) && this.campaignType != Campaign.LIMIT_BUY.getRaw()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isLimitBuy() {
        String str;
        if (this.campaignType == Campaign.LIMIT_BUY.getRaw() && (str = this.progressText) != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public Boolean isPreSale() {
        boolean z;
        if (this.campaignType == Campaign.PRE_SALE.getRaw() && this.preSaleData != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isPreheat() {
        boolean z;
        if (this.campaignType == Campaign.PREHEAT.getRaw()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean isRealSeckill() {
        /*
            r2 = this;
            int r1 = r2.campaignType
            com.bytedance.android.ec.model.promotion.Campaign r0 = com.bytedance.android.ec.model.promotion.Campaign.SECKILL
            int r0 = r0.getRaw()
            if (r1 != r0) goto L1e
            boolean r0 = r2.fakeSecKill
            r1 = 1
            if (r0 == r1) goto L1e
            java.lang.String r0 = r2.progressText
            if (r0 == 0) goto L1e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1e
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1e:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.model.promotion.ECUICampaign.isRealSeckill():java.lang.Boolean");
    }

    public Boolean isSecKill() {
        boolean z;
        if (this.campaignType == Campaign.SECKILL.getRaw()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isShopVipProduct() {
        boolean z;
        if (this.campaignType == Campaign.SHOP_VIP_PRODUCT.getRaw()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean shouldShowLimitBuy() {
        if (isLimitBuy()) {
            if (inCampaignTime() || inCampaignForetime()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean shouldShowLimitBuyV2() {
        if (isLimitTimeBuy()) {
            if (inCampaignTime() || inCampaignForetime()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean shouldUpdateCampaign() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.endTime >= jElapsedRealtime && jElapsedRealtime <= this.startTime) {
            return false;
        }
        return true;
    }

    public Boolean isMultiGroupBuy() {
        boolean z;
        MultiGroupInfo multiGroupInfo;
        if (inCampaignTime() && this.campaignType == Campaign.MULTI_GROUP_BUY.getRaw() && (multiGroupInfo = this.multiGroupInfo) != null && multiGroupInfo.getSkuIsGroupBuying().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static long getProgressEndTime(CampaignProgress campaignProgress) {
        CountDown countDown;
        if (campaignProgress == null || (countDown = campaignProgress.getCountDown()) == null) {
            return 0L;
        }
        return (SystemClock.elapsedRealtime() + (countDown.getEndTime() * 1000)) - (countDown.getServerTime() * 1000);
    }

    public static ECUICampaign convertCampaign(ECPromotionCampaign eCPromotionCampaign, long j) {
        return convertCampaign(eCPromotionCampaign, j, 0L);
    }

    public static ECUICampaign convertCampaign(ECPromotionCampaign eCPromotionCampaign, long j, long j2) {
        if (eCPromotionCampaign == null) {
            return null;
        }
        ECUICampaign eCUICampaign = new ECUICampaign();
        eCUICampaign.label = eCPromotionCampaign.label;
        eCUICampaign.price = C23582095t.LIZ(eCPromotionCampaign.price);
        eCUICampaign.priceStr = eCPromotionCampaign.priceStr;
        eCUICampaign.originPrice = eCPromotionCampaign.price;
        eCUICampaign.pic = eCPromotionCampaign.pic;
        if (j2 <= 0) {
            j2 = SystemClock.elapsedRealtime();
        }
        long j3 = j * 1000;
        eCUICampaign.startTime = ((eCPromotionCampaign.startTime * 1000) + j2) - j3;
        eCUICampaign.endTime = (j2 + (eCPromotionCampaign.endTime * 1000)) - j3;
        eCUICampaign.timeStartLabel = eCPromotionCampaign.timeStartLabel;
        eCUICampaign.timeEndLabel = eCPromotionCampaign.timeEndLabel;
        eCUICampaign.stock = eCPromotionCampaign.stock;
        eCUICampaign.leftStock = eCPromotionCampaign.leftStock;
        eCUICampaign.progressText = eCPromotionCampaign.progressText;
        eCUICampaign.maxPrice = C23582095t.LIZ(eCPromotionCampaign.maxPrice);
        eCUICampaign.secIcon = eCPromotionCampaign.secIcon;
        eCUICampaign.skillIcon = eCPromotionCampaign.skillIcon;
        eCUICampaign.campaignType = eCPromotionCampaign.campaignType;
        CampaignProgress campaignProgress = eCPromotionCampaign.progress;
        eCUICampaign.progress = campaignProgress;
        eCUICampaign.progressEndTime = getProgressEndTime(campaignProgress);
        eCUICampaign.isPreheat = eCPromotionCampaign.isPreheat;
        if (eCPromotionCampaign.groupData != null) {
            eCUICampaign.groupData = new ECUIPingGroup();
            if (eCPromotionCampaign.groupData.getAvatarList() != null && eCPromotionCampaign.groupData.getAvatarList().size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : eCPromotionCampaign.groupData.getAvatarList()) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
                eCUICampaign.groupData.setAvatarList(arrayList);
            }
            eCUICampaign.groupData.setGroupId(eCPromotionCampaign.groupData.getGroupId());
            eCUICampaign.groupData.setGroupLabel(eCPromotionCampaign.groupData.getGroupLabel());
            eCUICampaign.groupData.setButtonText(eCPromotionCampaign.groupData.getButtonText());
            eCUICampaign.groupData.setGroupSize(eCPromotionCampaign.groupData.getGroupSize());
            eCUICampaign.groupData.setJoined(eCPromotionCampaign.groupData.getJoined());
            eCUICampaign.groupData.setEndTime(Long.valueOf(eCUICampaign.endTime));
            eCUICampaign.groupData.setPersent(eCPromotionCampaign.groupData.getPersent());
        }
        eCUICampaign.preSaleData = eCPromotionCampaign.preSaleData;
        eCUICampaign.marketPrice = C23582095t.LIZ(eCPromotionCampaign.marketPrice);
        eCUICampaign.priceHeader = eCPromotionCampaign.priceHeader;
        eCUICampaign.auctionInfo = eCPromotionCampaign.auctionInfo;
        long j4 = eCPromotionCampaign.logicalClock;
        eCUICampaign.logicalClock = j4;
        eCUICampaign.style = eCPromotionCampaign.style;
        eCUICampaign.fakeSecKill = eCPromotionCampaign.fakeSecKill;
        if (j4 > 0) {
            ECTimeUtil.updateServerTime(j4);
        }
        eCUICampaign.multiGroupInfo = eCPromotionCampaign.multiGroupInfo;
        return eCUICampaign;
    }
}
