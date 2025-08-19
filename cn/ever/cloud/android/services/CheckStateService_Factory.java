package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class CheckStateService_Factory implements InterfaceC343630DSk<CheckStateService> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<AssetService> assetServiceProvider;
    public final InterfaceC343270DRa<ToDelAssetRepository> toDelAssetRepositoryProvider;

    @Override // X.InterfaceC343270DRa
    public CheckStateService get() {
        return provideInstance(this.apiClientProvider, this.assetServiceProvider, this.toDelAssetRepositoryProvider);
    }

    public static CheckStateService_Factory create(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa3) {
        return new CheckStateService_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static CheckStateService newCheckStateService(ApiClient apiClient, AssetService assetService, ToDelAssetRepository toDelAssetRepository) {
        return new CheckStateService(apiClient, assetService, toDelAssetRepository);
    }

    public CheckStateService_Factory(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa3) {
        this.apiClientProvider = interfaceC343270DRa;
        this.assetServiceProvider = interfaceC343270DRa2;
        this.toDelAssetRepositoryProvider = interfaceC343270DRa3;
    }

    public static CheckStateService provideInstance(InterfaceC343270DRa<ApiClient> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<ToDelAssetRepository> interfaceC343270DRa3) {
        return new CheckStateService(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
