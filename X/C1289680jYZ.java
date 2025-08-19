package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.agent.instrumentation.transaction.TransactionState;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289680jYZ {
    public static void LIZ(TransactionState transactionState) throws JSONException {
        if (transactionState == null) {
            return;
        }
        C1289690jYa c1289690jYaLIZ = transactionState.LIZ();
        if (ApmContext.isDebugMode()) {
            String str = DebugLogger.TAG_NET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auto plugin, reportMonitorData: ");
            sb.append(c1289690jYaLIZ.toString());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sent_bytes", c1289690jYaLIZ.LJI);
            jSONObject2.put("received_bytes", c1289690jYaLIZ.LJII);
            jSONObject.put("response", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("request_log", jSONObject);
            jSONObject3.put("net_consume_type", "httpurlconnection");
            long j = c1289690jYaLIZ.LIZLLL;
            long j2 = transactionState.LIZJ;
            if (j2 == 0) {
                j2 = c1289690jYaLIZ.LIZ;
            }
            AsyncEventManager.getInstance().post(new RunnableC1285190jRK(j, j2, c1289690jYaLIZ.LIZIZ, "", c1289690jYaLIZ.LJ, jSONObject3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.okhttp3.MonitorRecorder", "reportMonitorData", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
