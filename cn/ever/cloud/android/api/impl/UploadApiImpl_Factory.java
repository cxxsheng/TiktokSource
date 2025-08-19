package cn.ever.cloud.android.api.impl;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.upload.UploadService;

/* loaded from: classes6.dex */
public final class UploadApiImpl_Factory implements InterfaceC343630DSk<UploadApiImpl> {
    public final InterfaceC343270DRa<TaskService> taskServiceProvider;
    public final InterfaceC343270DRa<UploadService> uploadServiceProvider;

    @Override // X.InterfaceC343270DRa
    public UploadApiImpl get() {
        return provideInstance(this.uploadServiceProvider, this.taskServiceProvider);
    }

    public UploadApiImpl_Factory(InterfaceC343270DRa<UploadService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2) {
        this.uploadServiceProvider = interfaceC343270DRa;
        this.taskServiceProvider = interfaceC343270DRa2;
    }

    public static UploadApiImpl_Factory create(InterfaceC343270DRa<UploadService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2) {
        return new UploadApiImpl_Factory(interfaceC343270DRa, interfaceC343270DRa2);
    }

    public static UploadApiImpl newUploadApiImpl(UploadService uploadService, TaskService taskService) {
        return new UploadApiImpl(uploadService, taskService);
    }

    public static UploadApiImpl provideInstance(InterfaceC343270DRa<UploadService> interfaceC343270DRa, InterfaceC343270DRa<TaskService> interfaceC343270DRa2) {
        return new UploadApiImpl(interfaceC343270DRa.get(), interfaceC343270DRa2.get());
    }
}
