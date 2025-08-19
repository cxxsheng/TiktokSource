package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DisplayConfig implements Serializable {

    @SerializedName("show_detail_entrance")
    public final Boolean showDetailEnter;

    @SerializedName("show_discount_component")
    public final Boolean showDiscount;

    @SerializedName("show_dou_installment")
    public final Boolean showDouInstallment;

    @SerializedName("show_price_component")
    public final Boolean showPrice;

    @SerializedName("show_stepper")
    public final Boolean showStepper;

    public final DisplayConfig copy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        return new DisplayConfig(bool, bool2, bool3, bool4, bool5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayConfig)) {
            return false;
        }
        DisplayConfig displayConfig = (DisplayConfig) obj;
        return Intrinsics.areEqual(this.showPrice, displayConfig.showPrice) && Intrinsics.areEqual(this.showDiscount, displayConfig.showDiscount) && Intrinsics.areEqual(this.showDetailEnter, displayConfig.showDetailEnter) && Intrinsics.areEqual(this.showStepper, displayConfig.showStepper) && Intrinsics.areEqual(this.showDouInstallment, displayConfig.showDouInstallment);
    }

    public int hashCode() {
        Boolean bool = this.showPrice;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.showDiscount;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showDetailEnter;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.showStepper;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.showDouInstallment;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayConfig(showPrice=");
        sb.append(this.showPrice);
        sb.append(", showDiscount=");
        sb.append(this.showDiscount);
        sb.append(", showDetailEnter=");
        sb.append(this.showDetailEnter);
        sb.append(", showStepper=");
        sb.append(this.showStepper);
        sb.append(", showDouInstallment=");
        sb.append(this.showDouInstallment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getShowDetailEnter() {
        return this.showDetailEnter;
    }

    public final Boolean getShowDiscount() {
        return this.showDiscount;
    }

    public final Boolean getShowDouInstallment() {
        return this.showDouInstallment;
    }

    public final Boolean getShowPrice() {
        return this.showPrice;
    }

    public final Boolean getShowStepper() {
        return this.showStepper;
    }

    public DisplayConfig() {
        this(null, null, null, null, null);
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_price_component", this.showPrice);
        jSONObject.put("show_discount_component", this.showDiscount);
        jSONObject.put("show_detail_entrance", this.showDetailEnter);
        jSONObject.put("show_stepper", this.showStepper);
        jSONObject.put("show_dou_installment", this.showDouInstallment);
        return jSONObject;
    }

    public DisplayConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.showPrice = bool;
        this.showDiscount = bool2;
        this.showDetailEnter = bool3;
        this.showStepper = bool4;
        this.showDouInstallment = bool5;
    }
}
