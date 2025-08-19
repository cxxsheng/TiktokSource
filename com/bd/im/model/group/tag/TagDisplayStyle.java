package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagDisplayStyle implements Serializable {

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("background_color_light")
    public String backgroundColorLight;

    @SerializedName("icon")
    public TagImage icon;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color_dark")
    public String textColorDark;

    @SerializedName("text_color_light")
    public String textColorLight;

    @SerializedName("type")
    public Integer type;

    public final TagDisplayStyle copy(Integer num, TagImage tagImage, String str, String str2, String str3, String str4, String str5) {
        return new TagDisplayStyle(num, tagImage, str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagDisplayStyle)) {
            return false;
        }
        TagDisplayStyle tagDisplayStyle = (TagDisplayStyle) obj;
        return Intrinsics.areEqual(this.type, tagDisplayStyle.type) && Intrinsics.areEqual(this.icon, tagDisplayStyle.icon) && Intrinsics.areEqual(this.text, tagDisplayStyle.text) && Intrinsics.areEqual(this.textColorLight, tagDisplayStyle.textColorLight) && Intrinsics.areEqual(this.textColorDark, tagDisplayStyle.textColorDark) && Intrinsics.areEqual(this.backgroundColorLight, tagDisplayStyle.backgroundColorLight) && Intrinsics.areEqual(this.backgroundColorDark, tagDisplayStyle.backgroundColorDark);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        TagImage tagImage = this.icon;
        int iHashCode2 = (iHashCode + (tagImage == null ? 0 : tagImage.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColorLight;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColorDark;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundColorLight;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColorDark;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagDisplayStyle(type=");
        sb.append(this.type);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textColorLight=");
        sb.append(this.textColorLight);
        sb.append(", textColorDark=");
        sb.append(this.textColorDark);
        sb.append(", backgroundColorLight=");
        sb.append(this.backgroundColorLight);
        sb.append(", backgroundColorDark=");
        sb.append(this.backgroundColorDark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public final String getBackgroundColorLight() {
        return this.backgroundColorLight;
    }

    public final TagImage getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColorDark() {
        return this.textColorDark;
    }

    public final String getTextColorLight() {
        return this.textColorLight;
    }

    public final Integer getType() {
        return this.type;
    }

    public TagDisplayStyle() {
        this(2, null, null, null, null, null, null);
    }

    public final void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public final void setBackgroundColorLight(String str) {
        this.backgroundColorLight = str;
    }

    public final void setIcon(TagImage tagImage) {
        this.icon = tagImage;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColorDark(String str) {
        this.textColorDark = str;
    }

    public final void setTextColorLight(String str) {
        this.textColorLight = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public TagDisplayStyle(Integer num, TagImage tagImage, String str, String str2, String str3, String str4, String str5) {
        this.type = num;
        this.icon = tagImage;
        this.text = str;
        this.textColorLight = str2;
        this.textColorDark = str3;
        this.backgroundColorLight = str4;
        this.backgroundColorDark = str5;
    }
}
