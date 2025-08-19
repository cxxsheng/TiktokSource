package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionPreSale implements Serializable {

    @SerializedName("button_prefix")
    public String buttonPrefix;

    @SerializedName("delivery_info")
    public String deliveryInfo;

    @SerializedName("delivery_info_prefix")
    public String deliveryInfoPrefix;

    @SerializedName("delivery_time")
    public long deliveryTime;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("end_time_text")
    public String endTimeText;

    @SerializedName("server_time")
    public long serverTime;

    public final PromotionPreSale copy(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        return new PromotionPreSale(j, j2, j3, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionPreSale)) {
            return false;
        }
        PromotionPreSale promotionPreSale = (PromotionPreSale) obj;
        return this.deliveryTime == promotionPreSale.deliveryTime && this.serverTime == promotionPreSale.serverTime && this.endTime == promotionPreSale.endTime && Intrinsics.areEqual(this.endTimeText, promotionPreSale.endTimeText) && Intrinsics.areEqual(this.deliveryInfoPrefix, promotionPreSale.deliveryInfoPrefix) && Intrinsics.areEqual(this.deliveryInfo, promotionPreSale.deliveryInfo) && Intrinsics.areEqual(this.buttonPrefix, promotionPreSale.buttonPrefix);
    }

    public int hashCode() {
        long j = this.deliveryTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.serverTime;
        long j3 = this.endTime;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.endTimeText;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deliveryInfoPrefix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryInfo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonPrefix;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionPreSale(deliveryTime=");
        sb.append(this.deliveryTime);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", endTimeText=");
        sb.append(this.endTimeText);
        sb.append(", deliveryInfoPrefix=");
        sb.append(this.deliveryInfoPrefix);
        sb.append(", deliveryInfo=");
        sb.append(this.deliveryInfo);
        sb.append(", buttonPrefix=");
        sb.append(this.buttonPrefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButtonPrefix() {
        return this.buttonPrefix;
    }

    public final String getDeliveryInfo() {
        return this.deliveryInfo;
    }

    public final String getDeliveryInfoPrefix() {
        return this.deliveryInfoPrefix;
    }

    public final long getDeliveryTime() {
        return this.deliveryTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getEndTimeText() {
        return this.endTimeText;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public PromotionPreSale() {
        this(0L, 0L, 0L, "", "", "", "");
    }

    public final void setButtonPrefix(String str) {
        this.buttonPrefix = str;
    }

    public final void setDeliveryInfo(String str) {
        this.deliveryInfo = str;
    }

    public final void setDeliveryInfoPrefix(String str) {
        this.deliveryInfoPrefix = str;
    }

    public final void setDeliveryTime(long j) {
        this.deliveryTime = j;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setEndTimeText(String str) {
        this.endTimeText = str;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }

    public PromotionPreSale(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        this.deliveryTime = j;
        this.serverTime = j2;
        this.endTime = j3;
        this.endTimeText = str;
        this.deliveryInfoPrefix = str2;
        this.deliveryInfo = str3;
        this.buttonPrefix = str4;
    }
}
