package com.bytedance.android.gamecp.host_api.cloudgame;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoRecordRequest {
    public final int LIZ;
    public final VideoRecordListener LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRecordRequest)) {
            return false;
        }
        VideoRecordRequest videoRecordRequest = (VideoRecordRequest) obj;
        return this.LIZ == videoRecordRequest.LIZ && Intrinsics.areEqual(this.LIZIZ, videoRecordRequest.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        VideoRecordListener videoRecordListener = this.LIZIZ;
        return i + (videoRecordListener == null ? 0 : videoRecordListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordRequest(bitRate=");
        sb.append(this.LIZ);
        sb.append(", videoRecordListener=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VideoRecordRequest() {
        this(0, null);
    }

    public VideoRecordRequest(int i, VideoRecordListener videoRecordListener) {
        this.LIZ = i;
        this.LIZIZ = videoRecordListener;
    }
}
