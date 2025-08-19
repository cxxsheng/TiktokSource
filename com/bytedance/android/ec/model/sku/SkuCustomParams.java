package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCustomParams implements Serializable {

    @SerializedName("cps_params")
    public final CpsParams cpsParams;

    public final SkuCustomParams copy(CpsParams cpsParams) {
        return new SkuCustomParams(cpsParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SkuCustomParams) && Intrinsics.areEqual(this.cpsParams, ((SkuCustomParams) obj).cpsParams);
    }

    public int hashCode() {
        CpsParams cpsParams = this.cpsParams;
        if (cpsParams == null) {
            return 0;
        }
        return cpsParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuCustomParams(cpsParams=");
        sb.append(this.cpsParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CpsParams getCpsParams() {
        return this.cpsParams;
    }

    public SkuCustomParams() {
        this(null);
    }

    public SkuCustomParams(CpsParams cpsParams) {
        this.cpsParams = cpsParams;
    }
}
