package com.bytedance.android.ec.model.response.anchorv3;

import X.C338830D9y;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionProductLogisticsStruct implements Serializable {
    public static final C338830D9y Companion = new Object() { // from class: X.0D9y
    };

    @SerializedName("arrive_icon")
    public final ECUrlModel arriveIcon;

    @SerializedName("arrive_time")
    public final Integer arriveTime;

    @SerializedName("delivery_delay_desc")
    public final String deliveryDelaySec;

    @SerializedName("extra_log")
    public final String extraLog;

    @SerializedName("fast_dispatch")
    public final Integer fastDispatch;

    @SerializedName("logistic_lines")
    public final List<LogisticLineDTO> logisticLines;

    @SerializedName("logistic_text")
    public final List<String> logisticText;

    @SerializedName("middle_text")
    public final String middleText;

    @SerializedName("post_fee")
    public final Integer postFee;

    @SerializedName("presell_delay_desc")
    public final String preSellDelaySec;

    @SerializedName("prefix_icon")
    public final ECUrlModel prefixIcon;

    @SerializedName("receive_addr")
    public final PromotionReceiveAddrStruct receiveAddrInfo;

    public final ECUrlModel getArriveIcon() {
        return this.arriveIcon;
    }

    public final Integer getArriveTime() {
        return this.arriveTime;
    }

    public final String getDeliveryDelaySec() {
        return this.deliveryDelaySec;
    }

    public final String getExtraLog() {
        return this.extraLog;
    }

    public final Integer getFastDispatch() {
        return this.fastDispatch;
    }

    public final List<LogisticLineDTO> getLogisticLines() {
        return this.logisticLines;
    }

    public final List<String> getLogisticText() {
        return this.logisticText;
    }

    public final String getMiddleText() {
        return this.middleText;
    }

    public final Integer getPostFee() {
        return this.postFee;
    }

    public final String getPreSellDelaySec() {
        return this.preSellDelaySec;
    }

    public final ECUrlModel getPrefixIcon() {
        return this.prefixIcon;
    }

    public final PromotionReceiveAddrStruct getReceiveAddrInfo() {
        return this.receiveAddrInfo;
    }
}
