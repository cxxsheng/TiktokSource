package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcAlbum {
    public static final Companion Companion = new Companion();
    public static final List<Long> PREDEFINE_ALBUM = CollectionsKt__CollectionsJVMKt.listOf(70005L);
    public final long albumId;
    public final EcAsset cover;
    public final long createAt;
    public final boolean isDeleted;
    public final String name;
    public final long updateAt;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.albumId), this.name, Long.valueOf(this.createAt), Long.valueOf(this.updateAt), this.cover, Boolean.valueOf(this.isDeleted)};
    }

    public final EcAlbum copy(long j, String name, long j2, long j3, EcAsset ecAsset, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new EcAlbum(j, name, j2, j3, ecAsset, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcAlbum) {
            return CheckNpe.checkEqual(((EcAlbum) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcAlbum:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final EcAsset getCover() {
        return this.cover;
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

    public static final class Companion {
        public final boolean isPredefineId(long j) {
            return EcAlbum.PREDEFINE_ALBUM.contains(Long.valueOf(j));
        }
    }

    public EcAlbum(long j, String name, long j2, long j3, EcAsset ecAsset, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.albumId = j;
        this.name = name;
        this.createAt = j2;
        this.updateAt = j3;
        this.cover = ecAsset;
        this.isDeleted = z;
    }
}
