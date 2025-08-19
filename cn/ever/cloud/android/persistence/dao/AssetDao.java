package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbAlbumAssetRelation;
import cn.ever.cloud.android.persistence.table.DbCloudAsset;
import cn.ever.cloud.android.persistence.table.DbLocalAsset;
import java.util.List;

/* loaded from: classes6.dex */
public interface AssetDao {
    void deleteAlbumAssetRelations(List<DbAlbumAssetRelation> list);

    List<DbAlbumAssetRelation> getAlbumAssetRelation(long j);

    List<DbAlbumAssetRelation> getAlbumAssetRelations(long j, long j2, long j3, long j4, int i);

    List<DbAlbumAssetRelation> getAlbumAssetRelationsByCloudIds(List<Long> list);

    List<DbAlbumAssetRelation> getAlbumAssetRelationsByLinkIds(List<Long> list);

    List<DbCloudAsset> getCloudAssets(List<Long> list);

    List<DbLocalAsset> getLocalAssets(List<Long> list);

    List<Long> upsertAlbumAssetRelation(List<DbAlbumAssetRelation> list);

    List<Long> upsertCloudAsset(List<DbCloudAsset> list);

    List<Long> upsertLocalAsset(List<DbLocalAsset> list);
}
