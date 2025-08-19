package cn.ever.cloud.android;

import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.auth.ITokenProvider;
import cn.ever.cloud.network_impl.api.ApiClientImpl;
import cn.ever.cloud.network_impl.api.ApiExecutor;
import com.bytedance.retrofit2.Retrofit;
import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

@Module
/* loaded from: classes6.dex */
public final class AndroidNetworkModule {
    @Provides
    public final ApiClient bindApiClient(Retrofit retrofit, ITokenProvider tokenProvider, ApiBundle apiBundle) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        Intrinsics.checkNotNullParameter(apiBundle, "apiBundle");
        return new ApiClientImpl(apiBundle, retrofit, new ApiExecutor(tokenProvider));
    }
}
