package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class ECPromotionCampaign implements Serializable {

    @SerializedName("auction_info")
    public ECPromotionAuctionInfo auctionInfo;

    @SerializedName("campaign_type")
    public int campaignType;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("fake_sec_kill")
    public boolean fakeSecKill;

    @SerializedName("group_data")
    public ECPromotionCampaignGroup groupData;

    @SerializedName("is_preheat")
    public boolean isPreheat;

    @SerializedName("label")
    public String label;

    @SerializedName("left_stock")
    public long leftStock;

    @SerializedName("logical_clock")
    public long logicalClock;

    @SerializedName("regular_price")
    public long marketPrice;

    @SerializedName("max_price")
    public long maxPrice;

    @SerializedName("multi_group")
    public MultiGroupInfo multiGroupInfo;

    @SerializedName("pic")
    public String pic;

    @SerializedName("pre_sale_data")
    public ECPreSaleData preSaleData;

    @SerializedName("price")
    public long price;

    @SerializedName("price_header")
    public String priceHeader;

    @SerializedName("price_str")
    public String priceStr;

    @SerializedName("progress")
    public CampaignProgress progress;

    @SerializedName("progress_text")
    public String progressText;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("sec_icon")
    public String secIcon;

    @SerializedName("skill_icon")
    public ECUrlModel skillIcon;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("stock")
    public long stock;

    @SerializedName("style")
    public int style;

    @SerializedName("time_end_label")
    public String timeEndLabel;

    @SerializedName("time_start_label")
    public String timeStartLabel;

    @SerializedName("user_limit")
    public long userLimit;
}
