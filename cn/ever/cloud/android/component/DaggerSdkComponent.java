package cn.ever.cloud.android.component;

import X.C548530LWm;
import X.C548560LWp;
import X.InterfaceC343270DRa;
import cn.ever.cloud.android.AndroidDatabaseModule;
import cn.ever.cloud.android.AndroidDatabaseModule_ProvideSdkDatabaseFactory;
import cn.ever.cloud.android.AndroidNetworkModule;
import cn.ever.cloud.android.AndroidNetworkModule_BindApiClientFactory;
import cn.ever.cloud.android.AndroidUserModule;
import cn.ever.cloud.android.AndroidUserModule_ProvideUserIdFactory;
import cn.ever.cloud.android.MediaUploadCompleterImpl_Factory;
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
import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.impl.AlbumRepositoryImpl_Factory;
import cn.ever.cloud.android.persistence.impl.AssetRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.AssetRepositoryImpl_Factory;
import cn.ever.cloud.android.persistence.impl.KeyValueRepositoryImpl;
import cn.ever.cloud.android.persistence.impl.ToDelAssetRepoImpl;
import cn.ever.cloud.android.persistence.impl.ToDelAssetRepoImpl_Factory;
import cn.ever.cloud.android.persistence.impl.UploadTaskRepositoryImpl_Factory;
import cn.ever.cloud.android.persistence.impl.UserRepositoryImpl;
import cn.ever.cloud.android.remote.SyncRemoteRepo;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.runtime.SandboxManager;
import cn.ever.cloud.android.services.AlbumChangeEventBus;
import cn.ever.cloud.android.services.AlbumChangeEventBus_Factory;
import cn.ever.cloud.android.services.AlbumService;
import cn.ever.cloud.android.services.AlbumService_Factory;
import cn.ever.cloud.android.services.AssetService;
import cn.ever.cloud.android.services.AssetService_Factory;
import cn.ever.cloud.android.services.CheckStateService;
import cn.ever.cloud.android.services.SyncService;
import cn.ever.cloud.android.services.download.DownloadService;
import cn.ever.cloud.android.services.download.DownloadService_Factory;
import cn.ever.cloud.android.services.download.Downloader_Factory;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.TaskService_Factory;
import cn.ever.cloud.android.services.upload.UploadGuard_Factory;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.android.services.upload.UploadService_Factory;
import cn.ever.cloud.android.services.upload.Uploader_Factory;
import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.auth.ITokenProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Retrofit;

/* loaded from: classes6.dex */
public final class DaggerSdkComponent implements SdkComponent {
    public InterfaceC343270DRa<AlbumChangeEventBus> albumChangeEventBusProvider;
    public AlbumRepositoryImpl_Factory albumRepositoryImplProvider;
    public InterfaceC343270DRa<AlbumService> albumServiceProvider;
    public AndroidNetworkModule androidNetworkModule;
    public ApiBundle apiBundle;
    public InterfaceC343270DRa<ApiBundle> apiBundleProvider;
    public AssetRepositoryImpl_Factory assetRepositoryImplProvider;
    public AssetService_Factory assetServiceProvider;
    public AndroidNetworkModule_BindApiClientFactory bindApiClientProvider;
    public InterfaceC343270DRa<DigestHasher> digestHasherProvider;
    public InterfaceC343270DRa<DownloadService> downloadServiceProvider;
    public Downloader_Factory downloaderProvider;
    public MediaUploadCompleterImpl_Factory mediaUploadCompleterImplProvider;
    public InterfaceC343270DRa<SdkDatabase> provideSdkDatabaseProvider;
    public AndroidUserModule_ProvideUserIdFactory provideUserIdProvider;
    public Retrofit retrofit;
    public InterfaceC343270DRa<Retrofit> retrofitProvider;
    public InterfaceC343270DRa<RuntimeExtManager> runtimeExtManagerProvider;
    public InterfaceC343270DRa<SandboxManager> sandboxManagerProvider;
    public SdkScope sdkScope;
    public InterfaceC343270DRa<SdkScope> sdkScopeProvider;
    public InterfaceC343270DRa<TaskService> taskServiceProvider;
    public ToDelAssetRepoImpl_Factory toDelAssetRepoImplProvider;
    public InterfaceC343270DRa<ITokenProvider> tokenProvider;
    public ITokenProvider tokenProvider2;
    public InterfaceC343270DRa<UploadService> uploadServiceProvider;
    public UploadTaskRepositoryImpl_Factory uploadTaskRepositoryImplProvider;
    public Uploader_Factory uploaderProvider;

    @Override // cn.ever.cloud.android.component.SdkComponent
    public SdkScope sdkScope() {
        return this.sdkScope;
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public ITokenProvider tokenProvider() {
        return this.tokenProvider2;
    }

    public static final class Builder implements SdkComponent.Builder {
        public AndroidDatabaseModule androidDatabaseModule;
        public AndroidNetworkModule androidNetworkModule;
        public AndroidUserModule androidUserModule;
        public ApiBundle apiBundle;
        public DigestHasher digestHasher;
        public Retrofit retrofit;
        public RuntimeExtManager runtimeExtManager;
        public SandboxManager sandboxManager;
        public SdkScope sdkScope;
        public ITokenProvider tokenProvider;

        public Builder() {
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public SdkComponent build() {
            if (this.androidDatabaseModule == null) {
                this.androidDatabaseModule = new AndroidDatabaseModule();
            }
            if (this.androidUserModule == null) {
                this.androidUserModule = new AndroidUserModule();
            }
            if (this.androidNetworkModule == null) {
                this.androidNetworkModule = new AndroidNetworkModule();
            }
            if (this.retrofit != null) {
                if (this.digestHasher != null) {
                    if (this.sandboxManager != null) {
                        if (this.sdkScope != null) {
                            if (this.tokenProvider != null) {
                                if (this.apiBundle != null) {
                                    if (this.runtimeExtManager != null) {
                                        return new DaggerSdkComponent(this);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(RuntimeExtManager.class.getCanonicalName());
                                    sb.append(" must be set");
                                    throw new IllegalStateException(StringBuilderCache.release(sb));
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(ApiBundle.class.getCanonicalName());
                                sb2.append(" must be set");
                                throw new IllegalStateException(StringBuilderCache.release(sb2));
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(ITokenProvider.class.getCanonicalName());
                            sb3.append(" must be set");
                            throw new IllegalStateException(StringBuilderCache.release(sb3));
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(SdkScope.class.getCanonicalName());
                        sb4.append(" must be set");
                        throw new IllegalStateException(StringBuilderCache.release(sb4));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(SandboxManager.class.getCanonicalName());
                    sb5.append(" must be set");
                    throw new IllegalStateException(StringBuilderCache.release(sb5));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(DigestHasher.class.getCanonicalName());
                sb6.append(" must be set");
                throw new IllegalStateException(StringBuilderCache.release(sb6));
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(Retrofit.class.getCanonicalName());
            sb7.append(" must be set");
            throw new IllegalStateException(StringBuilderCache.release(sb7));
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder apiBundle(ApiBundle apiBundle) {
            apiBundle(apiBundle);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder digestHasher(DigestHasher digestHasher) {
            digestHasher(digestHasher);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder retrofit(Retrofit retrofit) {
            retrofit(retrofit);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder runtimeExtManager(RuntimeExtManager runtimeExtManager) {
            runtimeExtManager(runtimeExtManager);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder sandboxManager(SandboxManager sandboxManager) {
            sandboxManager(sandboxManager);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder sdkScope(SdkScope sdkScope) {
            sdkScope(sdkScope);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public /* bridge */ /* synthetic */ SdkComponent.Builder tokenProvider(ITokenProvider iTokenProvider) {
            tokenProvider(iTokenProvider);
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder apiBundle(ApiBundle apiBundle) {
            apiBundle.getClass();
            this.apiBundle = apiBundle;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder digestHasher(DigestHasher digestHasher) {
            digestHasher.getClass();
            this.digestHasher = digestHasher;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder retrofit(Retrofit retrofit) {
            retrofit.getClass();
            this.retrofit = retrofit;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder runtimeExtManager(RuntimeExtManager runtimeExtManager) {
            runtimeExtManager.getClass();
            this.runtimeExtManager = runtimeExtManager;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder sandboxManager(SandboxManager sandboxManager) {
            sandboxManager.getClass();
            this.sandboxManager = sandboxManager;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder sdkScope(SdkScope sdkScope) {
            sdkScope.getClass();
            this.sdkScope = sdkScope;
            return this;
        }

        @Override // cn.ever.cloud.android.component.SdkComponent.Builder
        public Builder tokenProvider(ITokenProvider iTokenProvider) {
            iTokenProvider.getClass();
            this.tokenProvider = iTokenProvider;
            return this;
        }
    }

    public static SdkComponent.Builder builder() {
        return new Builder();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public AlbumApi albumApi() {
        return getAlbumApiImpl();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public AssetApi assetApi() {
        return getAssetApiImpl();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public DownloadApi downloadApi() {
        return getDownloadApiImpl();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public SyncApi syncApi() {
        return getSyncApiImpl();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public UploadApi uploadApi() {
        return getUploadApiImpl();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public UserApi userApi() {
        return getUserApiImpl();
    }

    private ApiClient getApiClient() {
        return AndroidNetworkModule_BindApiClientFactory.proxyBindApiClient(this.androidNetworkModule, this.retrofit, this.tokenProvider2, this.apiBundle);
    }

    private AssetApiImpl getAssetApiImpl() {
        return new AssetApiImpl(getAssetService());
    }

    private AssetService getAssetService() {
        return new AssetService(getAssetRepositoryImpl(), getApiClient());
    }

    private KeyValueRepositoryImpl getKeyValueRepositoryImpl() {
        return new KeyValueRepositoryImpl(this.provideSdkDatabaseProvider.get());
    }

    private SyncApiImpl getSyncApiImpl() {
        return new SyncApiImpl(getSyncService());
    }

    private SyncRemoteRepo getSyncRemoteRepo() {
        return new SyncRemoteRepo(getApiClient(), getAssetRepositoryImpl());
    }

    private ToDelAssetRepoImpl getToDelAssetRepoImpl() {
        return new ToDelAssetRepoImpl(this.provideSdkDatabaseProvider.get());
    }

    private UserApiImpl getUserApiImpl() {
        return new UserApiImpl(getUserRepositoryImpl(), this.tokenProvider2);
    }

    private UserRepositoryImpl getUserRepositoryImpl() {
        return new UserRepositoryImpl(this.provideSdkDatabaseProvider.get());
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public AlbumService albumService() {
        return this.albumServiceProvider.get();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public SdkDatabase database() {
        return this.provideSdkDatabaseProvider.get();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public DownloadService downloadService() {
        return this.downloadServiceProvider.get();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public TaskService taskService() {
        return this.taskServiceProvider.get();
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public UploadService uploadService() {
        return this.uploadServiceProvider.get();
    }

    private AlbumApiImpl getAlbumApiImpl() {
        return new AlbumApiImpl(this.albumServiceProvider.get(), this.taskServiceProvider.get(), getAssetService());
    }

    private AssetRepositoryImpl getAssetRepositoryImpl() {
        return new AssetRepositoryImpl(this.provideSdkDatabaseProvider.get(), this.albumChangeEventBusProvider.get());
    }

    private DownloadApiImpl getDownloadApiImpl() {
        return new DownloadApiImpl(this.downloadServiceProvider.get(), getAssetRepositoryImpl(), this.taskServiceProvider.get());
    }

    private SyncService getSyncService() {
        return new SyncService(getAssetRepositoryImpl(), this.albumServiceProvider.get(), getSyncRemoteRepo(), getKeyValueRepositoryImpl(), getUserRepositoryImpl());
    }

    private UploadApiImpl getUploadApiImpl() {
        return new UploadApiImpl(this.uploadServiceProvider.get(), this.taskServiceProvider.get());
    }

    @Override // cn.ever.cloud.android.component.SdkComponent
    public CheckStateService checkStateService() {
        return new CheckStateService(getApiClient(), getAssetService(), getToDelAssetRepoImpl());
    }

    public DaggerSdkComponent(Builder builder) {
        initialize(builder);
    }

    private void initialize(Builder builder) {
        C548530LWm c548530LWmLIZ = C548530LWm.LIZ(builder.tokenProvider);
        this.tokenProvider = c548530LWmLIZ;
        AndroidUserModule_ProvideUserIdFactory androidUserModule_ProvideUserIdFactoryCreate = AndroidUserModule_ProvideUserIdFactory.create(builder.androidUserModule, c548530LWmLIZ);
        this.provideUserIdProvider = androidUserModule_ProvideUserIdFactoryCreate;
        this.provideSdkDatabaseProvider = C548560LWp.LIZ(AndroidDatabaseModule_ProvideSdkDatabaseFactory.create(builder.androidDatabaseModule, androidUserModule_ProvideUserIdFactoryCreate));
        C548530LWm c548530LWmLIZ2 = C548530LWm.LIZ(builder.sdkScope);
        this.sdkScopeProvider = c548530LWmLIZ2;
        this.albumChangeEventBusProvider = C548560LWp.LIZ(AlbumChangeEventBus_Factory.create(c548530LWmLIZ2));
        this.androidNetworkModule = builder.androidNetworkModule;
        this.retrofit = builder.retrofit;
        this.tokenProvider2 = builder.tokenProvider;
        this.apiBundle = builder.apiBundle;
        this.albumRepositoryImplProvider = AlbumRepositoryImpl_Factory.create(this.provideSdkDatabaseProvider);
        this.assetRepositoryImplProvider = AssetRepositoryImpl_Factory.create(this.provideSdkDatabaseProvider, this.albumChangeEventBusProvider);
        this.retrofitProvider = C548530LWm.LIZ(builder.retrofit);
        C548530LWm c548530LWmLIZ3 = C548530LWm.LIZ(builder.apiBundle);
        this.apiBundleProvider = c548530LWmLIZ3;
        AndroidNetworkModule_BindApiClientFactory androidNetworkModule_BindApiClientFactoryCreate = AndroidNetworkModule_BindApiClientFactory.create(builder.androidNetworkModule, this.retrofitProvider, this.tokenProvider, c548530LWmLIZ3);
        this.bindApiClientProvider = androidNetworkModule_BindApiClientFactoryCreate;
        this.assetServiceProvider = AssetService_Factory.create(this.assetRepositoryImplProvider, androidNetworkModule_BindApiClientFactoryCreate);
        this.digestHasherProvider = C548530LWm.LIZ(builder.digestHasher);
        this.sandboxManagerProvider = C548530LWm.LIZ(builder.sandboxManager);
        C548530LWm c548530LWmLIZ4 = C548530LWm.LIZ(builder.runtimeExtManager);
        this.runtimeExtManagerProvider = c548530LWmLIZ4;
        this.mediaUploadCompleterImplProvider = MediaUploadCompleterImpl_Factory.create(this.assetRepositoryImplProvider, this.assetServiceProvider, c548530LWmLIZ4);
        this.toDelAssetRepoImplProvider = ToDelAssetRepoImpl_Factory.create(this.provideSdkDatabaseProvider);
        this.uploaderProvider = Uploader_Factory.create(this.bindApiClientProvider, this.digestHasherProvider, this.sandboxManagerProvider, this.mediaUploadCompleterImplProvider, this.sdkScopeProvider, UploadGuard_Factory.create(), this.runtimeExtManagerProvider, this.toDelAssetRepoImplProvider);
        UploadTaskRepositoryImpl_Factory uploadTaskRepositoryImpl_FactoryCreate = UploadTaskRepositoryImpl_Factory.create(this.provideSdkDatabaseProvider);
        this.uploadTaskRepositoryImplProvider = uploadTaskRepositoryImpl_FactoryCreate;
        this.uploadServiceProvider = C548560LWp.LIZ(UploadService_Factory.create(this.uploaderProvider, uploadTaskRepositoryImpl_FactoryCreate, this.sdkScopeProvider));
        InterfaceC343270DRa<TaskService> interfaceC343270DRaLIZ = C548560LWp.LIZ(TaskService_Factory.create(this.sdkScopeProvider));
        this.taskServiceProvider = interfaceC343270DRaLIZ;
        this.albumServiceProvider = C548560LWp.LIZ(AlbumService_Factory.create(this.albumRepositoryImplProvider, this.assetRepositoryImplProvider, this.assetServiceProvider, this.uploadServiceProvider, interfaceC343270DRaLIZ, this.bindApiClientProvider, this.albumChangeEventBusProvider));
        Downloader_Factory downloader_FactoryCreate = Downloader_Factory.create(this.digestHasherProvider, this.bindApiClientProvider, this.sdkScopeProvider);
        this.downloaderProvider = downloader_FactoryCreate;
        this.downloadServiceProvider = C548560LWp.LIZ(DownloadService_Factory.create(this.sdkScopeProvider, downloader_FactoryCreate));
        this.sdkScope = builder.sdkScope;
    }
}
