package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;

/* loaded from: classes6.dex */
public final class AlbumRepositoryImpl_Factory implements InterfaceC343630DSk<AlbumRepositoryImpl> {
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public AlbumRepositoryImpl get() {
        return provideInstance(this.dbProvider);
    }

    public AlbumRepositoryImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        this.dbProvider = interfaceC343270DRa;
    }

    public static AlbumRepositoryImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new AlbumRepositoryImpl_Factory(interfaceC343270DRa);
    }

    public static AlbumRepositoryImpl newAlbumRepositoryImpl(SdkDatabase sdkDatabase) {
        return new AlbumRepositoryImpl(sdkDatabase);
    }

    public static AlbumRepositoryImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new AlbumRepositoryImpl(interfaceC343270DRa.get());
    }
}
