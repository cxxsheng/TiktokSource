package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LocalAsset {
    public final boolean deleteOnEnd;
    public final Long durationMs;
    public final int height;
    public final long localId;
    public final String mime;
    public final String path;
    public final long takenMs;
    public final String uri;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.localId), this.uri, this.path, Long.valueOf(this.takenMs), this.durationMs, this.mime, Integer.valueOf(this.width), Integer.valueOf(this.height), Boolean.valueOf(this.deleteOnEnd)};
    }

    public final LocalAsset copy(long j, String str, String str2, long j2, Long l, String mime, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        return new LocalAsset(j, str, str2, j2, l, mime, i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalAsset) {
            return CheckNpe.checkEqual(((LocalAsset) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocalAsset:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getDeleteOnEnd() {
        return this.deleteOnEnd;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public final String getMime() {
        return this.mime;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getTakenMs() {
        return this.takenMs;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public LocalAsset(long j, String str, String str2, long j2, Long l, String mime, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.localId = j;
        this.uri = str;
        this.path = str2;
        this.takenMs = j2;
        this.durationMs = l;
        this.mime = mime;
        this.width = i;
        this.height = i2;
        this.deleteOnEnd = z;
    }
}
