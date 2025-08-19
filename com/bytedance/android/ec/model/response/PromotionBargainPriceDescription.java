package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PromotionBargainPriceDescription implements Serializable {

    @SerializedName("text")
    public final PriceBargainDescriptionText priceDescription;

    public final PromotionBargainPriceDescription copy(PriceBargainDescriptionText priceBargainDescriptionText) {
        return new PromotionBargainPriceDescription(priceBargainDescriptionText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PromotionBargainPriceDescription) && Intrinsics.areEqual(this.priceDescription, ((PromotionBargainPriceDescription) obj).priceDescription);
    }

    public int hashCode() {
        PriceBargainDescriptionText priceBargainDescriptionText = this.priceDescription;
        if (priceBargainDescriptionText == null) {
            return 0;
        }
        return priceBargainDescriptionText.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBargainPriceDescription(priceDescription=");
        sb.append(this.priceDescription);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PriceBargainDescriptionText getPriceDescription() {
        return this.priceDescription;
    }

    public PromotionBargainPriceDescription() {
        this(null);
    }

    public PromotionBargainPriceDescription(PriceBargainDescriptionText priceBargainDescriptionText) {
        this.priceDescription = priceBargainDescriptionText;
    }
}
