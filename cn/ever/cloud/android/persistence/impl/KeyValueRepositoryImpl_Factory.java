package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;

/* loaded from: classes6.dex */
public final class KeyValueRepositoryImpl_Factory implements InterfaceC343630DSk<KeyValueRepositoryImpl> {
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public KeyValueRepositoryImpl get() {
        return provideInstance(this.dbProvider);
    }

    public KeyValueRepositoryImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        this.dbProvider = interfaceC343270DRa;
    }

    public static KeyValueRepositoryImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new KeyValueRepositoryImpl_Factory(interfaceC343270DRa);
    }

    public static KeyValueRepositoryImpl newKeyValueRepositoryImpl(SdkDatabase sdkDatabase) {
        return new KeyValueRepositoryImpl(sdkDatabase);
    }

    public static KeyValueRepositoryImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new KeyValueRepositoryImpl(interfaceC343270DRa.get());
    }
}
