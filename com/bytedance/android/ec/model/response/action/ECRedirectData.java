package com.bytedance.android.ec.model.response.action;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes.dex */
public final class ECRedirectData {

    @SerializedName("route")
    public Map<String, String> LIZ;

    public final Map<String, String> getRoute() {
        return this.LIZ;
    }
}
