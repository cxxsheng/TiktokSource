package cn.ever.cloud.android.entity;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ThumbnailInfo {
    public final String resolution;
    public final ByteBuffer thumbnail;

    public final String getResolution() {
        return this.resolution;
    }

    public final ByteBuffer getThumbnail() {
        return this.thumbnail;
    }

    public ThumbnailInfo(String resolution, ByteBuffer thumbnail) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.resolution = resolution;
        this.thumbnail = thumbnail;
    }
}
