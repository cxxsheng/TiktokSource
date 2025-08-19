package com.bytedance.android.ec.model.promotion;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECUIPromotionLiveListConfig implements Serializable {
    public final Integer addCartOpt;
    public boolean shouldShowFindSimilar;
    public final String similarLabel;
    public final boolean similarNewDesign;

    public final ECUIPromotionLiveListConfig copy(boolean z, String str, boolean z2, Integer num) {
        return new ECUIPromotionLiveListConfig(z, str, z2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUIPromotionLiveListConfig)) {
            return false;
        }
        ECUIPromotionLiveListConfig eCUIPromotionLiveListConfig = (ECUIPromotionLiveListConfig) obj;
        return this.shouldShowFindSimilar == eCUIPromotionLiveListConfig.shouldShowFindSimilar && Intrinsics.areEqual(this.similarLabel, eCUIPromotionLiveListConfig.similarLabel) && this.similarNewDesign == eCUIPromotionLiveListConfig.similarNewDesign && Intrinsics.areEqual(this.addCartOpt, eCUIPromotionLiveListConfig.addCartOpt);
    }

    public int hashCode() {
        int i = (this.shouldShowFindSimilar ? 1231 : 1237) * 31;
        String str = this.similarLabel;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.similarNewDesign ? 1231 : 1237)) * 31;
        Integer num = this.addCartOpt;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECUIPromotionLiveListConfig(shouldShowFindSimilar=");
        sb.append(this.shouldShowFindSimilar);
        sb.append(", similarLabel=");
        sb.append(this.similarLabel);
        sb.append(", similarNewDesign=");
        sb.append(this.similarNewDesign);
        sb.append(", addCartOpt=");
        sb.append(this.addCartOpt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAddCartOpt() {
        return this.addCartOpt;
    }

    public final boolean getShouldShowFindSimilar() {
        return this.shouldShowFindSimilar;
    }

    public final String getSimilarLabel() {
        return this.similarLabel;
    }

    public final boolean getSimilarNewDesign() {
        return this.similarNewDesign;
    }

    public final void setShouldShowFindSimilar(boolean z) {
        this.shouldShowFindSimilar = z;
    }

    public ECUIPromotionLiveListConfig(boolean z, String str, boolean z2, Integer num) {
        this.shouldShowFindSimilar = z;
        this.similarLabel = str;
        this.similarNewDesign = z2;
        this.addCartOpt = num;
    }
}
