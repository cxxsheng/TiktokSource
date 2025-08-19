package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UltimateBuy implements Serializable {

    @SerializedName("sku_param")
    public final CheckSKUParams skuParams;

    @SerializedName("type")
    public final int type;

    public final UltimateBuy copy(int i, CheckSKUParams checkSKUParams) {
        return new UltimateBuy(i, checkSKUParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UltimateBuy)) {
            return false;
        }
        UltimateBuy ultimateBuy = (UltimateBuy) obj;
        return this.type == ultimateBuy.type && Intrinsics.areEqual(this.skuParams, ultimateBuy.skuParams);
    }

    public int hashCode() {
        int i = this.type * 31;
        CheckSKUParams checkSKUParams = this.skuParams;
        return i + (checkSKUParams == null ? 0 : checkSKUParams.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UltimateBuy(type=");
        sb.append(this.type);
        sb.append(", skuParams=");
        sb.append(this.skuParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CheckSKUParams getSkuParams() {
        return this.skuParams;
    }

    public final int getType() {
        return this.type;
    }

    public UltimateBuy() {
        this(0, null);
    }

    public UltimateBuy(int i, CheckSKUParams checkSKUParams) {
        this.type = i;
        this.skuParams = checkSKUParams;
    }
}
