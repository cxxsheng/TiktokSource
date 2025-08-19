package com.bytedance.android.ec.window.base.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TagContainerUI implements Serializable {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("border_width")
    public double borderWidth;
    public float colorFactor;
    public String endBgColor;
    public String endBorderColor;

    @SerializedName("fill_container")
    public boolean fillContainer;

    @SerializedName("has_border")
    public boolean hasBorder;

    @SerializedName("height")
    public int height;

    @SerializedName("margin_left")
    public int marginLeft;

    @SerializedName("margin_right")
    public int marginRight;

    @SerializedName("max_width")
    public double maxWidth;

    @SerializedName("right_alignment")
    public boolean rightAlignment;

    @SerializedName("special_bg_color")
    public String specialBgColor;

    @SerializedName("border_color")
    public String borderColor = "";

    @SerializedName("special_border_color")
    public String specialBorderColor = "";

    @SerializedName("radius_list")
    public List<Float> borderRadius = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("element_alignment")
    public int elementAliment = ElementAlignment.LEADING.getType();

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final List<Float> getBorderRadius() {
        return this.borderRadius;
    }

    public final double getBorderWidth() {
        return this.borderWidth;
    }

    public final float getColorFactor() {
        return this.colorFactor;
    }

    public final int getElementAliment() {
        return this.elementAliment;
    }

    public final String getEndBgColor() {
        return this.endBgColor;
    }

    public final String getEndBorderColor() {
        return this.endBorderColor;
    }

    public final boolean getFillContainer() {
        return this.fillContainer;
    }

    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    public final int getMarginRight() {
        return this.marginRight;
    }

    public final double getMaxWidth() {
        return this.maxWidth;
    }

    public final boolean getRightAlignment() {
        return this.rightAlignment;
    }

    public final String getSpecialBgColor() {
        return this.specialBgColor;
    }

    public final String getSpecialBorderColor() {
        return this.specialBorderColor;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBorderWidth(double d) {
        this.borderWidth = d;
    }

    public final void setColorFactor(float f) {
        this.colorFactor = f;
    }

    public final void setElementAliment(int i) {
        this.elementAliment = i;
    }

    public final void setEndBgColor(String str) {
        this.endBgColor = str;
    }

    public final void setEndBorderColor(String str) {
        this.endBorderColor = str;
    }

    public final void setFillContainer(boolean z) {
        this.fillContainer = z;
    }

    public final void setHasBorder(boolean z) {
        this.hasBorder = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMarginLeft(int i) {
        this.marginLeft = i;
    }

    public final void setMarginRight(int i) {
        this.marginRight = i;
    }

    public final void setMaxWidth(double d) {
        this.maxWidth = d;
    }

    public final void setRightAlignment(boolean z) {
        this.rightAlignment = z;
    }

    public final void setSpecialBgColor(String str) {
        this.specialBgColor = str;
    }

    public final void setSpecialBorderColor(String str) {
        this.specialBorderColor = str;
    }

    public final void setBorderColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.borderColor = str;
    }

    public final void setBorderRadius(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.borderRadius = list;
    }

    public final void setUpdateColor(TagContainerUI tagContainerUI, float f) {
        if (tagContainerUI == null) {
            return;
        }
        this.endBgColor = tagContainerUI.bgColor;
        this.endBorderColor = tagContainerUI.borderColor;
        this.colorFactor = f;
    }
}
