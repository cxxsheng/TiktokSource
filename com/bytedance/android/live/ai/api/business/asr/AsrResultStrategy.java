package com.bytedance.android.live.ai.api.business.asr;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AsrResultStrategy {

    @SerializedName("extra_params")
    public final Map<String, Object> extraParams;

    @SerializedName("model_path")
    public final String modelPath;

    @SerializedName("model_version")
    public final long modelVersion;

    @SerializedName("need_update_model")
    public final boolean needUpdateModel;

    @SerializedName("type")
    public final int type;

    public final AsrResultStrategy copy(int i, String str, long j, boolean z, Map<String, ? extends Object> map) {
        return new AsrResultStrategy(i, str, j, z, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrResultStrategy)) {
            return false;
        }
        AsrResultStrategy asrResultStrategy = (AsrResultStrategy) obj;
        return this.type == asrResultStrategy.type && Intrinsics.areEqual(this.modelPath, asrResultStrategy.modelPath) && this.modelVersion == asrResultStrategy.modelVersion && this.needUpdateModel == asrResultStrategy.needUpdateModel && Intrinsics.areEqual(this.extraParams, asrResultStrategy.extraParams);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.modelPath;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.modelVersion;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.needUpdateModel ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.extraParams;
        return i2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrResultStrategy(type=");
        sb.append(this.type);
        sb.append(", modelPath=");
        sb.append(this.modelPath);
        sb.append(", modelVersion=");
        sb.append(this.modelVersion);
        sb.append(", needUpdateModel=");
        sb.append(this.needUpdateModel);
        sb.append(", extraParams=");
        sb.append(this.extraParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    public final String getModelPath() {
        return this.modelPath;
    }

    public final long getModelVersion() {
        return this.modelVersion;
    }

    public final boolean getNeedUpdateModel() {
        return this.needUpdateModel;
    }

    public final int getType() {
        return this.type;
    }

    public AsrResultStrategy() {
        this(0, "", -1L, true, null);
    }

    public AsrResultStrategy(int i, String str, long j, boolean z, Map<String, ? extends Object> map) {
        this.type = i;
        this.modelPath = str;
        this.modelVersion = j;
        this.needUpdateModel = z;
        this.extraParams = map;
    }
}
