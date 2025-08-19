package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.host.api.opt.IFpsMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E24, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E24 implements FpsMonitor {
    public final MonitorSceneWrapper LIZ;

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void start() {
        IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
        if (iFpsMonitorService != null) {
            iFpsMonitorService.start(this.LIZ.getSceneName());
        }
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void stop() {
        IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
        if (iFpsMonitorService != null) {
            iFpsMonitorService.stop(this.LIZ.getSceneName());
        }
    }

    public C0E24(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.LIZ = monitorSceneWrapper;
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void startRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
        if (iFpsMonitorService != null) {
            iFpsMonitorService.startRecyclerView(this.LIZ.getSceneName(), recyclerView);
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
        if (iFpsMonitorService != null) {
            iFpsMonitorService.LIZ(obj, this.LIZ.getSceneName(), key);
        }
    }
}
