package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAddCartParams {

    @SerializedName("track_extra")
    public final String LIZ;

    @SerializedName("single_sku_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAddCartParams)) {
            return false;
        }
        ECAddCartParams eCAddCartParams = (ECAddCartParams) obj;
        return Intrinsics.areEqual(this.LIZ, eCAddCartParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCAddCartParams.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAddCartParams(trackExtra=");
        sb.append(this.LIZ);
        sb.append(", singleSkuId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSingleSkuId() {
        return this.LIZIZ;
    }

    public final String getTrackExtra() {
        return this.LIZ;
    }

    public ECAddCartParams() {
        this(null, null);
    }

    public ECAddCartParams(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
