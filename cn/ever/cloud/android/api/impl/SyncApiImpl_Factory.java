package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.services.SyncService;

/* loaded from: classes6.dex */
public final class SyncApiImpl_Factory implements InterfaceC343630DSk<SyncApiImpl> {
    public final InterfaceC343270DRa<SyncService> syncServiceProvider;

    @Override // X.InterfaceC343270DRa
    public SyncApiImpl get() {
        return provideInstance(this.syncServiceProvider);
    }

    public SyncApiImpl_Factory(InterfaceC343270DRa<SyncService> interfaceC343270DRa) {
        this.syncServiceProvider = interfaceC343270DRa;
    }

    public static SyncApiImpl_Factory create(InterfaceC343270DRa<SyncService> interfaceC343270DRa) {
        return new SyncApiImpl_Factory(interfaceC343270DRa);
    }

    public static SyncApiImpl newSyncApiImpl(SyncService syncService) {
        return new SyncApiImpl(syncService);
    }

    public static SyncApiImpl provideInstance(InterfaceC343270DRa<SyncService> interfaceC343270DRa) {
        return new SyncApiImpl(interfaceC343270DRa.get());
    }
}
