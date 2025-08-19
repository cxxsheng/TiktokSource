package cn.ever.cloud.sdk.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcAsset {
    public final String assetId;
    public final Long cloudId;
    public final Long durationMs;
    public final int height;
    public final boolean isDeleted;
    public final Long mediaId;
    public final String mime;
    public final String path;
    public final String previewUrl;
    public final Long size;
    public final String thumbnailUrl;
    public final int type;
    public final String uri;
    public final int width;

    public final String getAssetId() {
        return this.assetId;
    }

    public final Long getCloudId() {
        return this.cloudId;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Long getMediaId() {
        return this.mediaId;
    }

    public final String getMime() {
        return this.mime;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public final boolean isVideo() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public final boolean hasCloud() {
        Long l = this.cloudId;
        if (l != null && l.longValue() != 0) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "the result inaccurate")
    public final boolean hasLocal() {
        try {
            if (this.mediaId == null) {
                return false;
            }
            String str = this.path;
            if (str == null || str.length() == 0 || !new File(this.path).exists()) {
                String str2 = this.uri;
                if (str2 == null || str2.length() == 0) {
                    return false;
                }
                if (!new File(this.uri).exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAsset(assetId=");
        sb.append(this.assetId);
        sb.append('\n');
        sb.append("path: ");
        sb.append(this.path);
        sb.append('\n');
        sb.append("width: ");
        sb.append(this.width);
        sb.append('\n');
        sb.append("height: ");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EcAsset(String assetId, Long l, String str, String str2, Long l2, int i, int i2, String str3, Long l3, Long l4, int i3, boolean z, String str4, String str5) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.assetId = assetId;
        this.mediaId = l;
        this.path = str;
        this.uri = str2;
        this.cloudId = l2;
        this.width = i;
        this.height = i2;
        this.mime = str3;
        this.durationMs = l3;
        this.size = l4;
        this.type = i3;
        this.isDeleted = z;
        this.previewUrl = str4;
        this.thumbnailUrl = str5;
    }
}
