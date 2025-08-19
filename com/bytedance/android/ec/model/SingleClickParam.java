package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.response.anchorv3.ButtonTipsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SingleClickParam implements Serializable {
    public final boolean applyCoupon;
    public final String applyCouponIds;
    public final long applyCouponPrice;
    public final ButtonTipsStruct buttonTipsStruct;
    public final ButtonType buttonType;
    public final boolean isInSecKillActivity;
    public final PromotionProductLink links;
    public final boolean needCheckSku;
    public final Integer orderStatus;
    public final boolean setGrey;

    public final SingleClickParam copy(boolean z, boolean z2, boolean z3, long j, PromotionProductLink promotionProductLink, String str, ButtonType buttonType, Integer num, boolean z4, ButtonTipsStruct buttonTipsStruct) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        return new SingleClickParam(z, z2, z3, j, promotionProductLink, str, buttonType, num, z4, buttonTipsStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleClickParam)) {
            return false;
        }
        SingleClickParam singleClickParam = (SingleClickParam) obj;
        return this.setGrey == singleClickParam.setGrey && this.needCheckSku == singleClickParam.needCheckSku && this.applyCoupon == singleClickParam.applyCoupon && this.applyCouponPrice == singleClickParam.applyCouponPrice && Intrinsics.areEqual(this.links, singleClickParam.links) && Intrinsics.areEqual(this.applyCouponIds, singleClickParam.applyCouponIds) && this.buttonType == singleClickParam.buttonType && Intrinsics.areEqual(this.orderStatus, singleClickParam.orderStatus) && this.isInSecKillActivity == singleClickParam.isInSecKillActivity && Intrinsics.areEqual(this.buttonTipsStruct, singleClickParam.buttonTipsStruct);
    }

    public int hashCode() {
        int i = (((this.setGrey ? 1231 : 1237) * 31) + (this.needCheckSku ? 1231 : 1237)) * 31;
        int i2 = this.applyCoupon ? 1231 : 1237;
        long j = this.applyCouponPrice;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        PromotionProductLink promotionProductLink = this.links;
        int iHashCode = (i3 + (promotionProductLink == null ? 0 : promotionProductLink.hashCode())) * 31;
        String str = this.applyCouponIds;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.buttonType.hashCode()) * 31;
        Integer num = this.orderStatus;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.isInSecKillActivity ? 1231 : 1237)) * 31;
        ButtonTipsStruct buttonTipsStruct = this.buttonTipsStruct;
        return iHashCode3 + (buttonTipsStruct != null ? buttonTipsStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleClickParam(setGrey=");
        sb.append(this.setGrey);
        sb.append(", needCheckSku=");
        sb.append(this.needCheckSku);
        sb.append(", applyCoupon=");
        sb.append(this.applyCoupon);
        sb.append(", applyCouponPrice=");
        sb.append(this.applyCouponPrice);
        sb.append(", links=");
        sb.append(this.links);
        sb.append(", applyCouponIds=");
        sb.append(this.applyCouponIds);
        sb.append(", buttonType=");
        sb.append(this.buttonType);
        sb.append(", orderStatus=");
        sb.append(this.orderStatus);
        sb.append(", isInSecKillActivity=");
        sb.append(this.isInSecKillActivity);
        sb.append(", buttonTipsStruct=");
        sb.append(this.buttonTipsStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getApplyCoupon() {
        return this.applyCoupon;
    }

    public final String getApplyCouponIds() {
        return this.applyCouponIds;
    }

    public final long getApplyCouponPrice() {
        return this.applyCouponPrice;
    }

    public final ButtonTipsStruct getButtonTipsStruct() {
        return this.buttonTipsStruct;
    }

    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    public final PromotionProductLink getLinks() {
        return this.links;
    }

    public final boolean getNeedCheckSku() {
        return this.needCheckSku;
    }

    public final Integer getOrderStatus() {
        return this.orderStatus;
    }

    public final boolean getSetGrey() {
        return this.setGrey;
    }

    public final boolean isInSecKillActivity() {
        return this.isInSecKillActivity;
    }

    public SingleClickParam() {
        this(true, false, false, 0L, null, null, ButtonType.NORMAL, null, false, null);
    }

    public SingleClickParam(boolean z, boolean z2, boolean z3, long j, PromotionProductLink promotionProductLink, String str, ButtonType buttonType, Integer num, boolean z4, ButtonTipsStruct buttonTipsStruct) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.setGrey = z;
        this.needCheckSku = z2;
        this.applyCoupon = z3;
        this.applyCouponPrice = j;
        this.links = promotionProductLink;
        this.applyCouponIds = str;
        this.buttonType = buttonType;
        this.orderStatus = num;
        this.isInSecKillActivity = z4;
        this.buttonTipsStruct = buttonTipsStruct;
    }
}
