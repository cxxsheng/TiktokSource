package com.bytedance.android.ec.model.response;

import X.C0CWA;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoExtraInfo {

    @SerializedName("head_video")
    public final HeadVideoExtraInfo LIZ;

    @SerializedName("more_video")
    public final C0CWA LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoExtraInfo)) {
            return false;
        }
        VideoExtraInfo videoExtraInfo = (VideoExtraInfo) obj;
        return Intrinsics.areEqual(this.LIZ, videoExtraInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoExtraInfo.LIZIZ);
    }

    public int hashCode() {
        HeadVideoExtraInfo headVideoExtraInfo = this.LIZ;
        int iHashCode = (headVideoExtraInfo == null ? 0 : headVideoExtraInfo.hashCode()) * 31;
        C0CWA c0cwa = this.LIZIZ;
        return iHashCode + (c0cwa != null ? c0cwa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoExtraInfo(head=");
        sb.append(this.LIZ);
        sb.append(", more=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0CWA LIZ() {
        return this.LIZIZ;
    }

    public final HeadVideoExtraInfo getHead() {
        return this.LIZ;
    }

    public VideoExtraInfo() {
        this(null, null);
    }

    public VideoExtraInfo(HeadVideoExtraInfo headVideoExtraInfo, C0CWA c0cwa) {
        this.LIZ = headVideoExtraInfo;
        this.LIZIZ = c0cwa;
    }
}
