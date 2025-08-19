package cn.ever.cloud.android;

import cn.ever.cloud.android.api.AlbumApi;
import cn.ever.cloud.android.api.AssetApi;
import cn.ever.cloud.android.api.DownloadApi;
import cn.ever.cloud.android.api.SyncApi;
import cn.ever.cloud.android.api.UploadApi;
import cn.ever.cloud.android.api.UserApi;
import cn.ever.cloud.android.api.impl.AlbumApiImpl;
import cn.ever.cloud.android.api.impl.AssetApiImpl;
import cn.ever.cloud.android.api.impl.DownloadApiImpl;
import cn.ever.cloud.android.api.impl.SyncApiImpl;
import cn.ever.cloud.android.api.impl.UploadApiImpl;
import cn.ever.cloud.android.api.impl.UserApiImpl;
import dagger.Module;

@Module
/* loaded from: classes6.dex */
public abstract class AndroidApiModule {
    public abstract AlbumApi bindAlbumApi(AlbumApiImpl albumApiImpl);

    public abstract AssetApi bindAssetApi(AssetApiImpl assetApiImpl);

    public abstract UploadApi bindBackupApi(UploadApiImpl uploadApiImpl);

    public abstract DownloadApi bindDownloadApi(DownloadApiImpl downloadApiImpl);

    public abstract SyncApi bindSyncApi(SyncApiImpl syncApiImpl);

    public abstract UserApi bindUserApi(UserApiImpl userApiImpl);
}
