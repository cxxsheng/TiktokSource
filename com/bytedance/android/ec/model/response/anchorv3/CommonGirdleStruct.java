package com.bytedance.android.ec.model.response.anchorv3;

import X.C341480DKd;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommonGirdleStruct implements Serializable {
    public static final C341480DKd Companion = new Object() { // from class: X.0DKd
    };

    @SerializedName("bg_picture")
    public final ECUrlModel background;

    @SerializedName("discount_price_desc")
    public final String discountPriceDesc;

    @SerializedName("effective_price_desc")
    public final String effectivePriceDesc;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("header_text")
    public final String headerText;

    @SerializedName("bg_left_picture")
    public final ECUrlModel leftBackground;

    @SerializedName("bg_mid_picture")
    public final ECUrlModel midBackground;

    @SerializedName("price_desc")
    public final String priceDesc;

    @SerializedName("regular_price_desc")
    public final String regularPriceDesc;

    @SerializedName("bg_right_picture")
    public final ECUrlModel rightBackground;

    @SerializedName("server_time")
    public final Long serverTime;

    @SerializedName("type")
    public final long type;

    public final CommonGirdleStruct copy(long j, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, ECUrlModel eCUrlModel3, ECUrlModel eCUrlModel4, String str, String str2, String str3, String str4, String str5, Long l, Long l2) {
        return new CommonGirdleStruct(j, eCUrlModel, eCUrlModel2, eCUrlModel3, eCUrlModel4, str, str2, str3, str4, str5, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonGirdleStruct)) {
            return false;
        }
        CommonGirdleStruct commonGirdleStruct = (CommonGirdleStruct) obj;
        return this.type == commonGirdleStruct.type && Intrinsics.areEqual(this.background, commonGirdleStruct.background) && Intrinsics.areEqual(this.leftBackground, commonGirdleStruct.leftBackground) && Intrinsics.areEqual(this.midBackground, commonGirdleStruct.midBackground) && Intrinsics.areEqual(this.rightBackground, commonGirdleStruct.rightBackground) && Intrinsics.areEqual(this.effectivePriceDesc, commonGirdleStruct.effectivePriceDesc) && Intrinsics.areEqual(this.discountPriceDesc, commonGirdleStruct.discountPriceDesc) && Intrinsics.areEqual(this.regularPriceDesc, commonGirdleStruct.regularPriceDesc) && Intrinsics.areEqual(this.priceDesc, commonGirdleStruct.priceDesc) && Intrinsics.areEqual(this.headerText, commonGirdleStruct.headerText) && Intrinsics.areEqual(this.endTime, commonGirdleStruct.endTime) && Intrinsics.areEqual(this.serverTime, commonGirdleStruct.serverTime);
    }

    public int hashCode() {
        long j = this.type;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        ECUrlModel eCUrlModel = this.background;
        int iHashCode = (i + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.leftBackground;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.midBackground;
        int iHashCode3 = (iHashCode2 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        ECUrlModel eCUrlModel4 = this.rightBackground;
        int iHashCode4 = (iHashCode3 + (eCUrlModel4 == null ? 0 : eCUrlModel4.hashCode())) * 31;
        String str = this.effectivePriceDesc;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.discountPriceDesc;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.regularPriceDesc;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.priceDesc;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headerText;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.endTime;
        int iHashCode10 = (iHashCode9 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.serverTime;
        return iHashCode10 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "CommonGirdleStruct(type=" + this.type + ", background=" + this.background + ", leftBackground=" + this.leftBackground + ", midBackground=" + this.midBackground + ", rightBackground=" + this.rightBackground + ", effectivePriceDesc=" + this.effectivePriceDesc + ", discountPriceDesc=" + this.discountPriceDesc + ", regularPriceDesc=" + this.regularPriceDesc + ", priceDesc=" + this.priceDesc + ", headerText=" + this.headerText + ", endTime=" + this.endTime + ", serverTime=" + this.serverTime + ')';
    }

    public final ECUrlModel getBackground() {
        return this.background;
    }

    public final String getDiscountPriceDesc() {
        return this.discountPriceDesc;
    }

    public final String getEffectivePriceDesc() {
        return this.effectivePriceDesc;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final ECUrlModel getLeftBackground() {
        return this.leftBackground;
    }

    public final ECUrlModel getMidBackground() {
        return this.midBackground;
    }

    public final String getPriceDesc() {
        return this.priceDesc;
    }

    public final String getRegularPriceDesc() {
        return this.regularPriceDesc;
    }

    public final ECUrlModel getRightBackground() {
        return this.rightBackground;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final long getType() {
        return this.type;
    }

    public CommonGirdleStruct(long j, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, ECUrlModel eCUrlModel3, ECUrlModel eCUrlModel4, String str, String str2, String str3, String str4, String str5, Long l, Long l2) {
        this.type = j;
        this.background = eCUrlModel;
        this.leftBackground = eCUrlModel2;
        this.midBackground = eCUrlModel3;
        this.rightBackground = eCUrlModel4;
        this.effectivePriceDesc = str;
        this.discountPriceDesc = str2;
        this.regularPriceDesc = str3;
        this.priceDesc = str4;
        this.headerText = str5;
        this.endTime = l;
        this.serverTime = l2;
    }
}
