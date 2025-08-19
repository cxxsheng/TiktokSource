package X;

import android.os.SystemClock;
import com.bytedance.locallife.biz.common.monitor.PoiMetricNames;
import com.bytedance.locallife.biz.common.monitor.PoiMonitorScenes;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902990zVm {
    public static final Map<String, C1014760cP9> LIZ = new HashMap();

    static {
        new HashMap();
    }

    @JvmStatic
    public static final String LIZ(PoiMonitorScenes scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1014760cP9 c1014760cP9 = new C1014760cP9(scene.getSceneName());
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        ((HashMap) LIZ).put(string, c1014760cP9);
        return string;
    }

    @JvmStatic
    public static final void LIZIZ(String str, PoiMetricNames metricName) {
        C1014760cP9 c1014760cP9;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c1014760cP9 = (C1014760cP9) ((HashMap) LIZ).get(str)) != null) {
            String metricName2 = metricName.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName2, "metricName");
            ((HashMap) c1014760cP9.LIZIZ).put(metricName2, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }
}
