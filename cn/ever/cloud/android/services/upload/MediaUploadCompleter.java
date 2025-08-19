package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.network.entity.NAsset;
import cn.ever.cloud.utils.Result;

/* loaded from: classes6.dex */
public interface MediaUploadCompleter {
    Result<Long> importCloudAsset(NAsset nAsset);

    MediaUploadCompleteExtra uploadCompleteExtra(UploadMedia uploadMedia);
}
