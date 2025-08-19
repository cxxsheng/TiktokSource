package cn.ever.cloud.android.services;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;

/* loaded from: classes6.dex */
public final class AlbumChangeEventBus_Factory implements InterfaceC343630DSk<AlbumChangeEventBus> {
    public final InterfaceC343270DRa<SdkScope> scopeProvider;

    @Override // X.InterfaceC343270DRa
    public AlbumChangeEventBus get() {
        return provideInstance(this.scopeProvider);
    }

    public AlbumChangeEventBus_Factory(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        this.scopeProvider = interfaceC343270DRa;
    }

    public static AlbumChangeEventBus_Factory create(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        return new AlbumChangeEventBus_Factory(interfaceC343270DRa);
    }

    public static AlbumChangeEventBus newAlbumChangeEventBus(SdkScope sdkScope) {
        return new AlbumChangeEventBus(sdkScope);
    }

    public static AlbumChangeEventBus provideInstance(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        return new AlbumChangeEventBus(interfaceC343270DRa.get());
    }
}
