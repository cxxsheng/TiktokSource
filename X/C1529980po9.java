package X;

import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0po9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529980po9 extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    public final TaskConfig LIZ(TaskConfig taskConfig) {
        InterfaceC1530120poN interfaceC1530120poN;
        if (taskConfig.getTaskContext() == null) {
            return taskConfig;
        }
        TaskContext taskContext = taskConfig.getTaskContext();
        String strLIZ = null;
        if (taskContext != null && (interfaceC1530120poN = (InterfaceC1530120poN) taskContext.LIZ(InterfaceC1530120poN.class)) != null) {
            strLIZ = interfaceC1530120poN.LIZ();
        }
        TaskConfig taskConfig2 = new TaskConfig("");
        taskConfig2.from(taskConfig);
        if (strLIZ == null) {
            strLIZ = "";
        }
        taskConfig2.setAccessKey(strLIZ);
        return taskConfig2;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        GeckoLoader geckoLoader = new GeckoLoader();
        geckoLoader.setService(getService());
        return geckoLoader.loadSync(resourceInfo, LIZ(taskConfig));
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo resourceInfo, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) {
        GeckoLoader geckoLoader = new GeckoLoader();
        geckoLoader.setService(getService());
        geckoLoader.loadAsync(resourceInfo, LIZ(taskConfig), function1, function12);
    }
}
