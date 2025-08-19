package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SkuTermInfo implements Serializable {

    @SerializedName("anchor_id")
    public final Integer anchorId;

    @SerializedName("biz_type")
    public final String bizType;

    @SerializedName("credit_tip")
    public final String creditTip;

    @SerializedName("item_details")
    public final List<Object> itemDetails;

    @SerializedName("item_list")
    public final List<SkuTermInfoItem> itemList;

    @SerializedName("material_no")
    public final String materialNo;

    @SerializedName("plan_no")
    public final String planNo;

    @SerializedName("resource_no")
    public final String resourceNo;

    @SerializedName("selectable")
    public final Boolean selectable;

    @SerializedName("selection_tip")
    public final String selectionTip;

    @SerializedName("show_flag")
    public final Boolean showFlag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Integer getAnchorId() {
        return this.anchorId;
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getCreditTip() {
        return this.creditTip;
    }

    public final List<Object> getItemDetails() {
        return this.itemDetails;
    }

    public final List<SkuTermInfoItem> getItemList() {
        return this.itemList;
    }

    public final String getMaterialNo() {
        return this.materialNo;
    }

    public final String getPlanNo() {
        return this.planNo;
    }

    public final String getResourceNo() {
        return this.resourceNo;
    }

    public final Boolean getSelectable() {
        return this.selectable;
    }

    public final String getSelectionTip() {
        return this.selectionTip;
    }

    public final Boolean getShowFlag() {
        return this.showFlag;
    }

    public final String getTitle() {
        return this.title;
    }
}
