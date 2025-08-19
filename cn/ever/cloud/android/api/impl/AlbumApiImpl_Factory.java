package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.services.AlbumService;
import cn.ever.cloud.android.services.AssetService;
import cn.ever.cloud.android.services.task.TaskService;

/* loaded from: classes6.dex */
public final class AlbumApiImpl_Factory implements InterfaceC343630DSk<AlbumApiImpl> {
    public final InterfaceC343270DRa<AlbumService> albumServiceProvider;
    public final InterfaceC343270DRa<AssetService> assetServiceProvider;
    public final InterfaceC343270DRa<TaskService> taskServiceProvider;

    @Override // X.InterfaceC343270DRa
    public AlbumApiImpl get() {
        return provideInstance(this.albumServiceProvider, this.taskServiceProvider, this.assetServiceProvider);
    }

    public static AlbumApiImpl_Factory create(InterfaceC343270DRa<AlbumService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3) {
        return new AlbumApiImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static AlbumApiImpl newAlbumApiImpl(AlbumService albumService, TaskService taskService, AssetService assetService) {
        return new AlbumApiImpl(albumService, taskService, assetService);
    }

    public AlbumApiImpl_Factory(InterfaceC343270DRa<AlbumService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3) {
        this.albumServiceProvider = interfaceC343270DRa;
        this.taskServiceProvider = interfaceC343270DRa2;
        this.assetServiceProvider = interfaceC343270DRa3;
    }

    public static AlbumApiImpl provideInstance(InterfaceC343270DRa<AlbumService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2, InterfaceC343270DRa<AssetService> interfaceC343270DRa3) {
        return new AlbumApiImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
