package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TextObject implements Serializable {

    @SerializedName("bold")
    public final Boolean bold;

    @SerializedName("font_color")
    public final String fontColor;

    @SerializedName("font_size")
    public final Integer fontSize;

    @SerializedName("text")
    public final String text;

    public final TextObject copy(String str, String str2, Integer num, Boolean bool) {
        return new TextObject(str, str2, num, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextObject)) {
            return false;
        }
        TextObject textObject = (TextObject) obj;
        return Intrinsics.areEqual(this.text, textObject.text) && Intrinsics.areEqual(this.fontColor, textObject.fontColor) && Intrinsics.areEqual(this.fontSize, textObject.fontSize) && Intrinsics.areEqual(this.bold, textObject.bold);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fontColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.fontSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.bold;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextObject(text=");
        sb.append(this.text);
        sb.append(", fontColor=");
        sb.append(this.fontColor);
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(", bold=");
        sb.append(this.bold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getBold() {
        return this.bold;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final String getText() {
        return this.text;
    }

    public TextObject() {
        this(null, null, null, Boolean.FALSE);
    }

    public TextObject(String str, String str2, Integer num, Boolean bool) {
        this.text = str;
        this.fontColor = str2;
        this.fontSize = num;
        this.bold = bool;
    }
}
