package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HighLightItem implements Serializable {

    @SerializedName("end_index")
    public final Integer colorEndIndex;

    @SerializedName("start_index")
    public final Integer colorStartIndex;

    @SerializedName("high_light_color")
    public final String highLightColor;

    public final HighLightItem copy(Integer num, Integer num2, String str) {
        return new HighLightItem(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighLightItem)) {
            return false;
        }
        HighLightItem highLightItem = (HighLightItem) obj;
        return Intrinsics.areEqual(this.colorStartIndex, highLightItem.colorStartIndex) && Intrinsics.areEqual(this.colorEndIndex, highLightItem.colorEndIndex) && Intrinsics.areEqual(this.highLightColor, highLightItem.highLightColor);
    }

    public int hashCode() {
        Integer num = this.colorStartIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.colorEndIndex;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.highLightColor;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighLightItem(colorStartIndex=");
        sb.append(this.colorStartIndex);
        sb.append(", colorEndIndex=");
        sb.append(this.colorEndIndex);
        sb.append(", highLightColor=");
        sb.append(this.highLightColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getColorEndIndex() {
        return this.colorEndIndex;
    }

    public final Integer getColorStartIndex() {
        return this.colorStartIndex;
    }

    public final String getHighLightColor() {
        return this.highLightColor;
    }

    public HighLightItem() {
        this(null, null, null);
    }

    public HighLightItem(Integer num, Integer num2, String str) {
        this.colorStartIndex = num;
        this.colorEndIndex = num2;
        this.highLightColor = str;
    }
}
