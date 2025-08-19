package cn.ever.cloud.android;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.network.auth.UserId;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class AndroidDatabaseModule_ProvideSdkDatabaseFactory implements InterfaceC343630DSk<SdkDatabase> {
    public final AndroidDatabaseModule module;
    public final InterfaceC343270DRa<UserId> userIdProvider;

    @Override // X.InterfaceC343270DRa
    public SdkDatabase get() {
        return provideInstance(this.module, this.userIdProvider);
    }

    public AndroidDatabaseModule_ProvideSdkDatabaseFactory(AndroidDatabaseModule androidDatabaseModule, InterfaceC343270DRa<UserId> interfaceC343270DRa) {
        this.module = androidDatabaseModule;
        this.userIdProvider = interfaceC343270DRa;
    }

    public static AndroidDatabaseModule_ProvideSdkDatabaseFactory create(AndroidDatabaseModule androidDatabaseModule, InterfaceC343270DRa<UserId> interfaceC343270DRa) {
        return new AndroidDatabaseModule_ProvideSdkDatabaseFactory(androidDatabaseModule, interfaceC343270DRa);
    }

    public static SdkDatabase provideInstance(AndroidDatabaseModule androidDatabaseModule, InterfaceC343270DRa<UserId> interfaceC343270DRa) {
        return proxyProvideSdkDatabase(androidDatabaseModule, interfaceC343270DRa.get());
    }

    public static SdkDatabase proxyProvideSdkDatabase(AndroidDatabaseModule androidDatabaseModule, UserId userId) {
        SdkDatabase sdkDatabaseProvideSdkDatabase = androidDatabaseModule.provideSdkDatabase(userId);
        Preconditions.LIZIZ(sdkDatabaseProvideSdkDatabase, "Cannot return null from a non-@Nullable @Provides method");
        return sdkDatabaseProvideSdkDatabase;
    }
}
