package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GroupAvatarTimeStruct implements Serializable {

    @SerializedName("time")
    public final long timestamp;

    @SerializedName("avatar")
    public final String url;

    public final GroupAvatarTimeStruct copy(String str, long j) {
        return new GroupAvatarTimeStruct(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupAvatarTimeStruct)) {
            return false;
        }
        GroupAvatarTimeStruct groupAvatarTimeStruct = (GroupAvatarTimeStruct) obj;
        return Intrinsics.areEqual(this.url, groupAvatarTimeStruct.url) && this.timestamp == groupAvatarTimeStruct.timestamp;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.timestamp;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAvatarTimeStruct(url=");
        sb.append(this.url);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getUrl() {
        return this.url;
    }

    public GroupAvatarTimeStruct() {
        this(null, 0L);
    }

    public GroupAvatarTimeStruct(String str, long j) {
        this.url = str;
        this.timestamp = j;
    }
}
