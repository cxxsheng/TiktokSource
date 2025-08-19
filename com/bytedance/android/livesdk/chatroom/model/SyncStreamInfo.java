package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SyncStreamInfo {

    @SerializedName("info")
    public String info;

    @SerializedName("key")
    public final String key;

    @SerializedName("timestamp")
    public final long timestamp;

    public final SyncStreamInfo copy(long j, String str, String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new SyncStreamInfo(j, str, info);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncStreamInfo)) {
            return false;
        }
        SyncStreamInfo syncStreamInfo = (SyncStreamInfo) obj;
        return this.timestamp == syncStreamInfo.timestamp && Intrinsics.areEqual(this.key, syncStreamInfo.key) && Intrinsics.areEqual(this.info, syncStreamInfo.info);
    }

    public int hashCode() {
        long j = this.timestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.key;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.info.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncStreamInfo(timestamp=");
        sb.append(this.timestamp);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", info=");
        sb.append(this.info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public SyncStreamInfo() {
        this(0L, "", "");
    }

    public final void setInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.info = str;
    }

    public SyncStreamInfo(long j, String str, String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.timestamp = j;
        this.key = str;
        this.info = info;
    }
}
