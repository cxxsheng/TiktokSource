package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class CommandService_Factory implements InterfaceC343630DSk<CommandService> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;

    @Override // X.InterfaceC343270DRa
    public CommandService get() {
        return provideInstance(this.assetRepositoryProvider, this.apiClientProvider);
    }

    public CommandService_Factory(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        this.assetRepositoryProvider = interfaceC343270DRa;
        this.apiClientProvider = interfaceC343270DRa2;
    }

    public static CommandService_Factory create(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        return new CommandService_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static CommandService newCommandService(AssetRepository assetRepository, ApiClient apiClient) {
        return new CommandService(assetRepository, apiClient);
    }

    public static CommandService provideInstance(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2) {
        return new CommandService(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
