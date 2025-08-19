package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.services.AssetService;

/* loaded from: classes6.dex */
public final class AssetApiImpl_Factory implements InterfaceC343630DSk<AssetApiImpl> {
    public final InterfaceC343270DRa<AssetService> clientProvider;

    @Override // X.InterfaceC343270DRa
    public AssetApiImpl get() {
        return provideInstance(this.clientProvider);
    }

    public AssetApiImpl_Factory(InterfaceC343270DRa<AssetService> interfaceC343270DRa) {
        this.clientProvider = interfaceC343270DRa;
    }

    public static AssetApiImpl_Factory create(InterfaceC343270DRa<AssetService> interfaceC343270DRa) {
        return new AssetApiImpl_Factory(interfaceC343270DRa);
    }

    public static AssetApiImpl newAssetApiImpl(AssetService assetService) {
        return new AssetApiImpl(assetService);
    }

    public static AssetApiImpl provideInstance(InterfaceC343270DRa<AssetService> interfaceC343270DRa) {
        return new AssetApiImpl(interfaceC343270DRa.get());
    }
}
