package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.LocalAsset;
import java.util.List;

/* loaded from: classes6.dex */
public interface AssetRepository {
    void deleteAlbumAssetRelations(List<AlbumAssetRelation> list);

    List<AlbumAssetRelation> getAlbumAssetRelation(long j, long j2, long j3, long j4, int i);

    List<AlbumAssetRelation> getAlbumAssetRelationByAlbumId(long j);

    AlbumAssetRelation getAlbumAssetRelationByLinkId(long j);

    List<AlbumAssetRelation> getAlbumAssetRelationsByCloudId(List<Long> list);

    List<AlbumAssetRelation> getAlbumAssetRelationsByLinkId(List<Long> list);

    List<CloudAsset> getCloudAssets(List<Long> list);

    List<LocalAsset> getLocalAssets(List<Long> list);

    void upsertAlbumAssetRelation(List<AlbumAssetRelation> list);

    void upsertCloudAssets(List<CloudAsset> list);

    void upsertLocalAssets(List<LocalAsset> list);
}
