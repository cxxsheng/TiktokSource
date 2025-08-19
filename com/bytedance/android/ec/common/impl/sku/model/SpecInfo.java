package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecInfo implements Serializable {

    @SerializedName("default_select")
    public final Boolean defaultSelect;

    @SerializedName("extra_attribute")
    public final ExtraAttribute extraAttribute;

    @SerializedName("hide_spec")
    public final Boolean hideSpec;

    @SerializedName("name")
    public final String name;

    @SerializedName("show_big_pic")
    public final Boolean showBigPic;

    @SerializedName("show_small_pic")
    public final Boolean showSmallPic;

    @SerializedName("size_component")
    public final SpecChartStruct sizeComponent;

    @SerializedName("spec_items")
    public final List<SpecInfoItem> specItems;

    @SerializedName("spec_mode")
    public final Integer specMode;

    @SerializedName("spec_type")
    public final int specType;

    public final SpecInfo copy(String name, int i, List<SpecInfoItem> specItems, SpecChartStruct specChartStruct, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, ExtraAttribute extraAttribute, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(specItems, "specItems");
        return new SpecInfo(name, i, specItems, specChartStruct, bool, bool2, bool3, bool4, extraAttribute, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpecInfo)) {
            return false;
        }
        SpecInfo specInfo = (SpecInfo) obj;
        return Intrinsics.areEqual(this.name, specInfo.name) && this.specType == specInfo.specType && Intrinsics.areEqual(this.specItems, specInfo.specItems) && Intrinsics.areEqual(this.sizeComponent, specInfo.sizeComponent) && Intrinsics.areEqual(this.hideSpec, specInfo.hideSpec) && Intrinsics.areEqual(this.defaultSelect, specInfo.defaultSelect) && Intrinsics.areEqual(this.showBigPic, specInfo.showBigPic) && Intrinsics.areEqual(this.showSmallPic, specInfo.showSmallPic) && Intrinsics.areEqual(this.extraAttribute, specInfo.extraAttribute) && Intrinsics.areEqual(this.specMode, specInfo.specMode);
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.specType) * 31) + this.specItems.hashCode()) * 31;
        SpecChartStruct specChartStruct = this.sizeComponent;
        int iHashCode2 = (iHashCode + (specChartStruct == null ? 0 : specChartStruct.hashCode())) * 31;
        Boolean bool = this.hideSpec;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.defaultSelect;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showBigPic;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.showSmallPic;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        ExtraAttribute extraAttribute = this.extraAttribute;
        int iHashCode7 = (iHashCode6 + (extraAttribute == null ? 0 : extraAttribute.hashCode())) * 31;
        Integer num = this.specMode;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecInfo(name=");
        sb.append(this.name);
        sb.append(", specType=");
        sb.append(this.specType);
        sb.append(", specItems=");
        sb.append(this.specItems);
        sb.append(", sizeComponent=");
        sb.append(this.sizeComponent);
        sb.append(", hideSpec=");
        sb.append(this.hideSpec);
        sb.append(", defaultSelect=");
        sb.append(this.defaultSelect);
        sb.append(", showBigPic=");
        sb.append(this.showBigPic);
        sb.append(", showSmallPic=");
        sb.append(this.showSmallPic);
        sb.append(", extraAttribute=");
        sb.append(this.extraAttribute);
        sb.append(", specMode=");
        sb.append(this.specMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getDefaultSelect() {
        return this.defaultSelect;
    }

    public final ExtraAttribute getExtraAttribute() {
        return this.extraAttribute;
    }

    public final Boolean getHideSpec() {
        return this.hideSpec;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getShowBigPic() {
        return this.showBigPic;
    }

    public final Boolean getShowSmallPic() {
        return this.showSmallPic;
    }

    public final SpecChartStruct getSizeComponent() {
        return this.sizeComponent;
    }

    public final List<SpecInfoItem> getSpecItems() {
        return this.specItems;
    }

    public final Integer getSpecMode() {
        return this.specMode;
    }

    public final int getSpecType() {
        return this.specType;
    }

    public SpecInfo(String name, int i, List<SpecInfoItem> specItems, SpecChartStruct specChartStruct, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, ExtraAttribute extraAttribute, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(specItems, "specItems");
        this.name = name;
        this.specType = i;
        this.specItems = specItems;
        this.sizeComponent = specChartStruct;
        this.hideSpec = bool;
        this.defaultSelect = bool2;
        this.showBigPic = bool3;
        this.showSmallPic = bool4;
        this.extraAttribute = extraAttribute;
        this.specMode = num;
    }
}
