package cn.ever.cloud.android.services.upload;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class MediaUploadCompleteExtra {
    public final int assetType;
    public final long createdAtUtc;
    public final Long durationMs;
    public final long height;
    public final int orientation;
    public final long tagAddedAtUtc;
    public final long takenAtUtc;
    public final long width;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.takenAtUtc), Long.valueOf(this.createdAtUtc), Long.valueOf(this.width), Long.valueOf(this.height), Integer.valueOf(this.orientation), this.durationMs, Long.valueOf(this.tagAddedAtUtc), Integer.valueOf(this.assetType)};
    }

    public final MediaUploadCompleteExtra copy(long j, long j2, long j3, long j4, int i, Long l, long j5, int i2) {
        return new MediaUploadCompleteExtra(j, j2, j3, j4, i, l, j5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaUploadCompleteExtra) {
            return CheckNpe.checkEqual(((MediaUploadCompleteExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaUploadCompleteExtra:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAssetType() {
        return this.assetType;
    }

    public final long getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final long getHeight() {
        return this.height;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final long getTagAddedAtUtc() {
        return this.tagAddedAtUtc;
    }

    public final long getTakenAtUtc() {
        return this.takenAtUtc;
    }

    public final long getWidth() {
        return this.width;
    }

    public MediaUploadCompleteExtra(long j, long j2, long j3, long j4, int i, Long l, long j5, int i2) {
        this.takenAtUtc = j;
        this.createdAtUtc = j2;
        this.width = j3;
        this.height = j4;
        this.orientation = i;
        this.durationMs = l;
        this.tagAddedAtUtc = j5;
        this.assetType = i2;
    }
}
