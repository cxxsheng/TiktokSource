package cn.ever.cloud.android;

import X.InterfaceC343630DSk;
import cn.ever.cloud.android.AndroidBackupModule;
import cn.ever.cloud.android.services.upload.UploadGuard;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class AndroidBackupModule_Companion_ProvideUploadGuardFactory implements InterfaceC343630DSk<UploadGuard> {
    public final AndroidBackupModule.Companion module;

    @Override // X.InterfaceC343270DRa
    public UploadGuard get() {
        return provideInstance(this.module);
    }

    public AndroidBackupModule_Companion_ProvideUploadGuardFactory(AndroidBackupModule.Companion companion) {
        this.module = companion;
    }

    public static AndroidBackupModule_Companion_ProvideUploadGuardFactory create(AndroidBackupModule.Companion companion) {
        return new AndroidBackupModule_Companion_ProvideUploadGuardFactory(companion);
    }

    public static UploadGuard provideInstance(AndroidBackupModule.Companion companion) {
        return proxyProvideUploadGuard(companion);
    }

    public static UploadGuard proxyProvideUploadGuard(AndroidBackupModule.Companion companion) {
        UploadGuard uploadGuardProvideUploadGuard = companion.provideUploadGuard();
        Preconditions.LIZIZ(uploadGuardProvideUploadGuard, "Cannot return null from a non-@Nullable @Provides method");
        return uploadGuardProvideUploadGuard;
    }
}
