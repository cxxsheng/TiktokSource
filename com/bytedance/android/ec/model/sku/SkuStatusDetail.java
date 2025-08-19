package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuStatusDetail implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("desc_bg_color")
    public final String descBgColor;

    @SerializedName("font_color")
    public final String fontColor;

    @SerializedName("sku_status")
    public final int skuStatus;

    public final SkuStatusDetail copy(int i, String str, String str2, String str3) {
        return new SkuStatusDetail(i, str, str2, str3);
    }

    public int hashCode() {
        int i = this.skuStatus * 31;
        String str = this.desc;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descBgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuStatusDetail(skuStatus=");
        sb.append(this.skuStatus);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", descBgColor=");
        sb.append(this.descBgColor);
        sb.append(", fontColor=");
        sb.append(this.fontColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescBgColor() {
        return this.descBgColor;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final int getSkuStatus() {
        return this.skuStatus;
    }

    public SkuStatusDetail() {
        this(0, null, null, null);
    }

    public final boolean canAppointNoStock() {
        if (this.skuStatus == 1) {
            return true;
        }
        return false;
    }

    public final boolean medicineRx() {
        if (this.skuStatus == 2) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        SkuStatusDetail skuStatusDetail;
        if ((obj instanceof SkuStatusDetail) && (skuStatusDetail = (SkuStatusDetail) obj) != null) {
            if (this.skuStatus == skuStatusDetail.skuStatus && Intrinsics.areEqual(this.desc, skuStatusDetail.desc)) {
                return true;
            }
            return false;
        }
        return Intrinsics.areEqual(obj, this);
    }

    public SkuStatusDetail(int i, String str, String str2, String str3) {
        this.skuStatus = i;
        this.desc = str;
        this.descBgColor = str2;
        this.fontColor = str3;
    }
}
