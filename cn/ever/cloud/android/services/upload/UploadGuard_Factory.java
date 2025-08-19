package cn.ever.cloud.android.services.upload;

import X.InterfaceC343630DSk;

/* loaded from: classes6.dex */
public final class UploadGuard_Factory implements InterfaceC343630DSk<UploadGuard> {
    public static final UploadGuard_Factory INSTANCE = new UploadGuard_Factory();

    public static UploadGuard_Factory create() {
        return INSTANCE;
    }

    public static UploadGuard newUploadGuard() {
        return new UploadGuard();
    }

    public static UploadGuard provideInstance() {
        return new UploadGuard();
    }

    @Override // X.InterfaceC343270DRa
    public UploadGuard get() {
        return provideInstance();
    }
}
