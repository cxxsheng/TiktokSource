package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PromotionBargainPrice implements Serializable {

    @SerializedName(MiPushMessage.KEY_DESC)
    public PromotionBargainPriceDescription description;

    @SerializedName("flips")
    public final List<PromotionBargainFlipPrice> flips;

    public final PromotionBargainPrice copy(List<PromotionBargainFlipPrice> list, PromotionBargainPriceDescription promotionBargainPriceDescription) {
        return new PromotionBargainPrice(list, promotionBargainPriceDescription);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBargainPrice)) {
            return false;
        }
        PromotionBargainPrice promotionBargainPrice = (PromotionBargainPrice) obj;
        return Intrinsics.areEqual(this.flips, promotionBargainPrice.flips) && Intrinsics.areEqual(this.description, promotionBargainPrice.description);
    }

    public int hashCode() {
        List<PromotionBargainFlipPrice> list = this.flips;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PromotionBargainPriceDescription promotionBargainPriceDescription = this.description;
        return iHashCode + (promotionBargainPriceDescription != null ? promotionBargainPriceDescription.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBargainPrice(flips=");
        sb.append(this.flips);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromotionBargainPriceDescription getDescription() {
        return this.description;
    }

    public final List<PromotionBargainFlipPrice> getFlips() {
        return this.flips;
    }

    public PromotionBargainPrice() {
        this(null, null);
    }

    public final void setDescription(PromotionBargainPriceDescription promotionBargainPriceDescription) {
        this.description = promotionBargainPriceDescription;
    }

    public PromotionBargainPrice(List<PromotionBargainFlipPrice> list, PromotionBargainPriceDescription promotionBargainPriceDescription) {
        this.flips = list;
        this.description = promotionBargainPriceDescription;
    }
}
