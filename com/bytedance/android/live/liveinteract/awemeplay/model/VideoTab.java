package com.bytedance.android.live.liveinteract.awemeplay.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoTab implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final Integer type;

    public final VideoTab copy(Integer num, String str) {
        return new VideoTab(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoTab)) {
            return false;
        }
        VideoTab videoTab = (VideoTab) obj;
        return Intrinsics.areEqual(this.type, videoTab.type) && Intrinsics.areEqual(this.title, videoTab.title);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTab(type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public VideoTab() {
        this(null, null);
    }

    public VideoTab(Integer num, String str) {
        this.type = num;
        this.title = str;
    }
}
