package cn.ever.cloud.network.auth;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;

/* loaded from: classes6.dex */
public final class UserId_Factory implements InterfaceC343630DSk<UserId> {
    public final InterfaceC343270DRa<Long> epUidProvider;
    public final InterfaceC343270DRa<String> thirdPartySecUidAndThirdPartyUidProvider;

    @Override // X.InterfaceC343270DRa
    public UserId get() {
        return provideInstance(this.thirdPartySecUidAndThirdPartyUidProvider, this.epUidProvider);
    }

    public UserId_Factory(InterfaceC343270DRa<String> interfaceC343270DRa, InterfaceC343270DRa<Long> interfaceC343270DRa2) {
        this.thirdPartySecUidAndThirdPartyUidProvider = interfaceC343270DRa;
        this.epUidProvider = interfaceC343270DRa2;
    }

    public static UserId_Factory create(InterfaceC343270DRa<String> interfaceC343270DRa, InterfaceC343270DRa<Long> interfaceC343270DRa2) {
        return new UserId_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static UserId provideInstance(InterfaceC343270DRa<String> interfaceC343270DRa, InterfaceC343270DRa<Long> interfaceC343270DRa2) {
        return new UserId(interfaceC343270DRa.get(), interfaceC343270DRa.get(), interfaceC343270DRa2.get().longValue());
    }

    public static UserId newUserId(String str, String str2, long j) {
        return new UserId(str, str2, j);
    }
}
