package cn.ever.cloud.android;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.services.AssetService;

/* loaded from: classes6.dex */
public final class MediaUploadCompleterImpl_Factory implements InterfaceC343630DSk<MediaUploadCompleterImpl> {
    public final InterfaceC343270DRa<AssetRepository> assetRepositoryProvider;
    public final InterfaceC343270DRa<AssetService> assetServiceProvider;
    public final InterfaceC343270DRa<RuntimeExtManager> runtimeExtManagerProvider;

    @Override // X.InterfaceC343270DRa
    public MediaUploadCompleterImpl get() {
        return provideInstance(this.assetRepositoryProvider, this.assetServiceProvider, this.runtimeExtManagerProvider);
    }

    public static MediaUploadCompleterImpl_Factory create(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa3) {
        return new MediaUploadCompleterImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static MediaUploadCompleterImpl newMediaUploadCompleterImpl(AssetRepository assetRepository, AssetService assetService, RuntimeExtManager runtimeExtManager) {
        return new MediaUploadCompleterImpl(assetRepository, assetService, runtimeExtManager);
    }

    public MediaUploadCompleterImpl_Factory(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa3) {
        this.assetRepositoryProvider = interfaceC343270DRa;
        this.assetServiceProvider = interfaceC343270DRa2;
        this.runtimeExtManagerProvider = interfaceC343270DRa3;
    }

    public static MediaUploadCompleterImpl provideInstance(InterfaceC343270DRa<AssetRepository> interfaceC343270DRa, InterfaceC343270DRa<AssetService> interfaceC343270DRa2, InterfaceC343270DRa<RuntimeExtManager> interfaceC343270DRa3) {
        return new MediaUploadCompleterImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
