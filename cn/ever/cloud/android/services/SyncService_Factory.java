package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.remote.SyncRemoteRepo;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.repo.KeyValueRepository;
import cn.ever.cloud.android.repo.UserRepository;

/* loaded from: classes6.dex */
public final class SyncService_Factory implements InterfaceC343630DSk<SyncService> {
    public final InterfaceC343270DRa<AlbumService> albumServiceProvider;
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;
    public final InterfaceC343270DRa<KeyValueRepository> kvRepoProvider;
    public final InterfaceC343270DRa<SyncRemoteRepo> remoteRepoProvider;
    public final InterfaceC343270DRa<UserRepository> userRepositoryProvider;

    @Override // X.InterfaceC343270DRa
    public SyncService get() {
        return provideInstance(this.assetRepositoryProvider, this.albumServiceProvider, this.remoteRepoProvider, this.kvRepoProvider, this.userRepositoryProvider);
    }

    public static SyncService_Factory create(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AlbumService> interfaceC343270DRa2, InterfaceC343270DRa<SyncRemoteRepo> interfaceC343270DRa3, InterfaceC343270DRa<KeyValueRepository> interfaceC343270DRa4, InterfaceC343270DRa<UserRepository> interfaceC343270DRa5) {
        return new SyncService_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3, interfaceC343270DRa4, interfaceC343270DRa5);
    }

    public static SyncService newSyncService(AssetRepository assetRepository, AlbumService albumService, SyncRemoteRepo syncRemoteRepo, KeyValueRepository keyValueRepository, UserRepository userRepository) {
        return new SyncService(assetRepository, albumService, syncRemoteRepo, keyValueRepository, userRepository);
    }

    public SyncService_Factory(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AlbumService> interfaceC343270DRa2, InterfaceC343270DRa<SyncRemoteRepo> interfaceC343270DRa3, InterfaceC343270DRa<KeyValueRepository> interfaceC343270DRa4, InterfaceC343270DRa<UserRepository> interfaceC343270DRa5) {
        this.assetRepositoryProvider = interfaceC343270DRa;
        this.albumServiceProvider = interfaceC343270DRa2;
        this.remoteRepoProvider = interfaceC343270DRa3;
        this.kvRepoProvider = interfaceC343270DRa4;
        this.userRepositoryProvider = interfaceC343270DRa5;
    }

    public static SyncService provideInstance(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AlbumService> interfaceC343270DRa2, InterfaceC343270DRa<SyncRemoteRepo> interfaceC343270DRa3, InterfaceC343270DRa<KeyValueRepository> interfaceC343270DRa4, InterfaceC343270DRa<UserRepository> interfaceC343270DRa5) {
        return new SyncService(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get(), interfaceC343270DRa4.get(), interfaceC343270DRa5.get());
    }
}
