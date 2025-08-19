package com.bytedance.android.ec.host.api.core.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ImagePreloadConfig {
    public final String bizTag;
    public final JSONObject configCache;
    public final String configUrlTag;
    public final Map<String, Object> monitorParams;
    public final boolean needSaveConfig;
    public final Priority priority;
    public final String saveConfigPageTag;
    public final String sceneTag;

    public final ImagePreloadConfig copy(String bizTag, String sceneTag, boolean z, JSONObject jSONObject, String str, String str2, Map<String, ? extends Object> map, Priority priority) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(priority, "priority");
        return new ImagePreloadConfig(bizTag, sceneTag, z, jSONObject, str, str2, map, priority);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImagePreloadConfig)) {
            return false;
        }
        ImagePreloadConfig imagePreloadConfig = (ImagePreloadConfig) obj;
        return Intrinsics.areEqual(this.bizTag, imagePreloadConfig.bizTag) && Intrinsics.areEqual(this.sceneTag, imagePreloadConfig.sceneTag) && this.needSaveConfig == imagePreloadConfig.needSaveConfig && Intrinsics.areEqual(this.configCache, imagePreloadConfig.configCache) && Intrinsics.areEqual(this.saveConfigPageTag, imagePreloadConfig.saveConfigPageTag) && Intrinsics.areEqual(this.configUrlTag, imagePreloadConfig.configUrlTag) && Intrinsics.areEqual(this.monitorParams, imagePreloadConfig.monitorParams) && this.priority == imagePreloadConfig.priority;
    }

    public int hashCode() {
        int iHashCode = ((((this.bizTag.hashCode() * 31) + this.sceneTag.hashCode()) * 31) + (this.needSaveConfig ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.configCache;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.saveConfigPageTag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.configUrlTag;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.monitorParams;
        return ((iHashCode4 + (map != null ? map.hashCode() : 0)) * 31) + this.priority.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagePreloadConfig(bizTag=");
        sb.append(this.bizTag);
        sb.append(", sceneTag=");
        sb.append(this.sceneTag);
        sb.append(", needSaveConfig=");
        sb.append(this.needSaveConfig);
        sb.append(", configCache=");
        sb.append(this.configCache);
        sb.append(", saveConfigPageTag=");
        sb.append(this.saveConfigPageTag);
        sb.append(", configUrlTag=");
        sb.append(this.configUrlTag);
        sb.append(", monitorParams=");
        sb.append(this.monitorParams);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final JSONObject getConfigCache() {
        return this.configCache;
    }

    public final String getConfigUrlTag() {
        return this.configUrlTag;
    }

    public final Map<String, Object> getMonitorParams() {
        return this.monitorParams;
    }

    public final boolean getNeedSaveConfig() {
        return this.needSaveConfig;
    }

    public final Priority getPriority() {
        return this.priority;
    }

    public final String getSaveConfigPageTag() {
        return this.saveConfigPageTag;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }

    public ImagePreloadConfig(String bizTag, String sceneTag, boolean z, JSONObject jSONObject, String str, String str2, Map<String, ? extends Object> map, Priority priority) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.bizTag = bizTag;
        this.sceneTag = sceneTag;
        this.needSaveConfig = z;
        this.configCache = jSONObject;
        this.saveConfigPageTag = str;
        this.configUrlTag = str2;
        this.monitorParams = map;
        this.priority = priority;
    }
}
