package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExchangeCoupons implements Serializable {

    @SerializedName("background_color")
    public final List<String> backgroundColor;

    @SerializedName("button")
    public final Description button;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("main_description")
    public final Description mainMainDescription;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("sub_description")
    public final Description subDescription;

    public final ExchangeCoupons copy(ECUrlModel eCUrlModel, Description description, Description description2, Description description3, List<String> list, String str) {
        return new ExchangeCoupons(eCUrlModel, description, description2, description3, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeCoupons)) {
            return false;
        }
        ExchangeCoupons exchangeCoupons = (ExchangeCoupons) obj;
        return Intrinsics.areEqual(this.icon, exchangeCoupons.icon) && Intrinsics.areEqual(this.mainMainDescription, exchangeCoupons.mainMainDescription) && Intrinsics.areEqual(this.subDescription, exchangeCoupons.subDescription) && Intrinsics.areEqual(this.button, exchangeCoupons.button) && Intrinsics.areEqual(this.backgroundColor, exchangeCoupons.backgroundColor) && Intrinsics.areEqual(this.schema, exchangeCoupons.schema);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        Description description = this.mainMainDescription;
        int iHashCode2 = (iHashCode + (description == null ? 0 : description.hashCode())) * 31;
        Description description2 = this.subDescription;
        int iHashCode3 = (iHashCode2 + (description2 == null ? 0 : description2.hashCode())) * 31;
        Description description3 = this.button;
        int iHashCode4 = (iHashCode3 + (description3 == null ? 0 : description3.hashCode())) * 31;
        List<String> list = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.schema;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExchangeCoupons(icon=");
        sb.append(this.icon);
        sb.append(", mainMainDescription=");
        sb.append(this.mainMainDescription);
        sb.append(", subDescription=");
        sb.append(this.subDescription);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Description getButton() {
        return this.button;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Description getMainMainDescription() {
        return this.mainMainDescription;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Description getSubDescription() {
        return this.subDescription;
    }

    public ExchangeCoupons() {
        this(null, null, null, null, null, null);
    }

    public ExchangeCoupons(ECUrlModel eCUrlModel, Description description, Description description2, Description description3, List<String> list, String str) {
        this.icon = eCUrlModel;
        this.mainMainDescription = description;
        this.subDescription = description2;
        this.button = description3;
        this.backgroundColor = list;
        this.schema = str;
    }
}
