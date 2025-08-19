package cn.ever.cloud.android;

import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.LocalAsset;
import cn.ever.cloud.android.remote.SyncRemoteRepoKt;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.services.AssetService;
import cn.ever.cloud.android.services.upload.MediaUploadCompleteExtra;
import cn.ever.cloud.android.services.upload.MediaUploadCompleter;
import cn.ever.cloud.android.services.upload.UploadMedia;
import cn.ever.cloud.network.entity.NAsset;
import cn.ever.cloud.network.entity.NTagV2;
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.Result;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaUploadCompleterImpl implements MediaUploadCompleter {
    public final AssetRepository assetRepository;
    public final AssetService assetService;
    public final RuntimeExtManager runtimeExtManager;

    @Override // cn.ever.cloud.android.services.upload.MediaUploadCompleter
    public MediaUploadCompleteExtra uploadCompleteExtra(UploadMedia media) {
        Intrinsics.checkNotNullParameter(media, "media");
        AlbumAssetRelation albumAssetRelationByLinkId = this.assetRepository.getAlbumAssetRelationByLinkId(media.getLinkId());
        if (albumAssetRelationByLinkId != null) {
            Asset asset = (Asset) CollectionsKt___CollectionsKt.firstOrNull((List) this.assetService.getAssetInfo(CollectionsKt__CollectionsJVMKt.listOf(media.getAssetId())));
            if (asset != null) {
                LocalAsset localAsset$sdk_impl_douyin_release = asset.getLocalAsset$sdk_impl_douyin_release();
                if (localAsset$sdk_impl_douyin_release != null) {
                    return new MediaUploadCompleteExtra(localAsset$sdk_impl_douyin_release.getTakenMs(), localAsset$sdk_impl_douyin_release.getTakenMs(), localAsset$sdk_impl_douyin_release.getWidth(), localAsset$sdk_impl_douyin_release.getHeight(), 0, localAsset$sdk_impl_douyin_release.getDurationMs(), albumAssetRelationByLinkId.getAddTime(), asset.getType());
                }
                throw new ClientError(ErrorCode.CLIENT_ASSET_NOT_FOUND);
            }
            throw new ClientError(ErrorCode.CLIENT_ASSET_NOT_FOUND);
        }
        throw new ClientError(ErrorCode.CLIENT_ASSET_NOT_FOUND);
    }

    @Override // cn.ever.cloud.android.services.upload.MediaUploadCompleter
    public Result<Long> importCloudAsset(NAsset cloudAsset) {
        Intrinsics.checkNotNullParameter(cloudAsset, "cloudAsset");
        try {
            CloudAsset cloudAsset2 = SyncRemoteRepoKt.toCloudAsset(cloudAsset);
            this.assetRepository.upsertCloudAssets(CollectionsKt__CollectionsJVMKt.listOf(cloudAsset2));
            ArrayList arrayList = new ArrayList();
            for (NTagV2 nTagV2 : cloudAsset.getTagsV2()) {
                arrayList.add(new AlbumAssetRelation(KotlinExtKt.getOrDefault(nTagV2.getLinkId()), nTagV2.getTagId(), 0L, cloudAsset.getId(), nTagV2.getAddedAtUtc(), KotlinExtKt.getOrDefault(cloudAsset.getTakenUtc()), (int) KotlinExtKt.getOrDefault(Long.valueOf(cloudAsset.getStatus()))));
            }
            this.assetRepository.upsertAlbumAssetRelation(arrayList);
            return Result.Companion.success(Long.valueOf(cloudAsset2.getCloudId()));
        } catch (Exception e) {
            return Result.Companion.failure(e);
        }
    }

    public MediaUploadCompleterImpl(AssetRepository assetRepository, AssetService assetService, RuntimeExtManager runtimeExtManager) {
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(runtimeExtManager, "runtimeExtManager");
        this.assetRepository = assetRepository;
        this.assetService = assetService;
        this.runtimeExtManager = runtimeExtManager;
    }
}
