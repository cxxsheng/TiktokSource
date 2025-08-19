package cn.ever.cloud.android.persistence.table;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DbAlbum {
    public final long albumId;
    public final Long coverLink;
    public final String coverMd5;
    public final long createAt;
    public final boolean isDeleted;
    public final String name;
    public final long updateAt;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.albumId), this.name, Long.valueOf(this.createAt), Long.valueOf(this.updateAt), Boolean.valueOf(this.isDeleted), this.coverLink, this.coverMd5};
    }

    public final DbAlbum copy(long j, String name, long j2, long j3, boolean z, Long l, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new DbAlbum(j, name, j2, j3, z, l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbAlbum) {
            return CheckNpe.checkEqual(((DbAlbum) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DbAlbum:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final Long getCoverLink() {
        return this.coverLink;
    }

    public final String getCoverMd5() {
        return this.coverMd5;
    }

    public final long getCreateAt() {
        return this.createAt;
    }

    public final String getName() {
        return this.name;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public DbAlbum(long j, String name, long j2, long j3, boolean z, Long l, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.albumId = j;
        this.name = name;
        this.createAt = j2;
        this.updateAt = j3;
        this.isDeleted = z;
        this.coverLink = l;
        this.coverMd5 = str;
    }
}
