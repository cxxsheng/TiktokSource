package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.core.MonitorSharedPreferences;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.slardar.config.IConfigListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* renamed from: X.0jQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284410jQ4 implements AsyncEventManager.IMonitorTimeTask {
    public volatile boolean a;
    public volatile boolean b;
    public volatile JSONObject c;
    public volatile JSONObject d;
    public volatile JSONObject e;
    public volatile SharedPreferences h;
    public IQueryParams i;
    public JSONObject j;
    public boolean k;
    public volatile boolean o;
    public boolean p;
    public boolean q;
    public volatile long r;
    public volatile long s;

    /* renamed from: t, reason: collision with root package name */
    public List<IConfigListener> f3122t;
    public List<String> f = C1284530jQG.LIZ;
    public volatile long g = 1200;
    public long l = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f3121m = 60000;
    public long n = -1;

    public final void LIZJ() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    this.h = MonitorSharedPreferences.getSharedPreferences(ApmContext.getContext(), "monitor_config");
                }
            }
        }
    }

    public final void LJ() {
        if (!this.a) {
            this.a = true;
            List<IConfigListener> list = this.f3122t;
            if (list != null) {
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (it.hasNext()) {
                    try {
                        ((IConfigListener) it.next()).onReady();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher", "notifyListenerReady", "java/lang/Throwable", ProfileManager.VERSION);
                        if (ApmContext.isDebugMode()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        EnsureManager.ensureNotReachHere(th);
                    }
                }
            }
        }
    }

    public final String LJI() {
        LIZJ();
        String string = this.h.getString("monitor_net_config", "");
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SlardarConfigFetcher.queryFromLocal: ");
            sb.append(string);
            Logger.i("apm_initializing", StringBuilderCache.release(sb));
        }
        return string;
    }

    public final JSONObject LJIIIIZZ() {
        HashMap map;
        Map<String, String> queryParams;
        IQueryParams iQueryParams = this.i;
        if (iQueryParams != null && iQueryParams.getQueryParams() != null && (queryParams = this.i.getQueryParams()) != null) {
            map = new HashMap(queryParams);
        } else {
            map = new HashMap();
        }
        map.put("last_calculate_timestamp", String.valueOf(this.r / 1000));
        map.put("last_full_calculate_timestamp", String.valueOf(this.s / 1000));
        if (System.currentTimeMillis() - this.r >= 345600000) {
            map.put("force_refresh", String.valueOf(1));
        }
        map.put("minor_version", ProfileManager.VERSION);
        return new JSONObject(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284410jQ4.LJIIJJI():boolean");
    }

    @Override // com.bytedance.apm.thread.AsyncEventManager.IMonitorTimeTask
    public void onTimeEvent(long j) {
        LJII(false);
    }

    public final boolean LIZLLL(long j) {
        long j2 = this.f3121m;
        if (j2 > 60000) {
            if (j - this.n > j2) {
                return true;
            }
            return false;
        }
        if (j - this.l > this.g * 1000) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(JSONObject jSONObject) {
        SharedPreferences sharedPreferences;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = true;
        if (jSONObject.optJSONObject("general") != null) {
            C464340I2r.LIZJ(32, !r1.optBoolean("enable_salvage_log", true));
        }
        JSONObject jSONObjectOptJSONObject = JsonUtils.optJSONObject(jSONObject, "performance_modules", "smooth");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.optInt("block_enable_upload", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            C464340I2r.LIZJ(1, z3);
            if (jSONObjectOptJSONObject.optInt("enable_trace", 0) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            C464340I2r.LIZJ(2, z4);
            if (jSONObjectOptJSONObject.optInt("enable_stack_sampling", 0) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            C464340I2r.LIZJ(64, z5);
            if (jSONObjectOptJSONObject.optInt("enable_history_message_logging", 0) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            C464340I2r.LIZJ(128, z6);
            C464340I2r.LJ = jSONObjectOptJSONObject.optLong("atrace_tag", 0L);
            C464340I2r.LIZLLL = ((C1284460jQ9.LIZIZ(jSONObject) << 29) & (-536870912)) + (C464340I2r.LIZLLL & 536870911);
            if (jSONObjectOptJSONObject.optInt("enable_socket_total_traffic_collect", 0) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            C464340I2r.LIZJ(256, z7);
            if (jSONObjectOptJSONObject.optInt("enable_socket_dumpstack_collect", 0) == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            C464340I2r.LIZJ(512, z8);
        }
        JSONObject jSONObjectOptJSONObject2 = JsonUtils.optJSONObject(jSONObject, "performance_modules", "start_trace");
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.optInt("enable_perf_data_collect", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            C464340I2r.LIZJ(4, z);
            if (jSONObjectOptJSONObject2.optInt("enable_lock_data_collect", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            C464340I2r.LIZJ(8, z2);
            if (jSONObjectOptJSONObject2.optInt("enable_long_sleep_data_collect", 0) != 1) {
                z9 = false;
            }
            C464340I2r.LIZJ(16, z9);
        }
        if ((jSONObjectOptJSONObject != null || jSONObjectOptJSONObject2 != null) && (sharedPreferences = C464340I2r.LIZIZ) != null) {
            sharedPreferences.edit().putInt("monitor_switch_config_first_flag", C464340I2r.LIZLLL).putLong("monitor_switch_config_atrace_flag", C464340I2r.LJ).apply();
        }
    }

    public final boolean LIZIZ(HttpResponse httpResponse) {
        Object objValueOf;
        if (httpResponse != null && httpResponse.getStatusCode() == 200) {
            byte[] responseBytes = httpResponse.getResponseBytes();
            if (responseBytes == null) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(new String(responseBytes));
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resultJSON:");
                sb.append(jSONObject);
                C1284320jPv.LIZ("SlardarConfigFetcher", StringBuilderCache.release(sb));
                DoctorManager.getInstance().onEvent("APM_SETTING_UPDATE_FROM_NET_RESULT", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ApmContext.getHeader().optString("aid"));
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            return LJIIL(jSONObjectOptJSONObject);
        }
        if (ApmContext.isDebugMode()) {
            DoctorManager doctorManager = DoctorManager.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("statusCode error:");
            if (httpResponse == null) {
                objValueOf = "null";
            } else {
                objValueOf = Integer.valueOf(httpResponse.getStatusCode());
            }
            sb2.append(objValueOf);
            doctorManager.onEvent("APM_SETTING_UPDATE_FROM_NET_ERROR", StringBuilderCache.release(sb2));
        }
        return false;
    }

    public final void LJIIJ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        JSONObject jSONObject3;
        if (JsonUtils.isEmpty(jSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = JsonUtils.optJSONObject(jSONObject, "general", "slardar_api_settings");
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("fetch_setting");
            if (jSONObjectOptJSONObject3 != null) {
                this.g = jSONObjectOptJSONObject3.optLong("fetch_setting_interval", 1200L);
            }
            if (this.g < 600) {
                this.g = 600L;
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("custom_event_settings");
        if (jSONObjectOptJSONObject4 != null) {
            this.c = jSONObjectOptJSONObject4.optJSONObject("allow_log_type");
            this.d = jSONObjectOptJSONObject4.optJSONObject("allow_metric_type");
            this.e = jSONObjectOptJSONObject4.optJSONObject("allow_service_name");
        }
        this.j = jSONObject;
        if (!TextUtils.isEmpty("exception_modules") && (jSONObject3 = this.j) != null) {
            jSONObject2 = jSONObject3.optJSONObject("exception_modules");
        } else {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(BgAudioManagerClient.API_CALLBACK_EXCEPTION)) != null) {
            if (jSONObjectOptJSONObject.optInt("enable_upload") == 1) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
        if (this.e != null && !TextUtils.isEmpty("apm_cost") && this.e.optInt("apm_cost") == 1) {
            C1285850jSO.LJI = new C1284490jQC(this);
            C1285850jSO.LJII = true;
        }
    }

    public final void LJII(boolean z) {
        boolean z2;
        if (this.h.getBoolean("monitor_is_safe_mode", false)) {
            return;
        }
        if (ApmContext.isDebugMode()) {
            String[] strArr = new String[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SlardarConfigFetcher.queryFromNet.");
            if (!this.q && !this.p) {
                z2 = false;
            } else {
                z2 = true;
            }
            sb.append(z2);
            sb.append(" ");
            sb.append(LIZLLL(System.currentTimeMillis()));
            strArr[0] = StringBuilderCache.release(sb);
            Logger.i("apm_initializing", strArr);
            DoctorManager doctorManager = DoctorManager.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("queryFromNet:");
            sb2.append(z);
            doctorManager.onEvent("APM_SETTING_UPDATE_FROM_NET", StringBuilderCache.release(sb2));
        }
        if (this.q || this.p) {
            if (z || LIZLLL(System.currentTimeMillis())) {
                if (!NetUtils.isNetworkAvailable(ApmContext.getContext())) {
                    if (ApmContext.isDebugMode()) {
                        Logger.i("apm_initializing", "SlardarConfigFetcher.queryFromNet.NetworkUnavailable");
                        DoctorManager.getInstance().onEvent("APM_SETTING_UPDATE_FROM_NET_ERROR", "network not available");
                        return;
                    }
                    return;
                }
                IQueryParams iQueryParams = this.i;
                if (iQueryParams != null && iQueryParams.getQueryParams() != null && !this.i.getQueryParams().isEmpty()) {
                    if (this.r == 0) {
                        this.r = this.h.getLong("monitor_last_calculate_timestamp_v5", 0L);
                    }
                    if (this.s == 0) {
                        this.s = this.h.getLong("monitor_last_full_calculate_timestamp_v5", 0L);
                    }
                    this.n = System.currentTimeMillis();
                    Iterator<String> it = this.f.iterator();
                    boolean zLIZIZ = false;
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            try {
                                JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ();
                                String strOptString = ApmContext.getHeader().optString("aid");
                                HashMap map = new HashMap();
                                map.put("Content-Type", "application/json; charset=utf-8");
                                JSONObject jSONObject = new JSONObject();
                                if (!TextUtils.isEmpty(strOptString) && !strOptString.equals("0")) {
                                    jSONObject.put(strOptString, jSONObjectLJIIIIZZ);
                                }
                                HttpResponse httpResponseDoPost = ApmContext.doPost(next, LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), map), map);
                                if (ApmContext.isDebugMode()) {
                                    DoctorManager.getInstance().onEvent("APM_SETTING_UPDATE_FROM_NET_REQUEST", next);
                                }
                                zLIZIZ = LIZIZ(httpResponseDoPost);
                                if (ApmContext.isDebugMode()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("SlardarConfigFetcher.queryFromNet.fetchResult: ");
                                    sb3.append(httpResponseDoPost.getResponseBytes().length);
                                    sb3.append(" ");
                                    sb3.append(zLIZIZ);
                                    Logger.i("apm_initializing", StringBuilderCache.release(sb3));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher", "queryFromNet", "java/lang/Throwable", ProfileManager.VERSION);
                                if (ApmContext.isDebugMode()) {
                                    DoctorManager doctorManager2 = DoctorManager.getInstance();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("queFromNetError:");
                                    sb4.append(th);
                                    doctorManager2.onEvent("APM_SETTING_UPDATE_FROM_NET_ERROR", StringBuilderCache.release(sb4));
                                }
                            }
                            if (zLIZIZ) {
                                break;
                            }
                        } else if (!zLIZIZ) {
                            this.f3121m = Math.min(this.f3121m * 2, 600000L);
                            return;
                        }
                    }
                    this.f3121m = 60000L;
                    return;
                }
                if (ApmContext.isDebugMode()) {
                    Logger.i("apm_initializing", "SlardarConfigFetcher.queryFromNet.ParamsEmpty");
                    DoctorManager.getInstance().onEvent("APM_SETTING_UPDATE_FROM_NET_ERROR", "mQueryParams not available");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284410jQ4.LJIIL(org.json.JSONObject):boolean");
    }

    public static byte[] LIZ(byte[] bArr, Map<String, String> map) throws IOException {
        if (bArr.length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ((HashMap) map).put("Content-Encoding", "gzip");
                    return byteArray;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.con1.SlardarConfigFetcher", "com3", "java/io/IOException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "SlardarConfigFetcher->compress");
                    throw e;
                }
            } catch (Throwable th) {
                gZIPOutputStream.close();
                throw th;
            }
        }
        return bArr;
    }

    public final void LJFF(JSONObject jSONObject, boolean z) {
        List<IConfigListener> list = this.f3122t;
        if (list != null) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                try {
                    ((IConfigListener) it.next()).onRefresh(jSONObject, z);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.con1.SlardarConfigFetcher", "notifyListenerRefresh", "java/lang/Throwable", ProfileManager.VERSION);
                    if (ApmContext.isDebugMode()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    EnsureManager.ensureNotReachHere(th);
                }
            }
        }
    }
}
