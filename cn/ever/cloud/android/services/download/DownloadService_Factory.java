package cn.ever.cloud.android.services.download;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;

/* loaded from: classes6.dex */
public final class DownloadService_Factory implements InterfaceC343630DSk<DownloadService> {
    public final InterfaceC343270DRa<Downloader> downloaderProvider;
    public final InterfaceC343270DRa<SdkScope> scopeProvider;

    @Override // X.InterfaceC343270DRa
    public DownloadService get() {
        return provideInstance(this.scopeProvider, this.downloaderProvider);
    }

    public DownloadService_Factory(InterfaceC343270DRa<SdkScope> interfaceC343270DRa, InterfaceC343270DRa<Downloader> interfaceC343270DRa2) {
        this.scopeProvider = interfaceC343270DRa;
        this.downloaderProvider = interfaceC343270DRa2;
    }

    public static DownloadService_Factory create(InterfaceC343270DRa<SdkScope> interfaceC343270DRa, InterfaceC343270DRa<Downloader> interfaceC343270DRa2) {
        return new DownloadService_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static DownloadService newDownloadService(SdkScope sdkScope, Downloader downloader) {
        return new DownloadService(sdkScope, downloader);
    }

    public static DownloadService provideInstance(InterfaceC343270DRa<SdkScope> interfaceC343270DRa, InterfaceC343270DRa<Downloader> interfaceC343270DRa2) {
        return new DownloadService(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
