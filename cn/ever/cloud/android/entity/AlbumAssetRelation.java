package cn.ever.cloud.android.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class AlbumAssetRelation {
    public final long addTime;
    public final long albumId;
    public final long cloudId;
    public final long linkId;
    public final long localId;
    public final int status;
    public final long takenTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.linkId), Long.valueOf(this.albumId), Long.valueOf(this.localId), Long.valueOf(this.cloudId), Long.valueOf(this.addTime), Long.valueOf(this.takenTime), Integer.valueOf(this.status)};
    }

    public final AlbumAssetRelation copy(long j, long j2, long j3, long j4, long j5, long j6, int i) {
        return new AlbumAssetRelation(j, j2, j3, j4, j5, j6, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AlbumAssetRelation) {
            return CheckNpe.checkEqual(((AlbumAssetRelation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AlbumAssetRelation:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAddTime() {
        return this.addTime;
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final long getCloudId() {
        return this.cloudId;
    }

    public final long getLinkId() {
        return this.linkId;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTakenTime() {
        return this.takenTime;
    }

    public final boolean hasCloud() {
        if (this.cloudId != 0) {
            return true;
        }
        return false;
    }

    public final boolean hasLocal() {
        if (this.localId != 0) {
            return true;
        }
        return false;
    }

    public final String getAssetId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("2_");
        sb.append(this.linkId);
        return StringBuilderCache.release(sb);
    }

    public final AlbumAssetRelation attachLocal(Long l) {
        if (l == null || l.longValue() == 0) {
            return this;
        }
        return copy(this.linkId, this.albumId, l.longValue(), this.cloudId, this.addTime, this.takenTime, this.status);
    }

    public AlbumAssetRelation(long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.linkId = j;
        this.albumId = j2;
        this.localId = j3;
        this.cloudId = j4;
        this.addTime = j5;
        this.takenTime = j6;
        this.status = i;
    }
}
