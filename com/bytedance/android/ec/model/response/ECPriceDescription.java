package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECPriceDescription implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("price_tag_name")
    public final String name;

    @SerializedName("price_tag_type")
    public final int type;

    public final ECPriceDescription copy(int i, String str, String str2) {
        return new ECPriceDescription(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPriceDescription)) {
            return false;
        }
        ECPriceDescription eCPriceDescription = (ECPriceDescription) obj;
        return this.type == eCPriceDescription.type && Intrinsics.areEqual(this.name, eCPriceDescription.name) && Intrinsics.areEqual(this.color, eCPriceDescription.color);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPriceDescription(type=");
        sb.append(this.type);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public ECPriceDescription() {
        this(1, null, null);
    }

    public ECPriceDescription(int i, String str, String str2) {
        this.type = i;
        this.name = str;
        this.color = str2;
    }
}
