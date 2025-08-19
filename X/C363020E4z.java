package X;

import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.bullet.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0E4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363020E4z {
    public static final Map<String, C0E51> LIZ = new HashMap();
    public static final HashMap<String, FpsTracer> LIZIZ = new HashMap<>();

    public static boolean LIZIZ(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("channel");
        if (queryParameter == null) {
            queryParameter = "";
        }
        List<String> listLIZ = ECSettingKeys.getRIFLE_MONITOR_WHITE_LIST().LIZ();
        if (listLIZ != null) {
            return listLIZ.contains(queryParameter);
        }
        return false;
    }

    public static String LIZ(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("channel");
        if (queryParameter != null && queryParameter.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_");
            sb.append(queryParameter);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static void LIZJ(String url) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIZIZ(url) && (strLIZ = LIZ(url)) != null) {
            ApmAgent.addPerfTag("e_commerce", strLIZ);
            HashMap map = new HashMap();
            map.put("e_commerce", strLIZ);
            Npth.addTags(map);
        }
    }

    public static void LIZLLL(String url, boolean z) throws JSONException {
        C0E51 c0e51;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIZIZ(url) && LIZ(url) != null && (c0e51 = (C0E51) ((HashMap) LIZ).get(url)) != null) {
            String metricName = MetricNames.DURATION.getMetricNames();
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            Long l = (Long) ((HashMap) c0e51.LIZIZ).get(metricName);
            if (l != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
                if (jElapsedRealtime > 0) {
                    ((HashMap) c0e51.LIZJ).put(metricName, Long.valueOf(jElapsedRealtime));
                }
            }
            if (z) {
                try {
                    Map<String, String> mapEmptyMap = c0e51.LIZLLL;
                    if (!(mapEmptyMap instanceof Map) || mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    JSONObject jSONObject = new JSONObject(mapEmptyMap);
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : ((HashMap) c0e51.LIZJ).entrySet()) {
                        String str = (String) entry.getKey();
                        long jLongValue = ((Number) entry.getValue()).longValue();
                        if (jLongValue > 0) {
                            jSONObject2.put(str, String.valueOf(jLongValue));
                        }
                    }
                    ECMonitorService.Companion.monitorEvent(c0e51.LIZ, jSONObject, jSONObject2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.mon.ech23", "r", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            ((HashMap) LIZ).remove(url);
        }
    }
}
