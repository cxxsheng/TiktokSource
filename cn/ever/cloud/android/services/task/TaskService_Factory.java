package cn.ever.cloud.android.services.task;

import X.InterfaceC343270DRa;
import X.InterfaceC343630DSk;
import cn.ever.cloud.android.coroutine.SdkScope;

/* loaded from: classes6.dex */
public final class TaskService_Factory implements InterfaceC343630DSk<TaskService> {
    public final InterfaceC343270DRa<SdkScope> scopeProvider;

    @Override // X.InterfaceC343270DRa
    public TaskService get() {
        return provideInstance(this.scopeProvider);
    }

    public TaskService_Factory(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        this.scopeProvider = interfaceC343270DRa;
    }

    public static TaskService_Factory create(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        return new TaskService_Factory(interfaceC343270DRa);
    }

    public static TaskService newTaskService(SdkScope sdkScope) {
        return new TaskService(sdkScope);
    }

    public static TaskService provideInstance(InterfaceC343270DRa<SdkScope> interfaceC343270DRa) {
        return new TaskService(interfaceC343270DRa.get());
    }
}
