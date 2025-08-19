package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BackgroundInfo implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("corner_radius")
    public final Integer cornerRadius;

    @SerializedName("height")
    public final Integer height;

    public final BackgroundInfo copy(String str, Integer num, Integer num2) {
        return new BackgroundInfo(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
        return Intrinsics.areEqual(this.backgroundColor, backgroundInfo.backgroundColor) && Intrinsics.areEqual(this.cornerRadius, backgroundInfo.cornerRadius) && Intrinsics.areEqual(this.height, backgroundInfo.height);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cornerRadius;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundInfo(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", cornerRadius=");
        sb.append(this.cornerRadius);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public BackgroundInfo() {
        this(null, null, null);
    }

    public BackgroundInfo(String str, Integer num, Integer num2) {
        this.backgroundColor = str;
        this.cornerRadius = num;
        this.height = num2;
    }
}
