package cn.ever.cloud.android;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.network.auth.ITokenProvider;
import cn.ever.cloud.network.auth.UserId;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class AndroidUserModule_ProvideUserIdFactory implements InterfaceC343630DSk<UserId> {
    public final AndroidUserModule module;
    public final InterfaceC343270DRa<ITokenProvider> tokenProvider;

    @Override // X.InterfaceC343270DRa
    public UserId get() {
        return provideInstance(this.module, this.tokenProvider);
    }

    public AndroidUserModule_ProvideUserIdFactory(AndroidUserModule androidUserModule, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        this.module = androidUserModule;
        this.tokenProvider = interfaceC343270DRa;
    }

    public static AndroidUserModule_ProvideUserIdFactory create(AndroidUserModule androidUserModule, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        return new AndroidUserModule_ProvideUserIdFactory(androidUserModule, interfaceC343270DRa);
    }

    public static UserId provideInstance(AndroidUserModule androidUserModule, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa) {
        return proxyProvideUserId(androidUserModule, interfaceC343270DRa.get());
    }

    public static UserId proxyProvideUserId(AndroidUserModule androidUserModule, ITokenProvider iTokenProvider) {
        UserId userIdProvideUserId = androidUserModule.provideUserId(iTokenProvider);
        Preconditions.LIZIZ(userIdProvideUserId, "Cannot return null from a non-@Nullable @Provides method");
        return userIdProvideUserId;
    }
}
