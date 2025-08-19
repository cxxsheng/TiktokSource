package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionBargainAnimation implements Serializable {

    @SerializedName("card_top")
    public final List<PromotionBargainAnimationBlock> cardTop;

    @SerializedName("frame")
    public final ECUrlModel frame;

    public final PromotionBargainAnimation copy(ECUrlModel eCUrlModel, List<PromotionBargainAnimationBlock> list) {
        return new PromotionBargainAnimation(eCUrlModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBargainAnimation)) {
            return false;
        }
        PromotionBargainAnimation promotionBargainAnimation = (PromotionBargainAnimation) obj;
        return Intrinsics.areEqual(this.frame, promotionBargainAnimation.frame) && Intrinsics.areEqual(this.cardTop, promotionBargainAnimation.cardTop);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.frame;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        List<PromotionBargainAnimationBlock> list = this.cardTop;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBargainAnimation(frame=");
        sb.append(this.frame);
        sb.append(", cardTop=");
        sb.append(this.cardTop);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PromotionBargainAnimationBlock> getCardTop() {
        return this.cardTop;
    }

    public final ECUrlModel getFrame() {
        return this.frame;
    }

    public PromotionBargainAnimation() {
        this(null, null);
    }

    public PromotionBargainAnimation(ECUrlModel eCUrlModel, List<PromotionBargainAnimationBlock> list) {
        this.frame = eCUrlModel;
        this.cardTop = list;
    }
}
