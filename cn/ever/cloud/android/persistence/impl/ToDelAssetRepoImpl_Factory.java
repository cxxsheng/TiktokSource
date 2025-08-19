package cn.ever.cloud.android.persistence.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;

/* loaded from: classes6.dex */
public final class ToDelAssetRepoImpl_Factory implements InterfaceC343630DSk<ToDelAssetRepoImpl> {
    public final InterfaceC343270DRa<SdkDatabase> dbProvider;

    @Override // X.InterfaceC343270DRa
    public ToDelAssetRepoImpl get() {
        return provideInstance(this.dbProvider);
    }

    public ToDelAssetRepoImpl_Factory(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        this.dbProvider = interfaceC343270DRa;
    }

    public static ToDelAssetRepoImpl_Factory create(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new ToDelAssetRepoImpl_Factory(interfaceC343270DRa);
    }

    public static ToDelAssetRepoImpl newToDelAssetRepoImpl(SdkDatabase sdkDatabase) {
        return new ToDelAssetRepoImpl(sdkDatabase);
    }

    public static ToDelAssetRepoImpl provideInstance(InterfaceC343270DRa<SdkDatabase> interfaceC343270DRa) {
        return new ToDelAssetRepoImpl(interfaceC343270DRa.get());
    }
}
