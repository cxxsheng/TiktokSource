package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuStateAddCartGuideInfo implements Serializable {
    public final Boolean canAddCart;
    public final int guideType;
    public final String hintText;

    public final SkuStateAddCartGuideInfo copy(int i, String hintText, Boolean bool) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        return new SkuStateAddCartGuideInfo(i, hintText, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuStateAddCartGuideInfo)) {
            return false;
        }
        SkuStateAddCartGuideInfo skuStateAddCartGuideInfo = (SkuStateAddCartGuideInfo) obj;
        return this.guideType == skuStateAddCartGuideInfo.guideType && Intrinsics.areEqual(this.hintText, skuStateAddCartGuideInfo.hintText) && Intrinsics.areEqual(this.canAddCart, skuStateAddCartGuideInfo.canAddCart);
    }

    public int hashCode() {
        int iHashCode = ((this.guideType * 31) + this.hintText.hashCode()) * 31;
        Boolean bool = this.canAddCart;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuStateAddCartGuideInfo(guideType=");
        sb.append(this.guideType);
        sb.append(", hintText=");
        sb.append(this.hintText);
        sb.append(", canAddCart=");
        sb.append(this.canAddCart);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCanAddCart() {
        return this.canAddCart;
    }

    public final int getGuideType() {
        return this.guideType;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public SkuStateAddCartGuideInfo(int i, String hintText, Boolean bool) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.guideType = i;
        this.hintText = hintText;
        this.canAddCart = bool;
    }
}
