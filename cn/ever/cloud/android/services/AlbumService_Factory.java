package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AlbumRepository;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class AlbumService_Factory implements InterfaceC343630DSk<AlbumService> {
    public final InterfaceC343270DRa<AlbumChangeEventBus> albumChangeEventBusProvider;
    public final InterfaceC343270DRa<AlbumRepository> albumRepositoryProvider;
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;
    public final InterfaceC343270DRa<AssetService> assetServiceProvider;
    public final InterfaceC343270DRa<TaskService> taskServiceProvider;
    public final InterfaceC343270DRa<UploadService> uploadServiceProvider;

    @Override // X.InterfaceC343270DRa
    public AlbumService get() {
        return provideInstance(this.albumRepositoryProvider, this.assetRepositoryProvider, this.assetServiceProvider, this.uploadServiceProvider, this.taskServiceProvider, this.apiClientProvider, this.albumChangeEventBusProvider);
    }

    public static AlbumService_Factory create(InterfaceC343270DRa<AlbumRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3, InterfaceC343270DRa<UploadService> interfaceC343270DRa4, InterfaceC343270DRa<TaskService> interfaceC343270DRa5, InterfaceC343270DRa<ApiClient> interfaceC343270DRa6, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa7) {
        return new AlbumService_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3, interfaceC343270DRa4, interfaceC343270DRa5, interfaceC343270DRa6, interfaceC343270DRa7);
    }

    public static AlbumService newAlbumService(AlbumRepository albumRepository, AssetRepository assetRepository, AssetService assetService, UploadService uploadService, TaskService taskService, ApiClient apiClient, AlbumChangeEventBus albumChangeEventBus) {
        return new AlbumService(albumRepository, assetRepository, assetService, uploadService, taskService, apiClient, albumChangeEventBus);
    }

    public AlbumService_Factory(InterfaceC343270DRa<AlbumRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3, InterfaceC343270DRa<UploadService> interfaceC343270DRa4, InterfaceC343270DRa<TaskService> interfaceC343270DRa5, InterfaceC343270DRa<ApiClient> interfaceC343270DRa6, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa7) {
        this.albumRepositoryProvider = interfaceC343270DRa;
        this.assetRepositoryProvider = interfaceC343270DRa2;
        this.assetServiceProvider = interfaceC343270DRa3;
        this.uploadServiceProvider = interfaceC343270DRa4;
        this.taskServiceProvider = interfaceC343270DRa5;
        this.apiClientProvider = interfaceC343270DRa6;
        this.albumChangeEventBusProvider = interfaceC343270DRa7;
    }

    public static AlbumService provideInstance(InterfaceC343270DRa<AlbumRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3, InterfaceC343270DRa<UploadService> interfaceC343270DRa4, InterfaceC343270DRa<TaskService> interfaceC343270DRa5, InterfaceC343270DRa<ApiClient> interfaceC343270DRa6, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa7) {
        return new AlbumService(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get(), interfaceC343270DRa4.get(), interfaceC343270DRa5.get(), interfaceC343270DRa6.get(), interfaceC343270DRa7.get());
    }
}
