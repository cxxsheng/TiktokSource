package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecInfoItem implements Serializable {

    @SerializedName("default_select")
    public final boolean defaultSelect;
    public boolean enabled;
    public final ECUrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("name")
    public String name;

    @SerializedName("price")
    public String price;
    public boolean selected;

    public final SpecInfoItem copy(String str, String str2, boolean z, boolean z2, boolean z3, ECUrlModel eCUrlModel, String str3) {
        return new SpecInfoItem(str, str2, z, z2, z3, eCUrlModel, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpecInfoItem)) {
            return false;
        }
        SpecInfoItem specInfoItem = (SpecInfoItem) obj;
        return Intrinsics.areEqual(this.id, specInfoItem.id) && Intrinsics.areEqual(this.name, specInfoItem.name) && this.enabled == specInfoItem.enabled && this.selected == specInfoItem.selected && this.defaultSelect == specInfoItem.defaultSelect && Intrinsics.areEqual(this.icon, specInfoItem.icon) && Intrinsics.areEqual(this.price, specInfoItem.price);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.enabled ? 1231 : 1237)) * 31) + (this.selected ? 1231 : 1237)) * 31) + (this.defaultSelect ? 1231 : 1237)) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str3 = this.price;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecInfoItem(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", enabled=");
        sb.append(this.enabled);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(", defaultSelect=");
        sb.append(this.defaultSelect);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDefaultSelect() {
        return this.defaultSelect;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrice() {
        return this.price;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public SpecInfoItem() {
        this(null, null, true, false, false, null, null);
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public SpecInfoItem(String str, String str2, boolean z, boolean z2, boolean z3, ECUrlModel eCUrlModel, String str3) {
        this.id = str;
        this.name = str2;
        this.enabled = z;
        this.selected = z2;
        this.defaultSelect = z3;
        this.icon = eCUrlModel;
        this.price = str3;
    }
}
