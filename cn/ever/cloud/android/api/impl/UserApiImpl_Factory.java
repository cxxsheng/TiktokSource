package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.repo.UserRepository;
import cn.ever.cloud.network.auth.ITokenProvider;

/* loaded from: classes6.dex */
public final class UserApiImpl_Factory implements InterfaceC343630DSk<UserApiImpl> {
    public final InterfaceC343270DRa<UserRepository> repoProvider;
    public final InterfaceC343270DRa<ITokenProvider> tokenProvider;

    @Override // X.InterfaceC343270DRa
    public UserApiImpl get() {
        return provideInstance(this.repoProvider, this.tokenProvider);
    }

    public UserApiImpl_Factory(InterfaceC343270DRa<UserRepository> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2) {
        this.repoProvider = interfaceC343270DRa;
        this.tokenProvider = interfaceC343270DRa2;
    }

    public static UserApiImpl_Factory create(InterfaceC343270DRa<UserRepository> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2) {
        return new UserApiImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static UserApiImpl newUserApiImpl(UserRepository userRepository, ITokenProvider iTokenProvider) {
        return new UserApiImpl(userRepository, iTokenProvider);
    }

    public static UserApiImpl provideInstance(InterfaceC343270DRa<UserRepository> interfaceC343270DRa, InterfaceC343270DRa<ITokenProvider> interfaceC343270DRa2) {
        return new UserApiImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
