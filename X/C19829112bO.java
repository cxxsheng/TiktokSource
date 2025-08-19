package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12bO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19829112bO {
    public final Map<String, String> LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public C19829112bO() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LIZ = concurrentHashMap;
        concurrentHashMap.put("scc_mode", "coreless");
        concurrentHashMap.put("scc_version", ProfileManager.VERSION);
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
    }

    public final void LIZIZ() {
        this.LIZJ = SystemClock.uptimeMillis();
        ((ConcurrentHashMap) this.LIZ).put("scc_report_reason", "scc_cloudservice");
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_check_delta", GeckoXAdapter.INVALID_BUCKET_ID);
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_label", "error");
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_backend_code", GeckoXAdapter.INVALID_BUCKET_ID);
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_ttnet_code", GeckoXAdapter.INVALID_BUCKET_ID);
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_user_wait_time", GeckoXAdapter.INVALID_BUCKET_ID);
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_result_apply", "0");
    }

    public final void LIZLLL() {
        if (((ConcurrentHashMap) this.LIZ).size() > 2 && this.LIZIZ > 0 && ((ConcurrentHashMap) this.LIZ).containsKey("scc_report_reason")) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZIZ;
            Map<String, String> map = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jUptimeMillis);
            sb.append("");
            ((ConcurrentHashMap) map).put("scc_total_cost", StringBuilderCache.release(sb));
            C1551150qMI.LIZIZ("ttwebview_scc", new HashMap(this.LIZ));
        }
    }

    public final void LIZJ(String str, boolean z) {
        String str2;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZLLL;
        Map<String, String> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jUptimeMillis);
        sb.append("");
        ((ConcurrentHashMap) map).put("scc_cloudservice_user_wait_time", StringBuilderCache.release(sb));
        Map<String, String> map2 = this.LIZ;
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        ((ConcurrentHashMap) map2).put("scc_cloudservice_result_apply", str2);
        if (!TextUtils.isEmpty(str)) {
            String str3 = (String) ((ConcurrentHashMap) this.LIZ).get("scc_cloudservice_result");
            if (!TextUtils.isEmpty(str3)) {
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    jSONObject.put("error", str);
                    ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.scc.cloudservice.wo.EventTracker", "onUserRequestEnd", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("json format error:");
                    sb2.append(str3);
                    StringBuilderCache.release(sb2);
                }
            }
        }
        LIZLLL();
    }

    public final void LIZ(int i, int i2, String str, String str2, JSONObject jSONObject) throws JSONException {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZJ;
        Map<String, String> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jUptimeMillis);
        sb.append("");
        ((ConcurrentHashMap) map).put("scc_cloudservice_check_delta", StringBuilderCache.release(sb));
        Map<String, String> map2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        ((ConcurrentHashMap) map2).put("scc_cloudservice_ttnet_code", StringBuilderCache.release(sb2));
        Map<String, String> map3 = this.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i2);
        sb3.append("");
        ((ConcurrentHashMap) map3).put("scc_cloudservice_backend_code", StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(str)) {
            ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_label", str);
        }
        if (jSONObject != null) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    jSONObject.put("scc_logid", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.scc.cloudservice.wo.EventTracker", "onCSEnd", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("json format error:");
                    sb4.append(e.toString());
                    StringBuilderCache.release(sb4);
                }
            }
            ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return;
        }
        ((ConcurrentHashMap) this.LIZ).put("scc_cloudservice_result", "{}");
    }
}
