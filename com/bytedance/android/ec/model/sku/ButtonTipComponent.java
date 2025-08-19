package com.bytedance.android.ec.model.sku;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonTipComponent implements Serializable {

    @SerializedName("jump_url")
    public final String JumpUrl;

    @SerializedName("alignment_type")
    public final int alignmentType;

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("bottom_offset")
    public final int bottomOffset;

    @SerializedName("button_border_color")
    public final String buttonBorderColor;

    @SerializedName("button_icon")
    public final ImageObject buttonIcon;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("button_text_color")
    public final String buttonTextColor;

    @SerializedName("high_light_items")
    public final List<HighLightItem> highLightItems;

    @SerializedName("icon")
    public final ImageObject icon;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("type")
    public final String type;

    public final ButtonTipComponent copy(String str, String str2, ImageObject imageObject, String str3, String str4, String str5, String str6, String str7, String str8, ImageObject imageObject2, List<HighLightItem> list, int i, int i2) {
        return new ButtonTipComponent(str, str2, imageObject, str3, str4, str5, str6, str7, str8, imageObject2, list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonTipComponent)) {
            return false;
        }
        ButtonTipComponent buttonTipComponent = (ButtonTipComponent) obj;
        return Intrinsics.areEqual(this.type, buttonTipComponent.type) && Intrinsics.areEqual(this.text, buttonTipComponent.text) && Intrinsics.areEqual(this.icon, buttonTipComponent.icon) && Intrinsics.areEqual(this.textColor, buttonTipComponent.textColor) && Intrinsics.areEqual(this.bgColor, buttonTipComponent.bgColor) && Intrinsics.areEqual(this.JumpUrl, buttonTipComponent.JumpUrl) && Intrinsics.areEqual(this.buttonText, buttonTipComponent.buttonText) && Intrinsics.areEqual(this.buttonTextColor, buttonTipComponent.buttonTextColor) && Intrinsics.areEqual(this.buttonBorderColor, buttonTipComponent.buttonBorderColor) && Intrinsics.areEqual(this.buttonIcon, buttonTipComponent.buttonIcon) && Intrinsics.areEqual(this.highLightItems, buttonTipComponent.highLightItems) && this.bottomOffset == buttonTipComponent.bottomOffset && this.alignmentType == buttonTipComponent.alignmentType;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageObject imageObject = this.icon;
        int iHashCode3 = (iHashCode2 + (imageObject == null ? 0 : imageObject.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.JumpUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.buttonTextColor;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.buttonBorderColor;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ImageObject imageObject2 = this.buttonIcon;
        int iHashCode10 = (iHashCode9 + (imageObject2 == null ? 0 : imageObject2.hashCode())) * 31;
        List<HighLightItem> list = this.highLightItems;
        return ((((iHashCode10 + (list != null ? list.hashCode() : 0)) * 31) + this.bottomOffset) * 31) + this.alignmentType;
    }

    public String toString() {
        return "ButtonTipComponent(type=" + this.type + ", text=" + this.text + ", icon=" + this.icon + ", textColor=" + this.textColor + ", bgColor=" + this.bgColor + ", JumpUrl=" + this.JumpUrl + ", buttonText=" + this.buttonText + ", buttonTextColor=" + this.buttonTextColor + ", buttonBorderColor=" + this.buttonBorderColor + ", buttonIcon=" + this.buttonIcon + ", highLightItems=" + this.highLightItems + ", bottomOffset=" + this.bottomOffset + ", alignmentType=" + this.alignmentType + ')';
    }

    public final int getAlignmentType() {
        return this.alignmentType;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getBottomOffset() {
        return this.bottomOffset;
    }

    public final String getButtonBorderColor() {
        return this.buttonBorderColor;
    }

    public final ImageObject getButtonIcon() {
        return this.buttonIcon;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonTextColor() {
        return this.buttonTextColor;
    }

    public final List<HighLightItem> getHighLightItems() {
        return this.highLightItems;
    }

    public final ImageObject getIcon() {
        return this.icon;
    }

    public final String getJumpUrl() {
        return this.JumpUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getType() {
        return this.type;
    }

    public ButtonTipComponent() {
        this(null, null, null, null, null, null, null, null, null, null, null, 8, 0);
    }

    public ButtonTipComponent(String str, String str2, ImageObject imageObject, String str3, String str4, String str5, String str6, String str7, String str8, ImageObject imageObject2, List<HighLightItem> list, int i, int i2) {
        this.type = str;
        this.text = str2;
        this.icon = imageObject;
        this.textColor = str3;
        this.bgColor = str4;
        this.JumpUrl = str5;
        this.buttonText = str6;
        this.buttonTextColor = str7;
        this.buttonBorderColor = str8;
        this.buttonIcon = imageObject2;
        this.highLightItems = list;
        this.bottomOffset = i;
        this.alignmentType = i2;
    }
}
