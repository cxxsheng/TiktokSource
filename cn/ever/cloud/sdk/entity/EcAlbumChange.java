package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EcAlbumChange {
    public final List<Long> deleted;
    public final List<EcAlbum> upsert;

    private Object[] getObjects() {
        return new Object[]{this.upsert, this.deleted};
    }

    public final EcAlbumChange copy(List<EcAlbum> upsert, List<Long> deleted) {
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        return new EcAlbumChange(upsert, deleted);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcAlbumChange) {
            return CheckNpe.checkEqual(((EcAlbumChange) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcAlbumChange:%s,%s", getObjects());
    }

    public final List<Long> getDeleted() {
        return this.deleted;
    }

    public final List<EcAlbum> getUpsert() {
        return this.upsert;
    }

    public EcAlbumChange(List<EcAlbum> upsert, List<Long> deleted) {
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        this.upsert = upsert;
        this.deleted = deleted;
    }
}
