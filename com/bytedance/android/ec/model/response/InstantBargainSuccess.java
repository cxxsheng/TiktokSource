package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class InstantBargainSuccess implements Serializable {

    @SerializedName("animation")
    public PromotionBargainAnimation animation;

    @SerializedName("price")
    public final PromotionBargainPrice price;

    @SerializedName("related_info")
    public String relatedInfo;

    public final InstantBargainSuccess copy(PromotionBargainPrice promotionBargainPrice, PromotionBargainAnimation promotionBargainAnimation, String str) {
        return new InstantBargainSuccess(promotionBargainPrice, promotionBargainAnimation, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantBargainSuccess)) {
            return false;
        }
        InstantBargainSuccess instantBargainSuccess = (InstantBargainSuccess) obj;
        return Intrinsics.areEqual(this.price, instantBargainSuccess.price) && Intrinsics.areEqual(this.animation, instantBargainSuccess.animation) && Intrinsics.areEqual(this.relatedInfo, instantBargainSuccess.relatedInfo);
    }

    public int hashCode() {
        PromotionBargainPrice promotionBargainPrice = this.price;
        int iHashCode = (promotionBargainPrice == null ? 0 : promotionBargainPrice.hashCode()) * 31;
        PromotionBargainAnimation promotionBargainAnimation = this.animation;
        int iHashCode2 = (iHashCode + (promotionBargainAnimation == null ? 0 : promotionBargainAnimation.hashCode())) * 31;
        String str = this.relatedInfo;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantBargainSuccess(price=");
        sb.append(this.price);
        sb.append(", animation=");
        sb.append(this.animation);
        sb.append(", relatedInfo=");
        sb.append(this.relatedInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromotionBargainAnimation getAnimation() {
        return this.animation;
    }

    public final PromotionBargainPrice getPrice() {
        return this.price;
    }

    public final String getRelatedInfo() {
        return this.relatedInfo;
    }

    public InstantBargainSuccess() {
        this(null, null, null);
    }

    public final void setAnimation(PromotionBargainAnimation promotionBargainAnimation) {
        this.animation = promotionBargainAnimation;
    }

    public final void setRelatedInfo(String str) {
        this.relatedInfo = str;
    }

    public InstantBargainSuccess(PromotionBargainPrice promotionBargainPrice, PromotionBargainAnimation promotionBargainAnimation, String str) {
        this.price = promotionBargainPrice;
        this.animation = promotionBargainAnimation;
        this.relatedInfo = str;
    }
}
