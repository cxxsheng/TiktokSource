package com.bytedance.android.gamecp.hybrid_api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LoadImageResult {
    public final boolean hitCache;
    public final String sense;
    public final String url;

    public final LoadImageResult copy(boolean z, String sense, String str) {
        Intrinsics.checkNotNullParameter(sense, "sense");
        return new LoadImageResult(z, sense, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadImageResult)) {
            return false;
        }
        LoadImageResult loadImageResult = (LoadImageResult) obj;
        return this.hitCache == loadImageResult.hitCache && Intrinsics.areEqual(this.sense, loadImageResult.sense) && Intrinsics.areEqual(this.url, loadImageResult.url);
    }

    public int hashCode() {
        int iHashCode = (((this.hitCache ? 1231 : 1237) * 31) + this.sense.hashCode()) * 31;
        String str = this.url;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadImageResult(hitCache=");
        sb.append(this.hitCache);
        sb.append(", sense=");
        sb.append(this.sense);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHitCache() {
        return this.hitCache;
    }

    public final String getSense() {
        return this.sense;
    }

    public final String getUrl() {
        return this.url;
    }

    public LoadImageResult(boolean z, String sense, String str) {
        Intrinsics.checkNotNullParameter(sense, "sense");
        this.hitCache = z;
        this.sense = sense;
        this.url = str;
    }
}
