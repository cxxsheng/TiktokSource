package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DefaultSelect implements Serializable {

    @SerializedName("buy_num")
    public final Long buyNum;

    @SerializedName("disable_hotsale_select")
    public final boolean disableHotSaleSelect;

    @SerializedName("disable_server_specs_default_select")
    public final boolean disableServerSpecsDefaultSelect;

    @SerializedName("last_selected_sku_id")
    public final String lastSelectedSkuId;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("type")
    public final Integer type;

    @Deprecated(message = "不允许使用")
    public static /* synthetic */ void getDisableHotSaleSelect$annotations() {
    }

    public final DefaultSelect copy(String str, Integer num, String str2, Long l, boolean z, boolean z2) {
        return new DefaultSelect(str, num, str2, l, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultSelect)) {
            return false;
        }
        DefaultSelect defaultSelect = (DefaultSelect) obj;
        return Intrinsics.areEqual(this.skuId, defaultSelect.skuId) && Intrinsics.areEqual(this.type, defaultSelect.type) && Intrinsics.areEqual(this.lastSelectedSkuId, defaultSelect.lastSelectedSkuId) && Intrinsics.areEqual(this.buyNum, defaultSelect.buyNum) && this.disableHotSaleSelect == defaultSelect.disableHotSaleSelect && this.disableServerSpecsDefaultSelect == defaultSelect.disableServerSpecsDefaultSelect;
    }

    public int hashCode() {
        String str = this.skuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.lastSelectedSkuId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.buyNum;
        return ((((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + (this.disableHotSaleSelect ? 1231 : 1237)) * 31) + (this.disableServerSpecsDefaultSelect ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultSelect(skuId=");
        sb.append(this.skuId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", lastSelectedSkuId=");
        sb.append(this.lastSelectedSkuId);
        sb.append(", buyNum=");
        sb.append(this.buyNum);
        sb.append(", disableHotSaleSelect=");
        sb.append(this.disableHotSaleSelect);
        sb.append(", disableServerSpecsDefaultSelect=");
        sb.append(this.disableServerSpecsDefaultSelect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getBuyNum() {
        return this.buyNum;
    }

    public final boolean getDisableHotSaleSelect() {
        return this.disableHotSaleSelect;
    }

    public final boolean getDisableServerSpecsDefaultSelect() {
        return this.disableServerSpecsDefaultSelect;
    }

    public final String getLastSelectedSkuId() {
        return this.lastSelectedSkuId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final Integer getType() {
        return this.type;
    }

    public DefaultSelect() {
        this(null, null, null, null, false, false);
    }

    public final JSONObject asJSONDescription() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sku_id", this.skuId);
        jSONObject.put("type", this.type);
        jSONObject.put("last_selected_sku_id", this.lastSelectedSkuId);
        jSONObject.put("buy_num", this.buyNum);
        return jSONObject;
    }

    public DefaultSelect(String str, Integer num, String str2, Long l, boolean z, boolean z2) {
        this.skuId = str;
        this.type = num;
        this.lastSelectedSkuId = str2;
        this.buyNum = l;
        this.disableHotSaleSelect = z;
        this.disableServerSpecsDefaultSelect = z2;
    }
}
