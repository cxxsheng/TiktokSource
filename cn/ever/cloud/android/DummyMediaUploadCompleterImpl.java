package cn.ever.cloud.android;

import cn.ever.cloud.android.services.upload.MediaUploadCompleteExtra;
import cn.ever.cloud.android.services.upload.MediaUploadCompleter;
import cn.ever.cloud.android.services.upload.UploadMedia;
import cn.ever.cloud.network.entity.NAsset;
import cn.ever.cloud.utils.Result;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DummyMediaUploadCompleterImpl implements MediaUploadCompleter {
    @Override // cn.ever.cloud.android.services.upload.MediaUploadCompleter
    public Result<Long> importCloudAsset(NAsset cloudAsset) {
        Intrinsics.checkNotNullParameter(cloudAsset, "cloudAsset");
        return Result.Companion.success(0L);
    }

    @Override // cn.ever.cloud.android.services.upload.MediaUploadCompleter
    public MediaUploadCompleteExtra uploadCompleteExtra(UploadMedia media) {
        Intrinsics.checkNotNullParameter(media, "media");
        return new MediaUploadCompleteExtra(System.currentTimeMillis(), System.currentTimeMillis(), 0L, 0L, 0, 0L, System.currentTimeMillis(), 0);
    }
}
