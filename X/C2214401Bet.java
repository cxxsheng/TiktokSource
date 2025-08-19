package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214401Bet {
    public final C0O67 LIZ;
    public final Map<String, Map<String, Long>> LIZIZ;

    public final void LIZ(DynamicRegion dynamicRegion) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "dynamicRegion");
        LIZJ(dynamicRegion.getTemplateUrl(), "load_start");
    }

    public C2214401Bet(C0O67 eventTracker) {
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.LIZ = eventTracker;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(DynamicRegion dynamicRegion) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "dynamicRegion");
        LIZJ(dynamicRegion.getTemplateUrl(), "on_load_success");
        String templateUrl = dynamicRegion.getTemplateUrl();
        if (templateUrl != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(C2214421Bev.LIZ(dynamicRegion));
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(templateUrl);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), String.valueOf(((Number) entry.getValue()).longValue()));
                }
            }
            this.LIZ.LIZIZ("livesdk_ligo_load_perf", linkedHashMap);
        }
    }

    public final void LIZJ(String str, String str2) {
        Long l;
        Long l2;
        Long l3;
        if (str == null) {
            return;
        }
        try {
            if (!this.LIZIZ.containsKey(str)) {
                this.LIZIZ.put(str, new LinkedHashMap());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
            if (map != null) {
            }
            if (Intrinsics.areEqual(str2, "on_template_loaded")) {
                Map map2 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                if (map2 != null && (l3 = (Long) map2.get("load_start")) != null && l3.longValue() > 0) {
                    long jLongValue = l3.longValue();
                    Map map3 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                    if (map3 != null) {
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str2, "on_load_success")) {
                Map map4 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                if (map4 != null && (l2 = (Long) map4.get("on_template_loaded")) != null && l2.longValue() > 0) {
                    long jLongValue2 = l2.longValue();
                    Map map5 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                    if (map5 != null) {
                    }
                }
                Map map6 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                if (map6 != null && (l = (Long) map6.get("load_start")) != null && l.longValue() > 0) {
                    long jLongValue3 = l.longValue();
                    Map map7 = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
                    if (map7 != null) {
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.lig.mon.lig23", "rectim3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
