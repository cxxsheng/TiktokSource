package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECNAMallCardExtra implements Serializable {

    @SerializedName("bcm_data")
    public final Map<String, String> bcmData;

    @SerializedName("card_animation_type")
    public String cardAnimationType;

    @SerializedName("card_type")
    public final CardBusinessType cardBusinessType;

    @SerializedName("chip_view")
    public ChipViewConfig chipViewConfig;

    @SerializedName("gray_enable")
    public Boolean grayEnable;

    @SerializedName("image_config")
    public final ImageConfig imageConfig;

    @SerializedName("interactive_control")
    public final String interactiveControl;

    @SerializedName("preload_image")
    public final ImagePreloadConfig preloadConfig;

    @SerializedName("preload_images")
    public final String preloadConfigs;

    @SerializedName("product_ids")
    public final String productIds;

    @SerializedName("recommend_info")
    public String recommendInfo;

    @SerializedName("schema_map")
    public final Map<String, String> schemaMap;

    @SerializedName("slice_item_actions")
    public final String sliceActions;

    @SerializedName("slice_item_extra")
    public final String sliceItemExtra;

    @SerializedName("slice_item_states")
    public final String sliceItemStates;

    @SerializedName("slice_item_type")
    public String sliceItemType;

    public final Map<String, String> getBcmData() {
        return this.bcmData;
    }

    public final String getCardAnimationType() {
        return this.cardAnimationType;
    }

    public final CardBusinessType getCardBusinessType() {
        return this.cardBusinessType;
    }

    public final ChipViewConfig getChipViewConfig() {
        return this.chipViewConfig;
    }

    public final Boolean getGrayEnable() {
        return this.grayEnable;
    }

    public final ImageConfig getImageConfig() {
        return this.imageConfig;
    }

    public final String getInteractiveControl() {
        return this.interactiveControl;
    }

    public final ImagePreloadConfig getPreloadConfig() {
        return this.preloadConfig;
    }

    public final String getPreloadConfigs() {
        return this.preloadConfigs;
    }

    public final String getProductIds() {
        return this.productIds;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final Map<String, String> getSchemaMap() {
        return this.schemaMap;
    }

    public final String getSliceActions() {
        return this.sliceActions;
    }

    public final String getSliceItemExtra() {
        return this.sliceItemExtra;
    }

    public final String getSliceItemStates() {
        return this.sliceItemStates;
    }

    public final String getSliceItemType() {
        return this.sliceItemType;
    }

    public final void setCardAnimationType(String str) {
        this.cardAnimationType = str;
    }

    public final void setChipViewConfig(ChipViewConfig chipViewConfig) {
        this.chipViewConfig = chipViewConfig;
    }

    public final void setGrayEnable(Boolean bool) {
        this.grayEnable = bool;
    }

    public final void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }

    public final void setSliceItemType(String str) {
        this.sliceItemType = str;
    }
}
