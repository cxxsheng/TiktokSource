package com.bytedance.android.ec.window.base.repository.vo;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class TagListUI implements Serializable {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_image")
    public final ECUrlModel bgImg;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_width")
    public final double borderWidth;
    public float colorFactor;
    public String endBgColor;
    public String endBorderColor;

    @SerializedName("has_border")
    public final boolean hasBorder;

    @SerializedName("height")
    public double height;

    @SerializedName("radius_list")
    public final List<Float> radius = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("special_bg_color")
    public String specialBgColor;

    @SerializedName("special_border_color")
    public String specialBorderColor;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final ECUrlModel getBgImg() {
        return this.bgImg;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final double getBorderWidth() {
        return this.borderWidth;
    }

    public final float getColorFactor() {
        return this.colorFactor;
    }

    public final String getEndBgColor() {
        return this.endBgColor;
    }

    public final String getEndBorderColor() {
        return this.endBorderColor;
    }

    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    public final double getHeight() {
        return this.height;
    }

    public final List<Float> getRadius() {
        return this.radius;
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

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setColorFactor(float f) {
        this.colorFactor = f;
    }

    public final void setEndBgColor(String str) {
        this.endBgColor = str;
    }

    public final void setEndBorderColor(String str) {
        this.endBorderColor = str;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    public final void setSpecialBgColor(String str) {
        this.specialBgColor = str;
    }

    public final void setSpecialBorderColor(String str) {
        this.specialBorderColor = str;
    }

    public final void setUpdateColor(TagListUI tagListUI, float f) {
        String str;
        String str2 = null;
        if (tagListUI != null) {
            str = tagListUI.bgColor;
        } else {
            str = null;
        }
        this.endBgColor = str;
        if (tagListUI != null) {
            str2 = tagListUI.borderColor;
        }
        this.endBorderColor = str2;
        this.colorFactor = f;
    }
}
