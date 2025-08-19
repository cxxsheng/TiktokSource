package cn.ever.cloud.android;

import cn.ever.cloud.network.auth.ITokenProvider;
import cn.ever.cloud.network.auth.UserId;
import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

@Module
/* loaded from: classes6.dex */
public final class AndroidUserModule {
    @Provides
    public final UserId provideUserId(ITokenProvider tokenProvider) {
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        return tokenProvider.getUserId();
    }
}
