package cn.ever.cloud.android.remote;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.network.entity.NPagination;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PullUpdateResult {
    public final List<Album> albums;
    public final List<CloudAsset> assets;
    public final List<AlbumAssetRelation> deleted;
    public final NPagination pagination;
    public final List<AlbumAssetRelation> upsert;
    public final Storage userStorage;

    private Object[] getObjects() {
        return new Object[]{this.assets, this.albums, this.upsert, this.deleted, this.userStorage, this.pagination};
    }

    public final PullUpdateResult copy(List<CloudAsset> assets, List<Album> albums, List<AlbumAssetRelation> upsert, List<AlbumAssetRelation> deleted, Storage storage, NPagination nPagination) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(albums, "albums");
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        return new PullUpdateResult(assets, albums, upsert, deleted, storage, nPagination);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PullUpdateResult) {
            return CheckNpe.checkEqual(((PullUpdateResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PullUpdateResult:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Album> getAlbums() {
        return this.albums;
    }

    public final List<CloudAsset> getAssets() {
        return this.assets;
    }

    public final List<AlbumAssetRelation> getDeleted() {
        return this.deleted;
    }

    public final NPagination getPagination() {
        return this.pagination;
    }

    public final List<AlbumAssetRelation> getUpsert() {
        return this.upsert;
    }

    public final Storage getUserStorage() {
        return this.userStorage;
    }

    public PullUpdateResult(List<CloudAsset> assets, List<Album> albums, List<AlbumAssetRelation> upsert, List<AlbumAssetRelation> deleted, Storage storage, NPagination nPagination) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(albums, "albums");
        Intrinsics.checkNotNullParameter(upsert, "upsert");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        this.assets = assets;
        this.albums = albums;
        this.upsert = upsert;
        this.deleted = deleted;
        this.userStorage = storage;
        this.pagination = nPagination;
    }
}
