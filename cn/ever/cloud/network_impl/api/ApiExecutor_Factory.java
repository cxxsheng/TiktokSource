package cn.ever.cloud.network_impl.api;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.network.auth.ITokenProvider;

/* loaded from: classes6.dex */
public final class ApiExecutor_Factory implements InterfaceC343630DSk<ApiExecutor> {
    public final InterfaceC343270DRa<ITokenProvider> tokenProvider;

    @Override // X.InterfaceC343270DRa
    public ApiExecutor get() {
        return provideInstance(this.tokenProvider);
    }

    public ApiExecutor_Factory(InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        this.tokenProvider = interfaceC343270DRa;
    }

    public static ApiExecutor_Factory create(InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        return new ApiExecutor_Factory(interfaceC343270DRa);
    }

    public static ApiExecutor newApiExecutor(ITokenProvider iTokenProvider) {
        return new ApiExecutor(iTokenProvider);
    }

    public static ApiExecutor provideInstance(InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        return new ApiExecutor(interfaceC343270DRa.get());
    }
}
