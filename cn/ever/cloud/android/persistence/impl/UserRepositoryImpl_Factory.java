package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;

/* loaded from: classes6.dex */
public final class UserRepositoryImpl_Factory implements InterfaceC343630DSk<UserRepositoryImpl> {
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public UserRepositoryImpl get() {
        return provideInstance(this.dbProvider);
    }

    public UserRepositoryImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        this.dbProvider = interfaceC343270DRa;
    }

    public static UserRepositoryImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new UserRepositoryImpl_Factory(interfaceC343270DRa);
    }

    public static UserRepositoryImpl newUserRepositoryImpl(SdkDatabase sdkDatabase) {
        return new UserRepositoryImpl(sdkDatabase);
    }

    public static UserRepositoryImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new UserRepositoryImpl(interfaceC343270DRa.get());
    }
}
