package cn.ever.cloud.sdk.entity;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcThumbnailInfo {
    public final String resolution;
    public final ByteBuffer thumbnail;

    public final String getResolution() {
        return this.resolution;
    }

    public final ByteBuffer getThumbnail() {
        return this.thumbnail;
    }

    public EcThumbnailInfo(String resolution, ByteBuffer thumbnail) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.resolution = resolution;
        this.thumbnail = thumbnail;
    }
}
