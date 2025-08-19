package cn.ever.cloud.android.services.upload;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.runtime.SandboxManager;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class Uploader_Factory implements InterfaceC343630DSk<Uploader> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<DigestHasher> hasherProvider;
    public final InterfaceC343270DRa<ToDelAssetRepository> repoProvider;
    public final InterfaceC343270DRa<RuntimeExtManager> runtimeExtManagerProvider;
    public final InterfaceC343270DRa<SandboxManager> sandboxManagerProvider;
    public final InterfaceC343270DRa<SdkScope> scopeProvider;
    public final InterfaceC343270DRa<MediaUploadCompleter> uploadCompleterProvider;
    public final InterfaceC343270DRa<UploadGuard> uploadGuardProvider;

    @Override // X.InterfaceC343270DRa
    public Uploader get() {
        return provideInstance(this.apiClientProvider, this.hasherProvider, this.sandboxManagerProvider, this.uploadCompleterProvider, this.scopeProvider, this.uploadGuardProvider, this.runtimeExtManagerProvider, this.repoProvider);
    }

    public static Uploader_Factory create(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<DigestHasher> interfaceC343270DRa2, InterfaceC343270DRa<SandboxManager> interfaceC343270DRa3, InterfaceC343270DRa<MediaUploadCompleter> interfaceC343270DRa4, InterfaceC343270DRa<SdkScope> interfaceC343270DRa5, InterfaceC343270DRa<UploadGuard> interfaceC343270DRa6, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa7, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa8) {
        return new Uploader_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3, interfaceC343270DRa4, interfaceC343270DRa5, interfaceC343270DRa6, interfaceC343270DRa7, interfaceC343270DRa8);
    }

    public static Uploader newUploader(ApiClient apiClient, DigestHasher digestHasher, SandboxManager sandboxManager, MediaUploadCompleter mediaUploadCompleter, SdkScope sdkScope, UploadGuard uploadGuard, RuntimeExtManager runtimeExtManager, ToDelAssetRepository toDelAssetRepository) {
        return new Uploader(apiClient, digestHasher, sandboxManager, mediaUploadCompleter, sdkScope, uploadGuard, runtimeExtManager, toDelAssetRepository);
    }

    public Uploader_Factory(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<DigestHasher> interfaceC343270DRa2, InterfaceC343270DRa<SandboxManager> interfaceC343270DRa3, InterfaceC343270DRa<MediaUploadCompleter> interfaceC343270DRa4, InterfaceC343270DRa<SdkScope> interfaceC343270DRa5, InterfaceC343270DRa<UploadGuard> interfaceC343270DRa6, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa7, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa8) {
        this.apiClientProvider = interfaceC343270DRa;
        this.hasherProvider = interfaceC343270DRa2;
        this.sandboxManagerProvider = interfaceC343270DRa3;
        this.uploadCompleterProvider = interfaceC343270DRa4;
        this.scopeProvider = interfaceC343270DRa5;
        this.uploadGuardProvider = interfaceC343270DRa6;
        this.runtimeExtManagerProvider = interfaceC343270DRa7;
        this.repoProvider = interfaceC343270DRa8;
    }

    public static Uploader provideInstance(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<DigestHasher> interfaceC343270DRa2, InterfaceC343270DRa<SandboxManager> interfaceC343270DRa3, InterfaceC343270DRa<MediaUploadCompleter> interfaceC343270DRa4, InterfaceC343270DRa<SdkScope> interfaceC343270DRa5, InterfaceC343270DRa<UploadGuard> interfaceC343270DRa6, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa7, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa8) {
        return new Uploader(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get(), interfaceC343270DRa4.get(), interfaceC343270DRa5.get(), interfaceC343270DRa6.get(), interfaceC343270DRa7.get(), interfaceC343270DRa8.get());
    }
}
