package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcMedia {
    public final boolean deleteOnEnd;
    public final Long durationMs;
    public final int height;
    public final long mediaId;
    public final String mime;
    public final long takenMs;
    public final int type;
    public final String uriOrPath;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.mediaId), this.uriOrPath, Long.valueOf(this.takenMs), this.durationMs, Integer.valueOf(this.type), this.mime, Integer.valueOf(this.width), Integer.valueOf(this.height), Boolean.valueOf(this.deleteOnEnd)};
    }

    @Deprecated(message = "Deprecated")
    public static /* synthetic */ void getType$annotations() {
    }

    public final EcMedia copy(long j, String uriOrPath, long j2, Long l, int i, String mime, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(uriOrPath, "uriOrPath");
        Intrinsics.checkNotNullParameter(mime, "mime");
        return new EcMedia(j, uriOrPath, j2, l, i, mime, i2, i3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcMedia) {
            return CheckNpe.checkEqual(((EcMedia) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcMedia:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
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

    public final long getMediaId() {
        return this.mediaId;
    }

    public final String getMime() {
        return this.mime;
    }

    public final long getTakenMs() {
        return this.takenMs;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUriOrPath() {
        return this.uriOrPath;
    }

    public final int getWidth() {
        return this.width;
    }

    public EcMedia(long j, String uriOrPath, long j2, Long l, int i, String mime, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(uriOrPath, "uriOrPath");
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.mediaId = j;
        this.uriOrPath = uriOrPath;
        this.takenMs = j2;
        this.durationMs = l;
        this.type = i;
        this.mime = mime;
        this.width = i2;
        this.height = i3;
        this.deleteOnEnd = z;
    }
}
