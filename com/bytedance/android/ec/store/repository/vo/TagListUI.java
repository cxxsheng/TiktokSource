package com.bytedance.android.ec.store.repository.vo;

import X.C0DZG;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TagListUI implements Serializable {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_image")
    public ECUrlModel bgImg;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_width")
    public double borderWidth;
    public float colorFactor;
    public String endBgColor;
    public String endBorderColor;

    @SerializedName("has_border")
    public boolean hasBorder;

    @SerializedName("height")
    public double height;

    @SerializedName("radius_list")
    public List<Float> radius;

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

    public TagListUI() {
        this.radius = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBgImg(ECUrlModel eCUrlModel) {
        this.bgImg = eCUrlModel;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setBorderWidth(double d) {
        this.borderWidth = d;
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

    public final void setHasBorder(boolean z) {
        this.hasBorder = z;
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

    public final void setRadius(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.radius = list;
    }

    public TagListUI(Map<String, ? extends Object> map) {
        Double d;
        double dDoubleValue;
        String str;
        String str2;
        boolean zBooleanValue;
        String str3;
        String str4;
        List<Float> list;
        Double d2;
        Boolean bool;
        this.radius = CollectionsKt__CollectionsKt.emptyList();
        if (map == null) {
            return;
        }
        Object obj = map.get("height");
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        double dDoubleValue2 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        this.height = dDoubleValue;
        Object obj2 = map.get("bg_color");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        this.bgColor = str;
        Object obj3 = map.get("special_bg_color");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        this.specialBgColor = str2;
        Object obj4 = map.get("has_border");
        if ((obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.hasBorder = zBooleanValue;
        Object obj5 = map.get("border_color");
        if (obj5 instanceof String) {
            str3 = (String) obj5;
        } else {
            str3 = null;
        }
        this.borderColor = str3;
        Object obj6 = map.get("special_border_color");
        if (obj6 instanceof String) {
            str4 = (String) obj6;
        } else {
            str4 = null;
        }
        this.specialBorderColor = str4;
        Object obj7 = map.get("border_width");
        if ((obj7 instanceof Double) && (d2 = (Double) obj7) != null) {
            dDoubleValue2 = d2.doubleValue();
        }
        this.borderWidth = dDoubleValue2;
        Object obj8 = map.get("radius_list");
        this.radius = (!(obj8 instanceof List) || (list = (List) obj8) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
        Object obj9 = map.get("bg_image");
        this.bgImg = C0DZG.LIZLLL(obj9 instanceof Map ? (Map) obj9 : null);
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
