package com.bytedance.android.live.ai.impl.services.liveFeature;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveFeatureResult {

    @SerializedName("features")
    public final String features;

    @SerializedName("upload")
    public final boolean upload;

    public final LiveFeatureResult copy(boolean z, String str) {
        return new LiveFeatureResult(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeatureResult)) {
            return false;
        }
        LiveFeatureResult liveFeatureResult = (LiveFeatureResult) obj;
        return this.upload == liveFeatureResult.upload && Intrinsics.areEqual(this.features, liveFeatureResult.features);
    }

    public int hashCode() {
        int i = (this.upload ? 1231 : 1237) * 31;
        String str = this.features;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeatureResult(upload=");
        sb.append(this.upload);
        sb.append(", features=");
        sb.append(this.features);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeatures() {
        return this.features;
    }

    public final boolean getUpload() {
        return this.upload;
    }

    public LiveFeatureResult() {
        this(false, null);
    }

    public LiveFeatureResult(boolean z, String str) {
        this.upload = z;
        this.features = str;
    }
}
