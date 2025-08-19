package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;

/* loaded from: classes6.dex */
public final class UploadTaskRepositoryImpl_Factory implements InterfaceC343630DSk<UploadTaskRepositoryImpl> {
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public UploadTaskRepositoryImpl get() {
        return provideInstance(this.dbProvider);
    }

    public UploadTaskRepositoryImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        this.dbProvider = interfaceC343270DRa;
    }

    public static UploadTaskRepositoryImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new UploadTaskRepositoryImpl_Factory(interfaceC343270DRa);
    }

    public static UploadTaskRepositoryImpl newUploadTaskRepositoryImpl(SdkDatabase sdkDatabase) {
        return new UploadTaskRepositoryImpl(sdkDatabase);
    }

    public static UploadTaskRepositoryImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new UploadTaskRepositoryImpl(interfaceC343270DRa.get());
    }
}
