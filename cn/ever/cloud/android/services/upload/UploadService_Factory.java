package cn.ever.cloud.android.services.upload;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.repo.UploadTaskRepository;

/* loaded from: classes6.dex */
public final class UploadService_Factory implements InterfaceC343630DSk<UploadService> {
    public final InterfaceC343270DRa<UploadTaskRepository> repoProvider;
    public final InterfaceC343270DRa<SdkScope> scopeProvider;
    public final InterfaceC343270DRa<Uploader> uploaderProvider;

    @Override // X.InterfaceC343270DRa
    public UploadService get() {
        return provideInstance(this.uploaderProvider, this.repoProvider, this.scopeProvider);
    }

    public static UploadService_Factory create(InterfaceC343270DRa<Uploader> interfaceC343270DRa, InterfaceC343270DRa<UploadTaskRepository> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        return new UploadService_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static UploadService newUploadService(Uploader uploader, UploadTaskRepository uploadTaskRepository, SdkScope sdkScope) {
        return new UploadService(uploader, uploadTaskRepository, sdkScope);
    }

    public UploadService_Factory(InterfaceC343270DRa<Uploader> interfaceC343270DRa, InterfaceC343270DRa<UploadTaskRepository> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        this.uploaderProvider = interfaceC343270DRa;
        this.repoProvider = interfaceC343270DRa2;
        this.scopeProvider = interfaceC343270DRa3;
    }

    public static UploadService provideInstance(InterfaceC343270DRa<Uploader> interfaceC343270DRa, InterfaceC343270DRa<UploadTaskRepository> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        return new UploadService(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
