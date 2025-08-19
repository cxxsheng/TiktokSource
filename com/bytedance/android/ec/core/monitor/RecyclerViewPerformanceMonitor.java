package com.bytedance.android.ec.core.monitor;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RecyclerViewPerformanceMonitor extends RecyclerView.OnScrollListener {
    public final MonitorSceneWrapper a;
    public boolean b;

    public RecyclerViewPerformanceMonitor(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.a = monitorSceneWrapper;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecyclerViewPerformanceMonitor(String sceneName) {
        this(new MonitorSceneWrapper(sceneName, null));
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecyclerViewPerformanceMonitor(MonitorScenes scene) {
        this(new MonitorSceneWrapper(scene, null, null));
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if ((i != 1 && i != 2) || this.b) {
                return;
            }
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            commerceMonitorManager.startFluencyMonitor(this.a);
            String sceneName = this.a.getSceneName();
            if (sceneName.length() > 0) {
                commerceMonitorManager.startFluencyMonitor(sceneName);
            }
            commerceMonitorManager.startFpsMonitor(this.a);
            this.b = true;
            return;
        }
        CommerceMonitorManager commerceMonitorManager2 = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager2.stopFluencyMonitor(this.a);
        String sceneName2 = this.a.getSceneName();
        if (sceneName2.length() > 0) {
            commerceMonitorManager2.stopFluencyMonitor(sceneName2);
        }
        commerceMonitorManager2.stopFpsMonitor(this.a);
        this.b = false;
    }
}
