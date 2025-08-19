package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.services.AlbumChangeEventBus;

/* loaded from: classes6.dex */
public final class AssetRepositoryImpl_Factory implements InterfaceC343630DSk<AssetRepositoryImpl> {
    public final InterfaceC343270DRa<AlbumChangeEventBus> albumChangeEventBusProvider;
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public AssetRepositoryImpl get() {
        return provideInstance(this.dbProvider, this.albumChangeEventBusProvider);
    }

    public AssetRepositoryImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa2) {
        this.dbProvider = interfaceC343270DRa;
        this.albumChangeEventBusProvider = interfaceC343270DRa2;
    }

    public static AssetRepositoryImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa2) {
        return new AssetRepositoryImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static AssetRepositoryImpl newAssetRepositoryImpl(SdkDatabase sdkDatabase, AlbumChangeEventBus albumChangeEventBus) {
        return new AssetRepositoryImpl(sdkDatabase, albumChangeEventBus);
    }

    public static AssetRepositoryImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa, InterfaceC343270DRa<AlbumChangeEventBus> interfaceC343270DRa2) {
        return new AssetRepositoryImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
