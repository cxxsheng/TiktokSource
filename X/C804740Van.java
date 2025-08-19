package X;

import X.C804740Van;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.monitor.IAccountSdkMonitorService;
import com.bytedance.sdk.account.monitor.MonitorProcessor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Van, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804740Van {
    public static final Map<String, Long> LIZ = new ConcurrentHashMap();

    public static void LIZIZ(final long j) {
        final String str = "TokenFactory";
        LIZJ(600000L, "passport_time_request_takes_too_long", new Function0<JSONObject>() { // from class: com.bytedance.sdk.account.time.RealTimeMonitor$monitorRequestTakesTooLong$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                return C804740Van.LIZ(TuplesKt.to("request_duration", Long.valueOf(j)), TuplesKt.to("source", str));
            }
        });
    }

    public static JSONObject LIZ(Pair... pairArr) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Pair pair : pairArr) {
                jSONObject.put((String) pair.getFirst(), pair.getSecond());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.tim19.RealTimeMonitor", "jsonObjectOf", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static void LIZJ(long j, String str, Function0 function0) {
        long jLongValue;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        Long l = (Long) concurrentHashMap.get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (j > 0) {
            if (jElapsedRealtime > jLongValue && jElapsedRealtime - jLongValue < j) {
                return;
            } else {
                concurrentHashMap.put(str, Long.valueOf(jElapsedRealtime));
            }
        }
        try {
            C804750Vao c804750Vao = C804750Vao.LIZJ;
            c804750Vao.getClass();
            IAccountSdkMonitorService iAccountSdkMonitorService = (IAccountSdkMonitorService) C804750Vao.LIZIZ.getValue(c804750Vao, C804750Vao.LIZ[0]);
            MonitorProcessor.LIZLLL.getClass();
            MonitorProcessor.LIZIZ(str, iAccountSdkMonitorService, function0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.tim19.RealTimeMonitor", "r", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("RealTimeMonitor", "Error assembling report params", e);
        }
    }
}
