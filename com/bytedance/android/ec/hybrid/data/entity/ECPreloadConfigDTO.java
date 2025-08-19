package com.bytedance.android.ec.hybrid.data.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes45.dex */
public final class ECPreloadConfigDTO implements Serializable {

    @SerializedName("android")
    public Map<String, Integer> androidPreloadMap;

    @SerializedName("ios")
    public Map<String, Integer> iOSPreloadMap;

    public final Map<String, Integer> getAndroidPreloadMap() {
        return this.androidPreloadMap;
    }

    public final Map<String, Integer> getIOSPreloadMap() {
        return this.iOSPreloadMap;
    }

    public final void setAndroidPreloadMap(Map<String, Integer> map) {
        this.androidPreloadMap = map;
    }

    public final void setIOSPreloadMap(Map<String, Integer> map) {
        this.iOSPreloadMap = map;
    }
}
