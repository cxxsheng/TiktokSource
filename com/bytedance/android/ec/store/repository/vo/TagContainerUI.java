package com.bytedance.android.ec.store.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TagContainerUI implements Serializable {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("radius_list")
    public List<Float> borderRadius;

    @SerializedName("border_width")
    public double borderWidth;
    public float colorFactor;

    @SerializedName("element_alignment")
    public int elementAliment;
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

    @SerializedName("special_border_color")
    public String specialBorderColor;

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

    public TagContainerUI() {
        this.borderColor = "";
        this.specialBorderColor = "";
        this.borderRadius = CollectionsKt__CollectionsKt.emptyList();
        this.elementAliment = ElementAlignment.LEADING.getType();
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

    public TagContainerUI(Map<String, ? extends Object> map) {
        Number number;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        boolean zBooleanValue;
        String string;
        Double d;
        double dDoubleValue;
        boolean zBooleanValue2;
        int type;
        String str;
        Boolean bool;
        Number number2;
        Double d2;
        Boolean bool2;
        List<Float> list;
        String str2;
        Boolean bool3;
        Number number3;
        Number number4;
        String str3 = "";
        this.borderColor = "";
        this.specialBorderColor = "";
        this.borderRadius = CollectionsKt__CollectionsKt.emptyList();
        ElementAlignment elementAlignment = ElementAlignment.LEADING;
        this.elementAliment = elementAlignment.getType();
        if (map == null) {
            return;
        }
        Object obj = map.get("height");
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        boolean zBooleanValue3 = false;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        this.height = iIntValue;
        Object obj2 = map.get("margin_left");
        if ((obj2 instanceof Number) && (number4 = (Number) obj2) != null) {
            iIntValue2 = number4.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.marginLeft = iIntValue2;
        Object obj3 = map.get("margin_right");
        if ((obj3 instanceof Number) && (number3 = (Number) obj3) != null) {
            iIntValue3 = number3.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.marginRight = iIntValue3;
        Object obj4 = map.get("has_border");
        if ((obj4 instanceof Boolean) && (bool3 = (Boolean) obj4) != null) {
            zBooleanValue = bool3.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.hasBorder = zBooleanValue;
        Object obj5 = map.get("border_color");
        if ((obj5 instanceof String) && (str2 = (String) obj5) != null) {
            str3 = str2;
        }
        this.borderColor = str3;
        Object obj6 = map.get("special_border_color");
        if (obj6 != null) {
            string = obj6.toString();
        } else {
            string = null;
        }
        this.specialBorderColor = string;
        Object obj7 = map.get("border_width");
        if (obj7 instanceof Double) {
            d = (Double) obj7;
        } else {
            d = null;
        }
        double dDoubleValue2 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        this.borderWidth = dDoubleValue;
        Object obj8 = map.get("radius_list");
        this.borderRadius = (!(obj8 instanceof List) || (list = (List) obj8) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
        Object obj9 = map.get("right_alignment");
        if ((obj9 instanceof Boolean) && (bool2 = (Boolean) obj9) != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.rightAlignment = zBooleanValue2;
        Object obj10 = map.get("max_width");
        if ((obj10 instanceof Double) && (d2 = (Double) obj10) != null) {
            dDoubleValue2 = d2.doubleValue();
        }
        this.maxWidth = dDoubleValue2;
        Object obj11 = map.get("element_alignment");
        if ((obj11 instanceof Number) && (number2 = (Number) obj11) != null) {
            type = number2.intValue();
        } else {
            type = elementAlignment.getType();
        }
        this.elementAliment = type;
        Object obj12 = map.get("fill_container");
        if ((obj12 instanceof Boolean) && (bool = (Boolean) obj12) != null) {
            zBooleanValue3 = bool.booleanValue();
        }
        this.fillContainer = zBooleanValue3;
        Object obj13 = map.get("bg_color");
        if (obj13 instanceof String) {
            str = (String) obj13;
        } else {
            str = null;
        }
        this.bgColor = str;
        Object obj14 = map.get("special_bg_color");
        this.specialBgColor = obj14 instanceof String ? (String) obj14 : null;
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
