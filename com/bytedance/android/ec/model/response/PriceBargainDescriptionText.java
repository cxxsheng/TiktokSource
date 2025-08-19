package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PriceBargainDescriptionText implements Serializable {

    @SerializedName("bold")
    public final Boolean bold;

    @SerializedName("color")
    public final String color;

    @SerializedName("text")
    public final String text;

    public final PriceBargainDescriptionText copy(String str, String str2, Boolean bool) {
        return new PriceBargainDescriptionText(str, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceBargainDescriptionText)) {
            return false;
        }
        PriceBargainDescriptionText priceBargainDescriptionText = (PriceBargainDescriptionText) obj;
        return Intrinsics.areEqual(this.text, priceBargainDescriptionText.text) && Intrinsics.areEqual(this.color, priceBargainDescriptionText.color) && Intrinsics.areEqual(this.bold, priceBargainDescriptionText.bold);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.bold;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceBargainDescriptionText(text=");
        sb.append(this.text);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getBold() {
        return this.bold;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getText() {
        return this.text;
    }

    public PriceBargainDescriptionText() {
        this(null, null, null);
    }

    public PriceBargainDescriptionText(String str, String str2, Boolean bool) {
        this.text = str;
        this.color = str2;
        this.bold = bool;
    }
}
