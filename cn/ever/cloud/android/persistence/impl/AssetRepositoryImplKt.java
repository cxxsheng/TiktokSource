package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.LocalAsset;
import cn.ever.cloud.android.persistence.table.DbAlbumAssetRelation;
import cn.ever.cloud.android.persistence.table.DbCloudAsset;
import cn.ever.cloud.android.persistence.table.DbLocalAsset;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AssetRepositoryImplKt {
    public static final AlbumAssetRelation toAlbumAssetRelation(DbAlbumAssetRelation toAlbumAssetRelation) {
        Intrinsics.checkNotNullParameter(toAlbumAssetRelation, "$this$toAlbumAssetRelation");
        return new AlbumAssetRelation(toAlbumAssetRelation.getLinkId(), toAlbumAssetRelation.getAlbumId(), toAlbumAssetRelation.getLocalId(), toAlbumAssetRelation.getCloudId(), toAlbumAssetRelation.getAddTime(), toAlbumAssetRelation.getTakenTime(), toAlbumAssetRelation.getStatus());
    }

    public static final DbAlbumAssetRelation toDbAlbumAssetRelation(AlbumAssetRelation toDbAlbumAssetRelation) {
        Intrinsics.checkNotNullParameter(toDbAlbumAssetRelation, "$this$toDbAlbumAssetRelation");
        return new DbAlbumAssetRelation(toDbAlbumAssetRelation.getLinkId(), toDbAlbumAssetRelation.getAlbumId(), toDbAlbumAssetRelation.getLocalId(), toDbAlbumAssetRelation.getCloudId(), toDbAlbumAssetRelation.getAddTime(), toDbAlbumAssetRelation.getTakenTime(), toDbAlbumAssetRelation.getStatus());
    }

    public static final DbLocalAsset toDbLocalAsset(LocalAsset toDbLocalAsset) {
        Intrinsics.checkNotNullParameter(toDbLocalAsset, "$this$toDbLocalAsset");
        return new DbLocalAsset(toDbLocalAsset.getLocalId(), toDbLocalAsset.getUri(), toDbLocalAsset.getPath(), toDbLocalAsset.getTakenMs(), toDbLocalAsset.getDurationMs(), toDbLocalAsset.getMime(), toDbLocalAsset.getWidth(), toDbLocalAsset.getHeight(), toDbLocalAsset.getDeleteOnEnd());
    }

    public static final LocalAsset toLocalAsset(DbLocalAsset toLocalAsset) {
        Intrinsics.checkNotNullParameter(toLocalAsset, "$this$toLocalAsset");
        return new LocalAsset(toLocalAsset.getMediaId(), toLocalAsset.getUri(), toLocalAsset.getPath(), toLocalAsset.getTakenMs(), toLocalAsset.getDurationMs(), toLocalAsset.getMime(), toLocalAsset.getWidth(), toLocalAsset.getHeight(), toLocalAsset.getDeleteOnEnd());
    }

    public static final CloudAsset toCloudAsset(DbCloudAsset toCloudAsset) {
        Intrinsics.checkNotNullParameter(toCloudAsset, "$this$toCloudAsset");
        return new CloudAsset(toCloudAsset.getCloudId(), toCloudAsset.getMd5(), toCloudAsset.getTakenMs(), toCloudAsset.getDurationMs(), toCloudAsset.getType(), toCloudAsset.getSubType(), toCloudAsset.getMime(), toCloudAsset.getWidth(), toCloudAsset.getHeight(), toCloudAsset.getStatus(), toCloudAsset.getPreviewUrl(), toCloudAsset.getThumbnailUrl(), toCloudAsset.getKey(), toCloudAsset.getSize());
    }

    public static final DbCloudAsset toDbCloudAsset(CloudAsset toDbCloudAsset) {
        Intrinsics.checkNotNullParameter(toDbCloudAsset, "$this$toDbCloudAsset");
        return new DbCloudAsset(toDbCloudAsset.getCloudId(), toDbCloudAsset.getMd5(), toDbCloudAsset.getTakenMs(), toDbCloudAsset.getDurationMs(), toDbCloudAsset.getType(), toDbCloudAsset.getSubType(), toDbCloudAsset.getMime(), toDbCloudAsset.getWidth(), toDbCloudAsset.getHeight(), toDbCloudAsset.getStatus(), toDbCloudAsset.getPreviewUrl(), toDbCloudAsset.getThumbnailUrl(), toDbCloudAsset.getAesEncKey(), toDbCloudAsset.getSize());
    }
}
