package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.apm.data.type.ApiData;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.apm.util.ParseUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284570jQK extends AbstractC1284560jQJ<ApiData> {
    public static long B = 30000;
    public static boolean C;
    public int i;
    public volatile int k;
    public volatile List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public List<Pattern> f3123m;
    public List<String> n;
    public List<Pattern> o;
    public boolean p;
    public List<String> q;
    public List<String> r;
    public List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public List<String> f3124t;
    public boolean v;
    public double w;
    public boolean x;
    public boolean y;
    public boolean j = true;
    public final boolean u = true;
    public final List<InterfaceC1286460jTN> z = new LinkedList();
    public volatile InterfaceC1286460jTN A = null;

    public final boolean LJIIJ() {
        if (this.u && this.w != 0.0d) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1284560jQJ
    public final boolean LIZ(ITypeData iTypeData) {
        ApiData apiData = (ApiData) iTypeData;
        if (apiData != null && !TextUtils.isEmpty(apiData.LIZLLL)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1284560jQJ
    public final void LJ(ITypeData iTypeData) throws JSONException {
        int i;
        ApiData apiData = (ApiData) iTypeData;
        try {
            if (ActivityLifeObserver.getInstance() != null && !(!ActivityLifeObserver.getInstance().isForeground())) {
                i = 1;
            } else {
                i = 0;
            }
            if (apiData.LJII.isNull("front")) {
                apiData.LJII.put("front", i);
            }
            if (C && ApmContext.getAppLaunchStartTimestamp() != 0 && System.currentTimeMillis() - ApmContext.getAppLaunchStartTimestamp() <= B) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("trace_base", ApmContext.getAppLaunchStartTimestamp());
                    apiData.LJII.put("relate_start_trace", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.ApiData", "appendLaunchTraceInfo", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (apiData.LJII.isNull("net_consume_type")) {
                apiData.LJII.put("net_consume_type", "ttnet");
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.dat.pip1.NetDataPipeline", "hookBeforeRealHandle", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1284560jQJ
    public final void LIZJ(ITypeData iTypeData) throws JSONException {
        boolean z;
        ApiData apiData = (ApiData) iTypeData;
        String str = apiData.LIZLLL;
        String str2 = apiData.LIZ;
        boolean z2 = !apiData.LJII.isNull("hit_rules");
        if (!z2 && !LJI(str, apiData.LJII)) {
            return;
        }
        JSONObject jSONObjectPackLog = apiData.packLog();
        JsonUtils.combineJson(jSONObjectPackLog, apiData.LJII);
        if (jSONObjectPackLog == null) {
            return;
        }
        if (!z2 && !LJII(str2, str, jSONObjectPackLog)) {
            z = false;
        } else {
            z = true;
        }
        if (this.u) {
            String str3 = apiData.LIZ;
            try {
                if (!TextUtils.equals(str3, "api_all")) {
                    if (TextUtils.equals(str3, "api_error")) {
                        jSONObjectPackLog.put("net_log_type", "api_error_v2");
                    }
                } else {
                    jSONObjectPackLog.put("net_log_type", "api_all_v2");
                }
                if (!LJIIJ() || !this.j) {
                    if (this.i == 1 && this.j) {
                        jSONObjectPackLog.put("inject_tracelog", "02");
                    }
                } else {
                    jSONObjectPackLog.put("inject_tracelog", "01");
                }
                double d = this.w;
                if (d != 0.0d) {
                    jSONObjectPackLog.put("enable_base_api_all", d);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.dat.pip1.NetDataPipeline", "addNetWorkV2Info", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LJIIIIZZ("requestHeader", this.s, jSONObjectPackLog);
        LJIIIIZZ("responseHeader", this.f3124t, jSONObjectPackLog);
        if (((LinkedList) this.z).size() > 0 && "api_all".equals(str2) && !apiData.LJII.optBoolean("download", false)) {
            for (InterfaceC1286460jTN interfaceC1286460jTN : this.z) {
                if (interfaceC1286460jTN != null) {
                    interfaceC1286460jTN.LIZ(str, apiData.LJII);
                }
            }
        }
        if (z && this.p && ParseUtils.isMatch(str, this.q, null)) {
            LJFF(str2, str2, jSONObjectPackLog, true, false, true);
        }
        LJFF(str2, str2, jSONObjectPackLog, z, true, false);
    }

    public final boolean LJI(String str, JSONObject jSONObject) {
        if (ParseUtils.isHostEquals(str, this.r) || (!NetUtils.isNetworkAvailable(ApmContext.getContext()) && !this.x)) {
            return false;
        }
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("cronet_internal_error_code");
                if ("11".equals(jSONObject.optString("cronet_error_code"))) {
                    if ("-999".equals(strOptString) && !this.v) {
                        return false;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.dat.pip1.NetDataPipeline", "isCancelErrorCode", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[PHI: r6
      0x006a: PHI (r6v5 int) = (r6v1 int), (r6v2 int), (r6v1 int), (r6v1 int) binds: [B:15:0x0033, B:29:0x0062, B:21:0x004a, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(java.lang.String r11, org.json.JSONObject r12) throws org.json.JSONException {
        /*
            r10 = this;
            boolean r0 = r10.LJIIJ()
            r9 = 0
            if (r0 != 0) goto L41
            int r0 = r10.i
            if (r0 != 0) goto L41
            boolean r0 = r10.y
            if (r0 == 0) goto L38
            java.util.List<java.lang.String> r1 = r10.n
            r0 = 0
            boolean r0 = com.bytedance.apm.util.ParseUtils.isMatch(r11, r1, r0)
        L16:
            if (r0 != 0) goto L41
            r8 = 0
        L19:
            java.lang.String r0 = "smart_traffic"
            boolean r7 = X.C1285970jSa.LIZLLL(r0)
            if (r7 == 0) goto L36
            r6 = r8 | 4
        L23:
            java.lang.String r0 = "requestHeader"
            java.lang.String r2 = r12.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r5 = "c.b.apm.dat.pip1.NetDataPipeline"
            java.lang.String r4 = "1"
            java.lang.String r3 = "org/json/JSONException"
            if (r0 != 0) goto L6a
            goto L43
        L36:
            r6 = r8
            goto L23
        L38:
            java.util.List<java.lang.String> r1 = r10.n
            java.util.List<java.util.regex.Pattern> r0 = r10.o
            boolean r0 = com.bytedance.apm.util.ParseUtils.isMatch(r11, r1, r0)
            goto L16
        L41:
            r8 = 1
            goto L19
        L43:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L61
            r1.<init>(r2)     // Catch: org.json.JSONException -> L61
            X.0jPZ r0 = r10.e     // Catch: org.json.JSONException -> L61
            if (r0 == 0) goto L6a
            X.0jPb r0 = (X.C1284120jPb) r0     // Catch: org.json.JSONException -> L61
            boolean r0 = r0.LIZ(r1)     // Catch: org.json.JSONException -> L61
            if (r0 == 0) goto L6a
            X.0jPZ r0 = r10.e     // Catch: org.json.JSONException -> L61
            if (r0 == 0) goto L5d
            X.0jPb r0 = (X.C1284120jPb) r0     // Catch: org.json.JSONException -> L61
            r0.LIZIZ(r12)     // Catch: org.json.JSONException -> L61
        L5d:
            r2 = 1
            r6 = r6 | 16
            goto L6b
        L61:
            r1 = move-exception
            java.lang.String r0 = "movingLineHit"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L6a:
            r2 = 0
        L6b:
            java.lang.String r0 = "hit_rules"
            r12.put(r0, r6)     // Catch: org.json.JSONException -> L71
            goto L77
        L71:
            r1 = move-exception
            java.lang.String r0 = "handleApiAllSample"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L77:
            if (r8 != 0) goto L7d
            if (r7 != 0) goto L7d
            if (r2 == 0) goto L7e
        L7d:
            r9 = 1
        L7e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284570jQK.LJIIIZ(java.lang.String, org.json.JSONObject):boolean");
    }

    @Override // X.AbstractC1284560jQJ, com.bytedance.services.slardar.config.IConfigListener
    public final void onRefresh(JSONObject jSONObject, boolean z) {
        boolean z2;
        JSONObject jsonObject = ParseUtils.getJsonObject(jSONObject, "network_image_modules");
        boolean z3 = true;
        if (jsonObject != null) {
            JSONObject jsonObject2 = ParseUtils.getJsonObject(jsonObject, "network");
            if (jsonObject2 != null) {
                this.l = ParseUtils.parseList(jsonObject2, "api_block_list");
                this.f3123m = ParseUtils.parsePatterns(jsonObject2, "api_block_list");
                this.n = ParseUtils.parseMapList(jsonObject2, "api_allow_list");
                this.o = ParseUtils.parseMapPatterns(jsonObject2, "api_allow_list");
                this.i = jsonObject2.optInt("enable_api_all_upload", 0);
                this.j = jsonObject2.optBoolean("enable_trace_log", true);
                this.k = jsonObject2.optInt("enable_api_error_upload", 1);
                if (jsonObject2.optInt("enable_cancel_error_report") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.v = z2;
                this.s = ParseUtils.parseMapList(jsonObject2, "request_allow_header");
                this.f3124t = ParseUtils.parseMapList(jsonObject2, "response_allow_header");
                this.w = jsonObject2.optDouble("enable_base_api_all", 0.0d);
            }
            JSONObject jsonObject3 = ParseUtils.getJsonObject(jsonObject, "image");
            if (jsonObject3 != null) {
                this.r = ParseUtils.parseMapList(jsonObject3, "image_allow_list");
            }
        }
        JSONObject jSONObjectOptJSONObject = JsonUtils.optJSONObject(jSONObject, "general", "slardar_api_settings", "network_monitor_double_upload");
        if (jSONObjectOptJSONObject != null) {
            if (1 != jSONObjectOptJSONObject.optInt("enable_open")) {
                z3 = false;
            }
            this.p = z3;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("allow_list");
            this.q = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        this.q.add(strOptString);
                    }
                }
            }
        }
    }

    public final boolean LJII(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (TextUtils.equals(str, "api_all")) {
            if (LJIIJ()) {
                LJIIIZ(str2, jSONObject);
                return true;
            }
            if (!ParseUtils.isMatch(str2, this.l, this.f3123m)) {
                return LJIIIZ(str2, jSONObject);
            }
            return false;
        }
        if (TextUtils.equals(str, "api_error") && this.k == 1) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(String str, List list, JSONObject jSONObject) throws JSONException {
        if (list != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        String strOptString = jSONObject.optString(str);
                        if (!TextUtils.isEmpty(strOptString)) {
                            JSONObject jSONObject2 = new JSONObject(strOptString);
                            JSONObject jSONObject3 = new JSONObject();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (list.contains(next)) {
                                    jSONObject3.put(next, jSONObject2.opt(next));
                                }
                            }
                            jSONObject.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.dat.pip1.NetDataPipeline", "checkWhiteHeaderSetting", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm.dat.pip1.NetDataPipeline", "checkWhiteHeaderSetting", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
