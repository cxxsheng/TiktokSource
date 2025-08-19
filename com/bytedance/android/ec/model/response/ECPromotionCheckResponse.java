package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.action.ECCheckAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionCheckResponse extends ECApiData implements Serializable {

    @SerializedName("action")
    public final ECCheckAction action;

    @SerializedName("add_cart_param")
    public final ECAddCartParams addCartParams;

    @SerializedName("diff_action")
    public final ECCheckAction diffAction;

    @SerializedName("edit_cart_param")
    public final ECEditCartParams editCartParams;

    @SerializedName("jump_destination")
    public final ECJumpDestination jumpDestination;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("skip_style")
    public final int skip;

    @SerializedName("ultimate_buy")
    public final UltimateBuy ultimateBuy;

    public final ECPromotionCheckResponse copy(String str, int i, ECJumpDestination eCJumpDestination, ECCheckAction eCCheckAction, ECCheckAction eCCheckAction2, ECAddCartParams eCAddCartParams, ECEditCartParams eCEditCartParams, UltimateBuy ultimateBuy) {
        return new ECPromotionCheckResponse(str, i, eCJumpDestination, eCCheckAction, eCCheckAction2, eCAddCartParams, eCEditCartParams, ultimateBuy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionCheckResponse)) {
            return false;
        }
        ECPromotionCheckResponse eCPromotionCheckResponse = (ECPromotionCheckResponse) obj;
        return Intrinsics.areEqual(this.orderUrl, eCPromotionCheckResponse.orderUrl) && this.skip == eCPromotionCheckResponse.skip && Intrinsics.areEqual(this.jumpDestination, eCPromotionCheckResponse.jumpDestination) && Intrinsics.areEqual(this.action, eCPromotionCheckResponse.action) && Intrinsics.areEqual(this.diffAction, eCPromotionCheckResponse.diffAction) && Intrinsics.areEqual(this.addCartParams, eCPromotionCheckResponse.addCartParams) && Intrinsics.areEqual(this.editCartParams, eCPromotionCheckResponse.editCartParams) && Intrinsics.areEqual(this.ultimateBuy, eCPromotionCheckResponse.ultimateBuy);
    }

    public int hashCode() {
        String str = this.orderUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.skip) * 31;
        ECJumpDestination eCJumpDestination = this.jumpDestination;
        int iHashCode2 = (iHashCode + (eCJumpDestination == null ? 0 : eCJumpDestination.hashCode())) * 31;
        ECCheckAction eCCheckAction = this.action;
        int iHashCode3 = (iHashCode2 + (eCCheckAction == null ? 0 : eCCheckAction.hashCode())) * 31;
        ECCheckAction eCCheckAction2 = this.diffAction;
        int iHashCode4 = (iHashCode3 + (eCCheckAction2 == null ? 0 : eCCheckAction2.hashCode())) * 31;
        ECAddCartParams eCAddCartParams = this.addCartParams;
        int iHashCode5 = (iHashCode4 + (eCAddCartParams == null ? 0 : eCAddCartParams.hashCode())) * 31;
        ECEditCartParams eCEditCartParams = this.editCartParams;
        int iHashCode6 = (iHashCode5 + (eCEditCartParams == null ? 0 : eCEditCartParams.hashCode())) * 31;
        UltimateBuy ultimateBuy = this.ultimateBuy;
        return iHashCode6 + (ultimateBuy != null ? ultimateBuy.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionCheckResponse(orderUrl=");
        sb.append(this.orderUrl);
        sb.append(", skip=");
        sb.append(this.skip);
        sb.append(", jumpDestination=");
        sb.append(this.jumpDestination);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", diffAction=");
        sb.append(this.diffAction);
        sb.append(", addCartParams=");
        sb.append(this.addCartParams);
        sb.append(", editCartParams=");
        sb.append(this.editCartParams);
        sb.append(", ultimateBuy=");
        sb.append(this.ultimateBuy);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECCheckAction getAction() {
        return this.action;
    }

    public final ECAddCartParams getAddCartParams() {
        return this.addCartParams;
    }

    public final ECCheckAction getDiffAction() {
        return this.diffAction;
    }

    public final ECEditCartParams getEditCartParams() {
        return this.editCartParams;
    }

    public final ECJumpDestination getJumpDestination() {
        return this.jumpDestination;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final int getSkip() {
        return this.skip;
    }

    public final UltimateBuy getUltimateBuy() {
        return this.ultimateBuy;
    }

    public ECPromotionCheckResponse() {
        this(null, 0, null, null, null, null, null, null);
    }

    public ECPromotionCheckResponse(String str, int i, ECJumpDestination eCJumpDestination, ECCheckAction eCCheckAction, ECCheckAction eCCheckAction2, ECAddCartParams eCAddCartParams, ECEditCartParams eCEditCartParams, UltimateBuy ultimateBuy) {
        this.orderUrl = str;
        this.skip = i;
        this.jumpDestination = eCJumpDestination;
        this.action = eCCheckAction;
        this.diffAction = eCCheckAction2;
        this.addCartParams = eCAddCartParams;
        this.editCartParams = eCEditCartParams;
        this.ultimateBuy = ultimateBuy;
    }
}
