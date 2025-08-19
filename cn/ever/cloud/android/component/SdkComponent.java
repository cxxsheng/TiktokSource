package cn.ever.cloud.android.component;

import cn.ever.cloud.android.AndroidApiModule;
import cn.ever.cloud.android.AndroidBackupModule;
import cn.ever.cloud.android.AndroidDatabaseModule;
import cn.ever.cloud.android.AndroidNetworkModule;
import cn.ever.cloud.android.AndroidPersistenceModule;
import cn.ever.cloud.android.AndroidUserModule;
import cn.ever.cloud.android.api.AlbumApi;
import cn.ever.cloud.android.api.AssetApi;
import cn.ever.cloud.android.api.DownloadApi;
import cn.ever.cloud.android.api.SyncApi;
import cn.ever.cloud.android.api.UploadApi;
import cn.ever.cloud.android.api.UserApi;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.runtime.SandboxManager;
import cn.ever.cloud.android.services.AlbumService;
import cn.ever.cloud.android.services.CheckStateService;
import cn.ever.cloud.android.services.download.DownloadService;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.auth.ITokenProvider;
import com.bytedance.retrofit2.Retrofit;
import dagger.BindsInstance;
import dagger.Component;

@Component(modules = {AndroidApiModule.class, AndroidDatabaseModule.class, AndroidPersistenceModule.class, AndroidNetworkModule.class, AndroidBackupModule.class, AndroidUserModule.class})
/* loaded from: classes6.dex */
public interface SdkComponent {

    public interface Builder {
        @BindsInstance
        Builder apiBundle(ApiBundle apiBundle);

        SdkComponent build();

        @BindsInstance
        Builder digestHasher(DigestHasher digestHasher);

        @BindsInstance
        Builder retrofit(Retrofit retrofit);

        @BindsInstance
        Builder runtimeExtManager(RuntimeExtManager runtimeExtManager);

        @BindsInstance
        Builder sandboxManager(SandboxManager sandboxManager);

        @BindsInstance
        Builder sdkScope(SdkScope sdkScope);

        @BindsInstance
        Builder tokenProvider(ITokenProvider iTokenProvider);
    }

    AlbumApi albumApi();

    AlbumService albumService();

    AssetApi assetApi();

    CheckStateService checkStateService();

    SdkDatabase database();

    DownloadApi downloadApi();

    DownloadService downloadService();

    SdkScope sdkScope();

    SyncApi syncApi();

    TaskService taskService();

    ITokenProvider tokenProvider();

    UploadApi uploadApi();

    UploadService uploadService();

    UserApi userApi();
}
