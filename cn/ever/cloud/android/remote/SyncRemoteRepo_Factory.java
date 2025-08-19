package cn.ever.cloud.android.remote;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class SyncRemoteRepo_Factory implements InterfaceC343630DSk<SyncRemoteRepo> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;

    @Override // X.InterfaceC343270DRa
    public SyncRemoteRepo get() {
        return provideInstance(this.apiClientProvider, this.assetRepositoryProvider);
    }

    public SyncRemoteRepo_Factory(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2) {
        this.apiClientProvider = interfaceC343270DRa;
        this.assetRepositoryProvider = interfaceC343270DRa2;
    }

    public static SyncRemoteRepo_Factory create(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2) {
        return new SyncRemoteRepo_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static SyncRemoteRepo newSyncRemoteRepo(ApiClient apiClient, AssetRepository assetRepository) {
        return new SyncRemoteRepo(apiClient, assetRepository);
    }

    public static SyncRemoteRepo provideInstance(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2) {
        return new SyncRemoteRepo(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
