package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class AssetService_Factory implements InterfaceC343630DSk<AssetService> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;

    @Override // X.InterfaceC343270DRa
    public AssetService get() {
        return provideInstance(this.assetRepositoryProvider, this.apiClientProvider);
    }

    public AssetService_Factory(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        this.assetRepositoryProvider = interfaceC343270DRa;
        this.apiClientProvider = interfaceC343270DRa2;
    }

    public static AssetService_Factory create(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        return new AssetService_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static AssetService newAssetService(AssetRepository assetRepository, ApiClient apiClient) {
        return new AssetService(assetRepository, apiClient);
    }

    public static AssetService provideInstance(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        return new AssetService(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
