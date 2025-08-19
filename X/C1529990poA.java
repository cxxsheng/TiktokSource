package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.GeckoLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0poA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529990poA extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    public final TaskConfig LIZ(TaskConfig taskConfig) {
        String strLJIILJJIL;
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL == null || (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed")) == null) {
            strLJIILJJIL = "";
        }
        TaskConfig taskConfig2 = new TaskConfig("");
        taskConfig2.from(taskConfig);
        taskConfig2.setAccessKey(strLJIILJJIL);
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
