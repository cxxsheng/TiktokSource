package cn.ever.cloud.android.entity;

import cn.ever.cloud.android.entity.AssetIdUtil;
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.error.ClientError;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public class Asset {
    public static final Companion Companion = new Companion();
    public final String assetId;
    public CloudAsset cloudAsset;
    public LocalAsset localAsset;

    public final String getAssetId() {
        return this.assetId;
    }

    public final CloudAsset getCloudAsset$sdk_impl_douyin_release() {
        return this.cloudAsset;
    }

    public final LocalAsset getLocalAsset$sdk_impl_douyin_release() {
        return this.localAsset;
    }

    public final Long getCloudId() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return Long.valueOf(cloudAsset.getCloudId());
        }
        return null;
    }

    public final String getKey$sdk_impl_douyin_release() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.getAesEncKey();
        }
        return null;
    }

    public final Long getMediaId() {
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            return Long.valueOf(localAsset.getLocalId());
        }
        return null;
    }

    public final String getPath() {
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            return localAsset.getPath();
        }
        return null;
    }

    public final String getPreviewUrl() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.getPreviewUrl();
        }
        return null;
    }

    public final Long getSize() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.getSize();
        }
        return null;
    }

    public final String getThumbnailUrl() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.getThumbnailUrl();
        }
        return null;
    }

    public final String getUri() {
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            return localAsset.getUri();
        }
        return null;
    }

    public final boolean isDeleted() {
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.isDeleted();
        }
        return false;
    }

    public final Long getDuration() {
        Long durationMs;
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null && (durationMs = cloudAsset.getDurationMs()) != null) {
            return durationMs;
        }
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            return localAsset.getDurationMs();
        }
        return null;
    }

    public final int getHeight() {
        int height;
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            height = cloudAsset.getHeight();
        } else {
            LocalAsset localAsset = this.localAsset;
            if (localAsset != null) {
                height = localAsset.getHeight();
            } else {
                return 0;
            }
        }
        Integer numValueOf = Integer.valueOf(height);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final String getMime() {
        String mime;
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null && (mime = cloudAsset.getMime()) != null) {
            return mime;
        }
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            return localAsset.getMime();
        }
        return null;
    }

    public final int getType() {
        String mime;
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            return cloudAsset.getType();
        }
        Companion companion = Companion;
        LocalAsset localAsset = this.localAsset;
        if (localAsset != null) {
            mime = localAsset.getMime();
        } else {
            mime = null;
        }
        return companion.getTypeByMime(KotlinExtKt.getOrDefault(mime));
    }

    public final int getWidth() {
        int width;
        CloudAsset cloudAsset = this.cloudAsset;
        if (cloudAsset != null) {
            width = cloudAsset.getWidth();
        } else {
            LocalAsset localAsset = this.localAsset;
            if (localAsset != null) {
                width = localAsset.getWidth();
            } else {
                return 0;
            }
        }
        Integer numValueOf = Integer.valueOf(width);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void setCloudAsset$sdk_impl_douyin_release(CloudAsset cloudAsset) {
        this.cloudAsset = cloudAsset;
    }

    public final void setLocalAsset$sdk_impl_douyin_release(LocalAsset localAsset) {
        this.localAsset = localAsset;
    }

    public final Asset attachCloud$sdk_impl_douyin_release(CloudAsset cloudAsset) {
        Intrinsics.checkNotNullParameter(cloudAsset, "cloudAsset");
        this.cloudAsset = cloudAsset;
        return this;
    }

    public final Asset attachLocal$sdk_impl_douyin_release(LocalAsset localAsset) {
        Intrinsics.checkNotNullParameter(localAsset, "localAsset");
        this.localAsset = localAsset;
        return this;
    }

    public Asset(String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.assetId = assetId;
    }

    public static final class Companion {
        public final int getTypeByMime(String str) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
                return 1;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(str, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                return 0;
            }
            return 2;
        }

        public final Asset fromCloud(CloudAsset cloudAsset, long j) {
            Intrinsics.checkNotNullParameter(cloudAsset, "cloudAsset");
            if (j != 0) {
                Asset asset = new Asset(AssetIdUtil.INSTANCE.idToString(j, AssetIdUtil.AssetIdType.LINK_ID));
                asset.attachCloud$sdk_impl_douyin_release(cloudAsset);
                return asset;
            }
            throw ClientError.Companion.internal("create fromCloud linkId empty");
        }

        public final Asset fromLocal(LocalAsset localAsset, long j) {
            String strIdToString;
            Intrinsics.checkNotNullParameter(localAsset, "localAsset");
            if (j != 0) {
                strIdToString = AssetIdUtil.INSTANCE.idToString(j, AssetIdUtil.AssetIdType.LINK_ID);
            } else {
                strIdToString = AssetIdUtil.INSTANCE.idToString(localAsset.getLocalId(), AssetIdUtil.AssetIdType.LOCAL_ID);
            }
            Asset asset = new Asset(strIdToString);
            asset.attachLocal$sdk_impl_douyin_release(localAsset);
            return asset;
        }
    }
}
