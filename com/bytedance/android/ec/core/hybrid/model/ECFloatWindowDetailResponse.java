package com.bytedance.android.ec.core.hybrid.model;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class ECFloatWindowDetailResponse extends ECApiData {

    @SerializedName("data")
    public final JsonObject data;

    public final JsonObject LIZ() {
        return this.data;
    }
}
