package com.bytedance.android.ec.core.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UltimateBuyCacheConfig implements Serializable {

    @SerializedName("cache_count")
    public int cacheCount;

    @SerializedName("expire_time")
    public final long expireTime;

    @SerializedName("scene_type_black_list")
    public final List<String> sceneTypeBlackList;

    public final UltimateBuyCacheConfig copy(int i, long j, List<String> list) {
        return new UltimateBuyCacheConfig(i, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UltimateBuyCacheConfig)) {
            return false;
        }
        UltimateBuyCacheConfig ultimateBuyCacheConfig = (UltimateBuyCacheConfig) obj;
        return this.cacheCount == ultimateBuyCacheConfig.cacheCount && this.expireTime == ultimateBuyCacheConfig.expireTime && Intrinsics.areEqual(this.sceneTypeBlackList, ultimateBuyCacheConfig.sceneTypeBlackList);
    }

    public int hashCode() {
        int i = this.cacheCount * 31;
        long j = this.expireTime;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.sceneTypeBlackList;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UltimateBuyCacheConfig(cacheCount=");
        sb.append(this.cacheCount);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append(", sceneTypeBlackList=");
        sb.append(this.sceneTypeBlackList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCacheCount() {
        return this.cacheCount;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final List<String> getSceneTypeBlackList() {
        return this.sceneTypeBlackList;
    }

    public UltimateBuyCacheConfig() {
        this(5, 300L, null);
    }

    public final void setCacheCount(int i) {
        this.cacheCount = i;
    }

    public UltimateBuyCacheConfig(int i, long j, List<String> list) {
        this.cacheCount = i;
        this.expireTime = j;
        this.sceneTypeBlackList = list;
    }
}
