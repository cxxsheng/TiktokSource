package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class ECCacheMonitorStruct implements Serializable {

    @SerializedName("cache_num")
    public final int cacheNum;

    @SerializedName("default_time")
    public final int defaultTime;

    @SerializedName("optimize_on")
    public final boolean optimizeOn;

    @SerializedName("scene_ids")
    public final Map<String, Integer> sceneIds;

    public final int getCacheNum() {
        return this.cacheNum;
    }

    public final int getDefaultTime() {
        return this.defaultTime;
    }

    public final boolean getOptimizeOn() {
        return this.optimizeOn;
    }

    public final Map<String, Integer> getSceneIds() {
        return this.sceneIds;
    }
}
