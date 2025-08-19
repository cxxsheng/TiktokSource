package cn.ever.cloud.android.services.download;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.network.api.ApiClient;

/* loaded from: classes6.dex */
public final class Downloader_Factory implements InterfaceC343630DSk<Downloader> {
    public final InterfaceC343270DRa<ApiClient> apiClientProvider;
    public final InterfaceC343270DRa<DigestHasher> digestHasherProvider;
    public final InterfaceC343270DRa<SdkScope> scopeProvider;

    @Override // X.InterfaceC343270DRa
    public Downloader get() {
        return provideInstance(this.digestHasherProvider, this.apiClientProvider, this.scopeProvider);
    }

    public static Downloader_Factory create(InterfaceC343270DRa<DigestHasher> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        return new Downloader_Factory(interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public static Downloader newDownloader(DigestHasher digestHasher, ApiClient apiClient, SdkScope sdkScope) {
        return new Downloader(digestHasher, apiClient, sdkScope);
    }

    public Downloader_Factory(InterfaceC343270DRa<DigestHasher> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        this.digestHasherProvider = interfaceC343270DRa;
        this.apiClientProvider = interfaceC343270DRa2;
        this.scopeProvider = interfaceC343270DRa3;
    }

    public static Downloader provideInstance(InterfaceC343270DRa<DigestHasher> interfaceC343270DRa, InterfaceC343270DRa<ApiClient> interfaceC343270DRa2, InterfaceC343270DRa<SdkScope> interfaceC343270DRa3) {
        return new Downloader(interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
