package com.bytedance.android.live.liveinteract.plantform.utils;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class InteractBusinessPerformanceStrategyTask extends BasePerformanceStrategyTask {
    public final List<WeakReference<BusinessDegradeStrategy>> degradeStrategyList = new CopyOnWriteArrayList();
    public boolean isInit = false;

    private String getLevelStr(int i) {
        return i == 1 ? "serious" : i == 2 ? "critical" : "";
    }

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public boolean onTriggerEnhance(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public void onTriggerOrigin(Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
    }

    public void init() {
        if (!this.isInit) {
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(300, this);
            }
            this.isInit = true;
        }
    }

    public void addBusinessDegradeStrategy(BusinessDegradeStrategy businessDegradeStrategy) {
        this.degradeStrategyList.add(new WeakReference<>(businessDegradeStrategy));
    }

    public void onDownGradeInfo(boolean z, int i) {
        HashMap map = new HashMap();
        map.put("degrade_level", getLevelStr(i));
        Iterator<WeakReference<BusinessDegradeStrategy>> it = this.degradeStrategyList.iterator();
        while (it.hasNext()) {
            BusinessDegradeStrategy businessDegradeStrategy = it.next().get();
            if (businessDegradeStrategy != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownGradeInfo");
                sb.append(i);
                ALogger.w("LiveDegradeManager", StringBuilderCache.release(sb));
                BusinessDegradeStrategy.setCurLevel(i);
                businessDegradeStrategy.onNotifyLevel(i);
                if (businessDegradeStrategy.getInDegraded()) {
                    map.put(Scene.SCENE_SERVICE, businessDegradeStrategy.getKey());
                    MiddlewareLiveLogger.inst().sendLog("livesdk_performance_monitor_biz_degrade", map, LinkmicSceneData.class);
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.put("degrade_level", getLevelStr(i));
        MiddlewareLiveLogger.inst().sendLog("livesdk_performance_monitor_degrade_notify", map2, LinkmicSceneData.class);
    }

    public void resetBusinessDegradeStrategy(int i, String str) {
        List<Integer> scenes;
        Iterator<WeakReference<BusinessDegradeStrategy>> it = this.degradeStrategyList.iterator();
        while (it.hasNext()) {
            BusinessDegradeStrategy businessDegradeStrategy = it.next().get();
            if (businessDegradeStrategy != null && (scenes = businessDegradeStrategy.getConfig().getScenes()) != null && !scenes.isEmpty() && scenes.contains(Integer.valueOf(i)) && (str == null || businessDegradeStrategy.getKey().equals(str))) {
                businessDegradeStrategy.reset();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public boolean onTriggerDegrade(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
        onDownGradeInfo(i, map, iPerformanceStrategyMonitor);
        return false;
    }

    public boolean onDownGradeInfo(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
        HashMap map2 = new HashMap();
        map2.put("degrade_level", getLevelStr(i));
        Iterator<WeakReference<BusinessDegradeStrategy>> it = this.degradeStrategyList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            BusinessDegradeStrategy businessDegradeStrategy = it.next().get();
            if (businessDegradeStrategy != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownGradeInfo");
                sb.append(i);
                ALogger.w("LiveDegradeManager", StringBuilderCache.release(sb));
                BusinessDegradeStrategy.setCurLevel(i);
                businessDegradeStrategy.onNotifyLevel(i);
                if (businessDegradeStrategy.getInDegraded()) {
                    map2.put(Scene.SCENE_SERVICE, businessDegradeStrategy.getKey());
                    iPerformanceStrategyMonitor.updatePerformanceExecuteMonitor(map2, i);
                    z = true;
                }
            }
        }
        HashMap map3 = new HashMap();
        map3.put("degrade_level", getLevelStr(i));
        iPerformanceStrategyMonitor.updatePerformanceNotifyMonitor(map3, i);
        return z;
    }
}
