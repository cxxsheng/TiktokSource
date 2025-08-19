package cn.ever.cloud.android;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.auth.ITokenProvider;
import com.bytedance.retrofit2.Retrofit;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class AndroidNetworkModule_BindApiClientFactory implements InterfaceC343630DSk<ApiClient> {
    public final InterfaceC343270DRa<ApiBundle> apiBundleProvider;
    public final AndroidNetworkModule module;
    public final InterfaceC343270DRa<Retrofit> retrofitProvider;
    public final InterfaceC343270DRa<ITokenProvider> tokenProvider;

    @Override // X.InterfaceC343270DRa
    public ApiClient get() {
        return provideInstance(this.module, this.retrofitProvider, this.tokenProvider, this.apiBundleProvider);
    }

    public static AndroidNetworkModule_BindApiClientFactory create(AndroidNetworkModule androidNetworkModule, InterfaceC343270DRa<Retrofit> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2, InterfaceC343270DRa<ApiBundle> interfaceC343270DRa3) {
        return new AndroidNetworkModule_BindApiClientFactory(androidNetworkModule, interfaceC343270DRa, interfaceC343270DRa2, interfaceC343270DRa3);
    }

    public AndroidNetworkModule_BindApiClientFactory(AndroidNetworkModule androidNetworkModule, InterfaceC343270DRa<Retrofit> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2, InterfaceC343270DRa<ApiBundle> interfaceC343270DRa3) {
        this.module = androidNetworkModule;
        this.retrofitProvider = interfaceC343270DRa;
        this.tokenProvider = interfaceC343270DRa2;
        this.apiBundleProvider = interfaceC343270DRa3;
    }

    public static ApiClient proxyBindApiClient(AndroidNetworkModule androidNetworkModule, Retrofit retrofit, ITokenProvider iTokenProvider, ApiBundle apiBundle) {
        ApiClient apiClientBindApiClient = androidNetworkModule.bindApiClient(retrofit, iTokenProvider, apiBundle);
        Preconditions.LIZIZ(apiClientBindApiClient, "Cannot return null from a non-@Nullable @Provides method");
        return apiClientBindApiClient;
    }

    public static ApiClient provideInstance(AndroidNetworkModule androidNetworkModule, InterfaceC343270DRa<Retrofit> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2, InterfaceC343270DRa<ApiBundle> interfaceC343270DRa3) {
        return proxyBindApiClient(androidNetworkModule, interfaceC343270DRa.get(), interfaceC343270DRa2.get(), interfaceC343270DRa3.get());
    }
}
