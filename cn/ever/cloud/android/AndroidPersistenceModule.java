package cn.ever.cloud.android;

import cn.ever.cloud.android.persistence.impl.AlbumRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.AssetRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.KeyValueRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.ToDelAssetRepoImpl;
import cn.ever.cloud.android.persistence.impl.UploadTaskRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.UserRepositoryImpl;
import cn.ever.cloud.android.repo.AlbumRepository;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.repo.KeyValueRepository;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import cn.ever.cloud.android.repo.UploadTaskRepository;
import cn.ever.cloud.android.repo.UserRepository;
import dagger.Module;

@Module
/* loaded from: classes6.dex */
public abstract class AndroidPersistenceModule {
    public abstract AlbumRepository bindAlbumRepository(AlbumRepositoryImpl albumRepositoryImpl);

    public abstract AssetRepository bindAssetRepository(AssetRepositoryImpl assetRepositoryImpl);

    public abstract KeyValueRepository bindKeyValueRepository(KeyValueRepositoryImpl keyValueRepositoryImpl);

    public abstract ToDelAssetRepository bindTodoAssetRepository(ToDelAssetRepoImpl toDelAssetRepoImpl);

    public abstract UploadTaskRepository bindUploadRepository(UploadTaskRepositoryImpl uploadTaskRepositoryImpl);

    public abstract UserRepository bindUserRepository(UserRepositoryImpl userRepositoryImpl);
}
