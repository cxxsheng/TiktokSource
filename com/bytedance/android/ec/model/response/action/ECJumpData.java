package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECJumpData {

    @SerializedName("append_params_type")
    public final int LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("use_host_router")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECJumpData)) {
            return false;
        }
        ECJumpData eCJumpData = (ECJumpData) obj;
        return this.LIZ == eCJumpData.LIZ && Intrinsics.areEqual(this.LIZIZ, eCJumpData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCJumpData.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECJumpData(appendParamsType=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", useHostRouter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAppendParamsType() {
        return this.LIZ;
    }

    public final String getUrl() {
        return this.LIZIZ;
    }

    public final Boolean getUseHostRouter() {
        return this.LIZJ;
    }

    public ECJumpData() {
        this(0, null, Boolean.FALSE);
    }

    public ECJumpData(int i, String str, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
