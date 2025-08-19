package X;

import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0po8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529970po8 extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    public final TaskConfig LIZ(TaskConfig taskConfig) {
        InterfaceC1530100poL interfaceC1530100poL;
        if (taskConfig.getTaskContext() == null) {
            return taskConfig;
        }
        TaskContext taskContext = taskConfig.getTaskContext();
        String strLIZ = null;
        if (taskContext != null && (interfaceC1530100poL = (InterfaceC1530100poL) taskContext.LIZ(InterfaceC1530100poL.class)) != null) {
            strLIZ = interfaceC1530100poL.LIZ();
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
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        GeckoLoader geckoLoader = new GeckoLoader();
        geckoLoader.setService(getService());
        return geckoLoader.loadSync(input, LIZ(config));
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        GeckoLoader geckoLoader = new GeckoLoader();
        geckoLoader.setService(getService());
        geckoLoader.loadAsync(input, LIZ(config), resolve, reject);
    }
}
