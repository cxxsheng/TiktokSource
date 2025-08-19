package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EndLivePreviewVideo {

    @SerializedName("video_cover")
    public final IImageModel LIZ;

    @SerializedName("item_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndLivePreviewVideo)) {
            return false;
        }
        EndLivePreviewVideo endLivePreviewVideo = (EndLivePreviewVideo) obj;
        return Intrinsics.areEqual(this.LIZ, endLivePreviewVideo.LIZ) && Intrinsics.areEqual(this.LIZIZ, endLivePreviewVideo.LIZIZ);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndLivePreviewVideo(videoCover=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EndLivePreviewVideo() {
        this(null, null);
    }

    public EndLivePreviewVideo(IImageModel iImageModel, String str) {
        this.LIZ = iImageModel;
        this.LIZIZ = str;
    }
}
