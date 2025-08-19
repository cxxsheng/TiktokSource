package com.bytedance.android.livesdk.chatroom.helper;

import X.C278290Aoi;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class LiveUserInterfaceTracer implements ILiveUxTracer {
    public Function0<Unit> _beforeReportCallback;
    public final Map<String, Map<String, Long>> scenePhaseTimeStamp = new LinkedHashMap();
    public final Map<String, Object> arguments = new LinkedHashMap();
    public final List<C278290Aoi> customReportDurations = new ArrayList();
    public final Map<String, Long> directMarkedDurations = new LinkedHashMap();
    public final Map<String, Long> singlePhaseTimestamp = new LinkedHashMap();

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void reset() {
        this.arguments.clear();
        this.scenePhaseTimeStamp.clear();
        this.customReportDurations.clear();
        this.directMarkedDurations.clear();
        this.singlePhaseTimestamp.clear();
    }

    private final JSONObject generateCategoryJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object argument = getArgument("is_commerce_room");
        if (argument != null) {
            jSONObject.put("is_commerce_room", argument);
        }
        Object argument2 = getArgument("first_after_app_launch");
        if (argument2 != null) {
            jSONObject.put("first_after_app_launch", argument2);
        }
        Object argument3 = getArgument("slide_container_create");
        if (argument3 != null) {
            jSONObject.put("slide_container_create", argument3);
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void report() throws JSONException {
        Function0<Unit> function0 = this._beforeReportCallback;
        if (function0 != null) {
            function0.invoke();
        }
        this._beforeReportCallback = null;
        LiveTracingMonitor.LIZLLL("ttlive_enter_room_ux_trace", LiveTracingMonitor.EventModule.ENTER_ROOM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, generateCategoryJson(), generateMetricsJson(), new JSONObject());
        reset();
    }

    private final JSONObject generateMetricsJson() throws JSONException {
        JSONObject jSONObjectProcessSceneStartEndDurations = processSceneStartEndDurations();
        for (C278290Aoi c278290Aoi : this.customReportDurations) {
            long customSceneDurationMs = getCustomSceneDurationMs(c278290Aoi.LIZIZ, c278290Aoi.LIZJ, c278290Aoi.LIZLLL, c278290Aoi.LJ);
            if (customSceneDurationMs >= 0) {
                jSONObjectProcessSceneStartEndDurations.put(c278290Aoi.LIZ, customSceneDurationMs);
            }
        }
        for (Map.Entry<String, Long> entry : this.directMarkedDurations.entrySet()) {
            jSONObjectProcessSceneStartEndDurations.put(entry.getKey(), entry.getValue().longValue());
        }
        return jSONObjectProcessSceneStartEndDurations;
    }

    private final JSONObject processSceneStartEndDurations() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Map<String, Long>> entry : this.scenePhaseTimeStamp.entrySet()) {
            String key = entry.getKey();
            Map<String, Long> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                long sceneDurationMs = getSceneDurationMs(key, "start", "end");
                if (sceneDurationMs >= 0) {
                    jSONObject.put(key, sceneDurationMs);
                }
            }
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void setBeforeReportCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this._beforeReportCallback = callback;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public Object getArgument(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.arguments.get(key);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public long getDirectDuration(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Long l = this.directMarkedDurations.get(name);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public long getSingleTimeStamp(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Long l = this.singlePhaseTimestamp.get(scene);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void recordSingleTimeStamp(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.singlePhaseTimestamp.put(scene, Long.valueOf(SystemClock.uptimeMillis()));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void setArgument(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.arguments.put(key, obj);
        } else {
            this.arguments.remove(key);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void traceDirectDuration(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt__StringsKt.isBlank(name) && j >= 0) {
            this.directMarkedDurations.put(name, Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public long getTimeStamp(String scene, String milestone) {
        Long l;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        Map<String, Long> map = this.scenePhaseTimeStamp.get(scene);
        if (map != null && (l = map.get(milestone)) != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void recordTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        Map<String, Long> map = this.scenePhaseTimeStamp.get(scene);
        if (map == null) {
            map = new HashMap<>(2);
            this.scenePhaseTimeStamp.put(scene, map);
        }
        map.put(milestone, Long.valueOf(SystemClock.uptimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(", ");
        sb.append(milestone);
        sb.append(": ");
        sb.append(map.get(milestone));
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public long getSceneDurationMs(String scene, String start, String end) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return getCustomSceneDurationMs(scene, start, scene, end);
    }

    private final long getCustomSceneDurationMs(String str, String str2, String str3, String str4) {
        Long l;
        Long l2;
        Map<String, Long> map = this.scenePhaseTimeStamp.get(str);
        if (map != null && (l = map.get(str2)) != null) {
            long jLongValue = l.longValue();
            Map<String, Long> map2 = this.scenePhaseTimeStamp.get(str3);
            if (map2 != null && (l2 = map2.get(str4)) != null) {
                long jLongValue2 = l2.longValue() - jLongValue;
                if (jLongValue2 <= 0) {
                    return 0L;
                }
                return jLongValue2;
            }
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveUxTracer
    public void markDurationForReport(String name, String sceneStart, String milestoneStart, String sceneEnd, String mileStoneEnd) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sceneStart, "sceneStart");
        Intrinsics.checkNotNullParameter(milestoneStart, "milestoneStart");
        Intrinsics.checkNotNullParameter(sceneEnd, "sceneEnd");
        Intrinsics.checkNotNullParameter(mileStoneEnd, "mileStoneEnd");
        this.customReportDurations.add(new C278290Aoi(name, sceneStart, milestoneStart, sceneEnd, mileStoneEnd));
    }
}
