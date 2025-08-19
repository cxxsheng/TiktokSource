package com.bytedance.android.ec.model.sku;

import java.io.Serializable;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuExtraData implements Serializable {
    public Map<String, ? extends Object> addCartTrackMeta;
    public final String brandVerified;
    public final String goodsType;
    public final String hasReplay;
    public final String isAuthenticInsure;
    public final boolean isCrossborderProduct;
    public final String labelName;
    public final String labelNameLive;
    public final String marketChannel;
    public final String productTypeVerified;
    public final String sourcePage;
    public final String transitionTrackerData;
    public final String withVideo;

    public final Map<String, Object> getAddCartTrackMeta() {
        return this.addCartTrackMeta;
    }

    public final String getBrandVerified() {
        return this.brandVerified;
    }

    public final String getGoodsType() {
        return this.goodsType;
    }

    public final String getHasReplay() {
        return this.hasReplay;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final String getLabelNameLive() {
        return this.labelNameLive;
    }

    public final String getMarketChannel() {
        return this.marketChannel;
    }

    public final String getProductTypeVerified() {
        return this.productTypeVerified;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getTransitionTrackerData() {
        return this.transitionTrackerData;
    }

    public final String getWithVideo() {
        return this.withVideo;
    }

    public final String isAuthenticInsure() {
        return this.isAuthenticInsure;
    }

    public final boolean isCrossborderProduct() {
        return this.isCrossborderProduct;
    }

    public SkuExtraData() {
        this(null, null, false, null, null, null, null, null, null, null, null, null, null);
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_type_verified", this.productTypeVerified);
        jSONObject.put("brand_verified", this.brandVerified);
        jSONObject.put("is_cross_border_product", this.isCrossborderProduct);
        jSONObject.put("goods_type", this.goodsType);
        jSONObject.put("is_authentic_insure", this.isAuthenticInsure);
        jSONObject.put("label_name", this.labelName);
        jSONObject.put("label_name_live", this.labelNameLive);
        jSONObject.put("has_replay", this.hasReplay);
        jSONObject.put("source_page", this.sourcePage);
        jSONObject.put("with_video", this.withVideo);
        jSONObject.put("market_channel", this.marketChannel);
        jSONObject.put("transition_tracker_data", this.transitionTrackerData);
        return jSONObject;
    }

    public final void setAddCartTrackMeta(Map<String, ? extends Object> map) {
        this.addCartTrackMeta = map;
    }

    public SkuExtraData(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Map<String, ? extends Object> map) {
        this.productTypeVerified = str;
        this.brandVerified = str2;
        this.isCrossborderProduct = z;
        this.goodsType = str3;
        this.isAuthenticInsure = str4;
        this.labelName = str5;
        this.labelNameLive = str6;
        this.hasReplay = str7;
        this.sourcePage = str8;
        this.withVideo = str9;
        this.marketChannel = str10;
        this.transitionTrackerData = str11;
        this.addCartTrackMeta = map;
    }
}
