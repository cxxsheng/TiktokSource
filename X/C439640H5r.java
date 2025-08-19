package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.monitor.PoiMetricNames;
import com.ss.android.ugc.aweme.monitor.PoiMonitorScenes;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0H5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439640H5r {
    public static final Map<String, C0H2R> LIZ;

    static {
        new C439640H5r();
        LIZ = new HashMap();
        new HashMap();
    }

    @JvmStatic
    public static final void LIZIZ(String str) throws JSONException {
        if (str == null) {
            return;
        }
        Map<String, C0H2R> map = LIZ;
        C0H2R c0h2r = (C0H2R) ((HashMap) map).get(str);
        if (c0h2r != null) {
            c0h2r.LIZ();
        }
        ((HashMap) map).remove(str);
    }

    @JvmStatic
    public static final String LIZ(PoiMonitorScenes scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0H2R c0h2r = new C0H2R(scene.getSceneName());
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ((HashMap) LIZ).put(string, c0h2r);
        return string;
    }

    public static void LIZLLL(String str, PoiMetricNames metricName) {
        C0H2R c0h2r;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (str != null && (c0h2r = (C0H2R) ((HashMap) LIZ).get(str)) != null) {
            String metricName2 = metricName.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName2, "metricName");
            c0h2r.LJ.put(metricName2, Boolean.TRUE);
            Long l = (Long) ((HashMap) c0h2r.LIZIZ).get(metricName2);
            if (l != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
                if (jElapsedRealtime > 0) {
                    ((HashMap) c0h2r.LIZJ).put(metricName2, Long.valueOf(jElapsedRealtime));
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String key, String value) {
        C0H2R c0h2r;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (str != null && (c0h2r = (C0H2R) ((HashMap) LIZ).get(str)) != null) {
            c0h2r.LIZIZ(key, value);
        }
    }
}
