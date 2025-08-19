package cn.ever.cloud.android.api;

import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.AssetQuery;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.VideoInfo;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface AssetApi {
    Object decrypt(String str, byte[] bArr, Continuation<? super byte[]> continuation);

    Object getAssetInfo(List<String> list, Continuation<? super List<? extends Asset>> continuation);

    Object getAssets(AssetQuery assetQuery, Continuation<? super PageData<Asset>> continuation);

    Object getVideoInfo(List<String> list, Continuation<? super List<VideoInfo>> continuation);
}
