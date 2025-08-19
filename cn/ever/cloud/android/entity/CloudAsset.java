package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloudAsset {
    public static final Companion Companion = new Companion();
    public final String aesEncKey;
    public final long cloudId;
    public final Long durationMs;
    public final int height;
    public final String md5;
    public final String mime;
    public final String previewUrl;
    public final Long size;
    public final int status;
    public final String subType;
    public final long takenMs;
    public final String thumbnailUrl;
    public final int type;
    public final int width;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.cloudId), this.md5, Long.valueOf(this.takenMs), this.durationMs, Integer.valueOf(this.type), this.subType, this.mime, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.status), this.previewUrl, this.thumbnailUrl, this.aesEncKey, this.size};
    }

    public final CloudAsset copy(long j, String md5, long j2, Long l, int i, String str, String mime, int i2, int i3, int i4, String str2, String str3, String str4, Long l2) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(mime, "mime");
        return new CloudAsset(j, md5, j2, l, i, str, mime, i2, i3, i4, str2, str3, str4, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudAsset) {
            return CheckNpe.checkEqual(((CloudAsset) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudAsset:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAesEncKey() {
        return this.aesEncKey;
    }

    public final long getCloudId() {
        return this.cloudId;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getMime() {
        return this.mime;
    }

    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final long getTakenMs() {
        return this.takenMs;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isDeleted() {
        int i = this.status;
        if (i != 404 && i != 999) {
            return false;
        }
        return true;
    }

    public CloudAsset(long j, String md5, long j2, Long l, int i, String str, String mime, int i2, int i3, int i4, String str2, String str3, String str4, Long l2) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.cloudId = j;
        this.md5 = md5;
        this.takenMs = j2;
        this.durationMs = l;
        this.type = i;
        this.subType = str;
        this.mime = mime;
        this.width = i2;
        this.height = i3;
        this.status = i4;
        this.previewUrl = str2;
        this.thumbnailUrl = str3;
        this.aesEncKey = str4;
        this.size = l2;
    }
}
