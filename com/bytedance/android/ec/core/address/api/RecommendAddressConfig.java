package com.bytedance.android.ec.core.address.api;

import X.C2339531GbE;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class RecommendAddressConfig implements Serializable {

    @SerializedName("biz_code")
    public String bizCode;

    @SerializedName("invalid_time")
    public long invalidTime;

    public final String getBizCode() {
        return this.bizCode;
    }

    public final long getInvalidTime() {
        return this.invalidTime;
    }

    public final void setInvalidTime(long j) {
        this.invalidTime = j;
    }

    public final void setBizCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizCode = str;
    }

    public final void adjustInvalidTime(long j) {
        this.invalidTime += C2339531GbE.LJIIIZ() - j;
    }

    public RecommendAddressConfig(long j, String bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.invalidTime = j;
        this.bizCode = bizCode;
    }
}
