package com.bytedance.android.ec.core.monitor;

import X.C362340E2j;
import X.C362350E2k;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.IDurationCalculator;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CommerceMonitorManager {
    public static final CommerceMonitorManager INSTANCE = new CommerceMonitorManager();
    public static final Map<String, C362340E2j> mDurationMonitors = new HashMap();
    public static final C362350E2k defaultDurationCalculator = new IDurationCalculator() { // from class: X.0E2k
        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final void hookBeforeReport(Map<String, Long> map) {
            IDurationCalculator.DefaultImpls.hookBeforeReport(this, map);
        }

        @Override // com.bytedance.android.ec.core.monitor.IDurationCalculator
        public final Long calculateRenderDuration(Map<String, Long> durationOfMetrics) {
            Intrinsics.checkNotNullParameter(durationOfMetrics, "durationOfMetrics");
            Long l = durationOfMetrics.get(MetricNames.DURATION.getMetricNames());
            if (l != null && l.longValue() > 0) {
                long j = 0;
                for (Map.Entry<String, Long> entry : durationOfMetrics.entrySet()) {
                    String key = entry.getKey();
                    long jLongValue = entry.getValue().longValue();
                    if (!Intrinsics.areEqual(key, MetricNames.DURATION.getMetricNames()) && jLongValue > 0) {
                        j += jLongValue;
                    }
                }
                Long lValueOf = Long.valueOf(l.longValue() - j);
                if (lValueOf.longValue() > 0) {
                    return lValueOf;
                }
            }
            return null;
        }
    };

    public final void removeDurationMonitor(String str) {
        if (str == null) {
            return;
        }
        mDurationMonitors.remove(str);
    }

    public final void startFluencyMonitor(MonitorScenes monitorScene) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        ApmAgent.addPerfTag("e_commerce", monitorScene.getSceneName());
    }

    public final void startFpsMonitor(MonitorScenes monitorScene) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        FpsMonitorFactory.Companion.get(monitorScene).start();
    }

    public final void stopFluencyMonitor(MonitorScenes monitorScene) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        ApmAgent.removePerfTag("e_commerce", monitorScene.getSceneName());
    }

    public final void stopFpsMonitor(MonitorScenes monitorScene) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        FpsMonitorFactory.Companion.get(monitorScene).stop();
    }

    public final void startFluencyMonitor(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        ApmAgent.addPerfTag("e_commerce", monitorSceneWrapper.getSceneName());
    }

    public final void startFpsMonitor(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitorFactory.Companion.LIZIZ(monitorSceneWrapper).start();
    }

    public final void stopFluencyMonitor(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        ApmAgent.removePerfTag("e_commerce", monitorSceneWrapper.getSceneName());
    }

    public final void stopFpsMonitor(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitorFactory.Companion.LIZIZ(monitorSceneWrapper).stop();
    }

    public final void onFirstFrameRender(final Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        try {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0E2m
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    callBack.invoke();
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.com246", "ofirfraren", "java/lang/Throwable", ProfileManager.VERSION);
            callBack.invoke();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void startFluencyMonitor(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        ApmAgent.addPerfTag("e_commerce", sceneName);
    }

    public final void stopFluencyMonitor(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        ApmAgent.removePerfTag("e_commerce", sceneName);
    }

    public final String createDurationMonitor(String monitorSceneName) {
        Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
        C362340E2j c362340E2j = new C362340E2j(monitorSceneName, defaultDurationCalculator);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        mDurationMonitors.put(string, c362340E2j);
        return string;
    }

    public final void reportAndRemoveDurationMonitor(String str) {
        Long lCalculateRenderDuration;
        if (str == null) {
            return;
        }
        C362340E2j c362340E2j = mDurationMonitors.get(str);
        if (c362340E2j != null) {
            try {
                IDurationCalculator iDurationCalculator = c362340E2j.LIZIZ;
                if (iDurationCalculator != null) {
                    iDurationCalculator.hookBeforeReport(c362340E2j.LIZLLL);
                }
                Map<String, String> mapEmptyMap = c362340E2j.LJ;
                if (!(mapEmptyMap instanceof Map) || mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                JSONObject jSONObject = new JSONObject(mapEmptyMap);
                JSONObject jSONObject2 = new JSONObject();
                Map<String, String> mapEmptyMap2 = c362340E2j.LJFF;
                if (!(mapEmptyMap2 instanceof Map) || mapEmptyMap2 == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                JSONObject jSONObject3 = new JSONObject(mapEmptyMap2);
                for (Map.Entry entry : ((HashMap) c362340E2j.LIZLLL).entrySet()) {
                    String str2 = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    if (jLongValue > 0) {
                        jSONObject2.put(str2, String.valueOf(jLongValue));
                    }
                }
                IDurationCalculator iDurationCalculator2 = c362340E2j.LIZIZ;
                if (iDurationCalculator2 != null && (lCalculateRenderDuration = iDurationCalculator2.calculateRenderDuration(c362340E2j.LIZLLL)) != null && lCalculateRenderDuration.longValue() > 0) {
                    jSONObject2.put(MetricNames.RENDER_DURATION.getMetricNames(), lCalculateRenderDuration.toString());
                }
                ECMonitorService.Companion.monitorEvent(c362340E2j.LIZ, jSONObject, jSONObject2, jSONObject3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.com193", "r", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        mDurationMonitors.remove(str);
    }

    public final String createDurationMonitor(MonitorScenes scene, IDurationCalculator iDurationCalculator) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return createDurationMonitor(UUID.randomUUID().toString(), scene, iDurationCalculator);
    }

    public final void startFpsMonitorOnRecycleView(MonitorSceneWrapper monitorSceneWrapper, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        FpsMonitorFactory.Companion.getClass();
        FpsMonitorFactory.Companion.LIZIZ(monitorSceneWrapper).startRecyclerView(recyclerView);
    }

    public final void stopMetricDurationMonitor(String str, String metricName) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            c362340E2j.LIZ(metricName);
        }
    }

    public final void stopMetricDurationMonitor(String str, MetricNames metricName) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            c362340E2j.LIZ(metricName.getMetricNames());
        }
    }

    public final void startMetricDurationMonitor(String str, String metricName) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            ((HashMap) c362340E2j.LIZJ).put(metricName, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public final void setCategory(String str, String key, String value) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            ((HashMap) c362340E2j.LJ).put(key, value);
        }
    }

    public final void setExtraLog(String str, String key, String value) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            ((HashMap) c362340E2j.LJFF).put(key, value);
        }
    }

    public final void addMetricDurationMonitor(String str, MetricNames metricName, long j) {
        C362340E2j c362340E2j;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            String metricName2 = metricName.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName2, "metricName");
            if (j > 0) {
                ((HashMap) c362340E2j.LIZLLL).put(metricName2, Long.valueOf(j));
            }
        }
    }

    public final String createDurationMonitor(String str, MonitorScenes scene, IDurationCalculator iDurationCalculator) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String sceneName = scene.getSceneName();
        if (iDurationCalculator == null) {
            iDurationCalculator = defaultDurationCalculator;
        }
        C362340E2j c362340E2j = new C362340E2j(sceneName, iDurationCalculator);
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = UUID.randomUUID().toString();
        }
        Intrinsics.checkNotNull(str);
        mDurationMonitors.put(str, c362340E2j);
        return str;
    }

    public final void startMetricDurationMonitor(String str, MetricNames metricName, Long l) {
        C362340E2j c362340E2j;
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c362340E2j = mDurationMonitors.get(str)) != null) {
            String metricName2 = metricName.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName2, "metricName");
            Map<String, Long> map = c362340E2j.LIZJ;
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            ((HashMap) map).put(metricName2, Long.valueOf(jElapsedRealtime));
        }
    }

    public final void addRenderMetric(String str, MetricNames apiDurationMetricName, MetricNames renderDurationMetricName) {
        Intrinsics.checkNotNullParameter(apiDurationMetricName, "apiDurationMetricName");
        Intrinsics.checkNotNullParameter(renderDurationMetricName, "renderDurationMetricName");
        C362340E2j c362340E2j = mDurationMonitors.get(str);
        if (c362340E2j != null) {
            String apiDurationMetricName2 = apiDurationMetricName.getMetricNames();
            String renderDurationMetricName2 = renderDurationMetricName.getMetricNames();
            Intrinsics.checkNotNullParameter(apiDurationMetricName2, "apiDurationMetricName");
            Intrinsics.checkNotNullParameter(renderDurationMetricName2, "renderDurationMetricName");
            Long l = (Long) ((HashMap) c362340E2j.LIZJ).get(apiDurationMetricName2);
            if (l != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
                if (jElapsedRealtime > 0) {
                    ((HashMap) c362340E2j.LIZLLL).put(renderDurationMetricName2, Long.valueOf(jElapsedRealtime));
                }
            }
        }
    }

    public final void createAndReportMonitor(MonitorScenes scene, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject2.put(entry2.getKey(), entry2.getValue());
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        if (map3 != null) {
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                jSONObject3.put(entry3.getKey(), entry3.getValue());
            }
        }
        ECMonitorService.Companion.monitorEvent(scene.getSceneName(), jSONObject2, jSONObject, jSONObject3);
    }
}
