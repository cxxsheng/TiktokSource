package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.services.download.DownloadService;
import cn.ever.cloud.android.services.task.TaskService;

/* loaded from: classes6.dex */
public final class DownloadApiImpl_Factory implements InterfaceC343630DSk<DownloadApiImpl> {
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;
    public final InterfaceC343270DRa<DownloadService> downloadServiceProvider;
    public final InterfaceC343270DRa<TaskService> taskServiceProvider;

    @Override // X.InterfaceC343270DRa
    public DownloadApiImpl get() {
        return provideInstance(this.downloadServiceProvider, this.assetRepositoryProvider, this.taskServiceProvider);
    }

    public static DownloadApiImpl_Factory create(InterfaceC343270DRa<DownloadService> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<TaskService> interfaceC343270DRa3) {
        return new DownloadApiImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static DownloadApiImpl newDownloadApiImpl(DownloadService downloadService, AssetRepository assetRepository, TaskService taskService) {
        return new DownloadApiImpl(downloadService, assetRepository, taskService);
    }

    public DownloadApiImpl_Factory(InterfaceC343270DRa<DownloadService> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<TaskService> interfaceC343270DRa3) {
        this.downloadServiceProvider = interfaceC343270DRa;
        this.assetRepositoryProvider = interfaceC343270DRa2;
        this.taskServiceProvider = interfaceC343270DRa3;
    }

    public static DownloadApiImpl provideInstance(InterfaceC343270DRa<DownloadService> interfaceC343270DRa, InterfaceC343270DRa<AssetRepository> interfaceC343270DRa2, InterfaceC343270DRa<TaskService> interfaceC343270DRa3) {
        return new DownloadApiImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
