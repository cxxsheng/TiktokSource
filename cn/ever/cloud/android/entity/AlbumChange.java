package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AlbumChange {
    public final List<Long> deleted;
    public final List<Album> upsert;

    private Object[] getObjects() {
        return new Object[]{this.upsert, this.deleted};
    }

    public final AlbumChange copy(List<Album> upsert, List<Long> deleted) {
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        return new AlbumChange(upsert, deleted);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AlbumChange) {
            return CheckNpe.checkEqual(((AlbumChange) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AlbumChange:%s,%s", getObjects());
    }

    public final List<Long> getDeleted() {
        return this.deleted;
    }

    public final List<Album> getUpsert() {
        return this.upsert;
    }

    public AlbumChange(List<Album> upsert, List<Long> deleted) {
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        this.upsert = upsert;
        this.deleted = deleted;
    }
}
