package com.bytedance.android.live.broadcast.api.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AnchorResolutionInfo {

    @SerializedName("wnable_downgrade")
    public boolean isDownGrade;

    @SerializedName("sdk_params")
    public String sdkParams = "";

    @SerializedName("key")
    public String key = "";

    public final String getKey() {
        return this.key;
    }

    public final String getSdkParams() {
        return this.sdkParams;
    }

    public final boolean isDownGrade() {
        return this.isDownGrade;
    }

    public final void setDownGrade(boolean z) {
        this.isDownGrade = z;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setSdkParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkParams = str;
    }
}
