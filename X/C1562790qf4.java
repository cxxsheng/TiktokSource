package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.intercept.GlobalResourceInterceptor;
import com.bytedance.lynx.hybrid.resource.intercept.ResourceLoaderMonitor;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;

/* renamed from: X.0qf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562790qf4 implements ResourceLoaderMonitor {
    @Override // com.bytedance.lynx.hybrid.resource.intercept.ResourceLoaderMonitor
    public final void onLoadStart(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        Iterator<ResourceLoaderMonitor> it = GlobalResourceInterceptor.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLoadStart(resourceInfo, taskConfig);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.int11.GlobalResourceInterceptor$interceptLoaderMonitors$1", "olost", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.hybrid.resource.intercept.ResourceLoaderMonitor
    public final void onLoadSuccess(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        Iterator<ResourceLoaderMonitor> it = GlobalResourceInterceptor.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLoadSuccess(resourceInfo, taskConfig);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.int11.GlobalResourceInterceptor$interceptLoaderMonitors$1", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.lynx.hybrid.resource.intercept.ResourceLoaderMonitor
    public final void onLoadFailed(ResourceInfo resourceInfo, TaskConfig taskConfig, Throwable th) {
        Iterator<ResourceLoaderMonitor> it = GlobalResourceInterceptor.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLoadFailed(resourceInfo, taskConfig, th);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ly.hy.res2.int11.GlobalResourceInterceptor$interceptLoaderMonitors$1", "olofai", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
