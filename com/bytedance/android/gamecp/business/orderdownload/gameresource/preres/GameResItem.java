package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameResItem {

    @SerializedName("resource_info")
    public GResourceInfo resourceInfo;

    @SerializedName("shelved_time")
    public long shelvedTime;

    @SerializedName("use_res")
    public boolean useRes;

    public final GameResItem copy(long j, GResourceInfo gResourceInfo, boolean z) {
        return new GameResItem(j, gResourceInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameResItem)) {
            return false;
        }
        GameResItem gameResItem = (GameResItem) obj;
        return this.shelvedTime == gameResItem.shelvedTime && Intrinsics.areEqual(this.resourceInfo, gameResItem.resourceInfo) && this.useRes == gameResItem.useRes;
    }

    public int hashCode() {
        long j = this.shelvedTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        GResourceInfo gResourceInfo = this.resourceInfo;
        return ((i + (gResourceInfo == null ? 0 : gResourceInfo.hashCode())) * 31) + (this.useRes ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameResItem(shelvedTime=");
        sb.append(this.shelvedTime);
        sb.append(", resourceInfo=");
        sb.append(this.resourceInfo);
        sb.append(", useRes=");
        sb.append(this.useRes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GResourceInfo getResourceInfo() {
        return this.resourceInfo;
    }

    public final long getShelvedTime() {
        return this.shelvedTime;
    }

    public final boolean getUseRes() {
        return this.useRes;
    }

    public GameResItem() {
        this(0L, null, false);
    }

    public final void setResourceInfo(GResourceInfo gResourceInfo) {
        this.resourceInfo = gResourceInfo;
    }

    public final void setShelvedTime(long j) {
        this.shelvedTime = j;
    }

    public final void setUseRes(boolean z) {
        this.useRes = z;
    }

    public GameResItem(long j, GResourceInfo gResourceInfo, boolean z) {
        this.shelvedTime = j;
        this.resourceInfo = gResourceInfo;
        this.useRes = z;
    }
}
