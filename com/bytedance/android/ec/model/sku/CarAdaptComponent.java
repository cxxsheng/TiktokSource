package com.bytedance.android.ec.model.sku;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CarAdaptComponent implements Serializable {

    @SerializedName("adapt_result")
    public final String adaptResult;

    @SerializedName("car_desc")
    public final String carDesc;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("is_adapted")
    public final Boolean isAdapted;

    @SerializedName("url")
    public final String url;

    public final CarAdaptComponent copy(Boolean bool, ECUrlModel eCUrlModel, String str, String str2, String str3) {
        return new CarAdaptComponent(bool, eCUrlModel, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarAdaptComponent)) {
            return false;
        }
        CarAdaptComponent carAdaptComponent = (CarAdaptComponent) obj;
        return Intrinsics.areEqual(this.isAdapted, carAdaptComponent.isAdapted) && Intrinsics.areEqual(this.icon, carAdaptComponent.icon) && Intrinsics.areEqual(this.carDesc, carAdaptComponent.carDesc) && Intrinsics.areEqual(this.url, carAdaptComponent.url) && Intrinsics.areEqual(this.adaptResult, carAdaptComponent.adaptResult);
    }

    public int hashCode() {
        Boolean bool = this.isAdapted;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.carDesc;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adaptResult;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CarAdaptComponent(isAdapted=");
        sb.append(this.isAdapted);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", carDesc=");
        sb.append(this.carDesc);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", adaptResult=");
        sb.append(this.adaptResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdaptResult() {
        return this.adaptResult;
    }

    public final String getCarDesc() {
        return this.carDesc;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean isAdapted() {
        return this.isAdapted;
    }

    public CarAdaptComponent() {
        this(null, null, null, null, null);
    }

    public CarAdaptComponent(Boolean bool, ECUrlModel eCUrlModel, String str, String str2, String str3) {
        this.isAdapted = bool;
        this.icon = eCUrlModel;
        this.carDesc = str;
        this.url = str2;
        this.adaptResult = str3;
    }
}
