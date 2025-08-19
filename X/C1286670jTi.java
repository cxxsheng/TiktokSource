package X;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.Pair;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286670jTi implements InterfaceC1287070jUM, IActivityLifeObserver {

    /* renamed from: t, reason: collision with root package name */
    public static String f3126t = "bg_never_front";
    public volatile boolean a;
    public volatile boolean b;
    public Map<String, Pair<Long, Long>> e;
    public Map<String, Pair<Long, Long>> f;
    public Map<String, Pair<Long, Long>> g;
    public long h;
    public long n;
    public final C1286820jTx p;
    public volatile C1286900jU5 q;
    public final C1286680jTj r;
    public final C1284070jPW<C1284040jPT> c = new C1284070jPW<>(20);
    public final C1284070jPW<String> d = new C1284070jPW<>(20);
    public long i = -1;
    public long j = 0;
    public long k = 0;
    public long l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f3127m = 0;
    public long o = 0;
    public final InterfaceC1282620jNB s = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    public final boolean LIZLLL() {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isBackground(): ");
            sb.append(!ActivityLifeObserver.getInstance().isForeground());
            Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        return !ActivityLifeObserver.getInstance().isForeground();
    }

    public final synchronized void LJIIIIZZ() {
        if (this.q != null && !this.b) {
            this.b = true;
            this.p.LIZIZ();
            AsyncTaskManagerType asyncTaskManagerType = AsyncTaskManagerType.LIGHT_WEIGHT;
            C1267510iyo.LIZ(asyncTaskManagerType).LIZJ(this.r);
            C1267510iyo.LIZ(asyncTaskManagerType).LJ(this.r);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0jTj] */
    public C1286670jTi() {
        C1286820jTx c1286820jTx = C1287100jUP.LIZ;
        this.p = c1286820jTx;
        c1286820jTx.LIZIZ();
        c1286820jTx.LIZ.LIZ(LIZLLL());
        this.r = new AbstractRunnableC1267520iyp() { // from class: X.0jTj
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:122:0x043c  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x0482  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x048d  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0233 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0299 A[Catch: JSONException -> 0x03e5, TryCatch #1 {JSONException -> 0x03e5, blocks: (B:68:0x0245, B:70:0x0299, B:71:0x029e, B:73:0x02b1, B:74:0x02c2, B:76:0x02cf, B:77:0x02e3, B:79:0x02e6, B:81:0x02e9, B:82:0x02f8, B:84:0x02fe, B:86:0x0312, B:87:0x0342, B:89:0x0346, B:90:0x034f, B:92:0x0356, B:94:0x035c, B:96:0x0362, B:97:0x036b, B:99:0x0371, B:100:0x0395, B:102:0x039e, B:103:0x03a7, B:105:0x03b6, B:106:0x03bf, B:108:0x03ca, B:109:0x03cf, B:111:0x03e3, B:112:0x03e4, B:78:0x02e4), top: B:137:0x0245, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x02b1 A[Catch: JSONException -> 0x03e5, TryCatch #1 {JSONException -> 0x03e5, blocks: (B:68:0x0245, B:70:0x0299, B:71:0x029e, B:73:0x02b1, B:74:0x02c2, B:76:0x02cf, B:77:0x02e3, B:79:0x02e6, B:81:0x02e9, B:82:0x02f8, B:84:0x02fe, B:86:0x0312, B:87:0x0342, B:89:0x0346, B:90:0x034f, B:92:0x0356, B:94:0x035c, B:96:0x0362, B:97:0x036b, B:99:0x0371, B:100:0x0395, B:102:0x039e, B:103:0x03a7, B:105:0x03b6, B:106:0x03bf, B:108:0x03ca, B:109:0x03cf, B:111:0x03e3, B:112:0x03e4, B:78:0x02e4), top: B:137:0x0245, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:76:0x02cf A[Catch: JSONException -> 0x03e5, TryCatch #1 {JSONException -> 0x03e5, blocks: (B:68:0x0245, B:70:0x0299, B:71:0x029e, B:73:0x02b1, B:74:0x02c2, B:76:0x02cf, B:77:0x02e3, B:79:0x02e6, B:81:0x02e9, B:82:0x02f8, B:84:0x02fe, B:86:0x0312, B:87:0x0342, B:89:0x0346, B:90:0x034f, B:92:0x0356, B:94:0x035c, B:96:0x0362, B:97:0x036b, B:99:0x0371, B:100:0x0395, B:102:0x039e, B:103:0x03a7, B:105:0x03b6, B:106:0x03bf, B:108:0x03ca, B:109:0x03cf, B:111:0x03e3, B:112:0x03e4, B:78:0x02e4), top: B:137:0x0245, inners: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1173
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1286680jTj.run():void");
            }

            {
                super(0L, 600000L);
            }
        };
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LJII(final String str) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.q == null && C1284350jPy.LIZ()) {
                    Logger.d("APM-Traffic-Detail", "stopMetric config==null:");
                }
                Map<String, Pair<Long, Long>> map = this.b.e;
                if (map != null && map.containsKey(str)) {
                    long jLongValue = this.b.e.get(str).first.longValue();
                    long jLIZ = this.b.p.LIZ() - this.b.e.get(str).second.longValue();
                    long jLJI = this.b.p.LIZ.LJI() - this.b.f.get(str).second.longValue();
                    long jLJIIIIZZ = this.b.p.LIZ.LJIIIIZZ() - this.b.g.get(str).second.longValue();
                    this.b.e.remove(str);
                    this.b.f.remove(str);
                    this.b.g.remove(str);
                    if (jLIZ < 0) {
                        if (C1284350jPy.LIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("stopMetric metric(");
                            sb.append(str);
                            sb.append(") metricValue < 0:");
                            sb.append(jLIZ);
                            Logger.d("APM-Traffic-Detail", StringBuilderCache.release(sb));
                        }
                        C1287080jUN.LIZ.LJIILJJIL(str);
                        return;
                    }
                    Map<String, C405580FoX> mapLJIIL = C1287080jUN.LIZ.LJIIL(str);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("init_ts", jLongValue);
                        jSONObject.put("usage_ts", System.currentTimeMillis());
                        if (mapLJIIL != null && mapLJIIL.size() > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            try {
                                Iterator<Map.Entry<String, C405580FoX>> it = mapLJIIL.entrySet().iterator();
                                while (it.hasNext()) {
                                    JSONObject jSONObjectLIZ = it.next().getValue().LIZ();
                                    jSONObjectLIZ.put("traffic_category", str);
                                    jSONArray.put(jSONObjectLIZ);
                                }
                                jSONObject2.put("usage", jSONArray);
                                jSONObject.put("detail", jSONObject2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.collector.MainProcessCollector$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        C1287080jUN.LIZ.LJIILJJIL(str);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, jLIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("$");
                        sb2.append("wifi");
                        jSONObject3.put(StringBuilderCache.release(sb2), jLJI);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("$");
                        sb3.append("mobile");
                        jSONObject3.put(StringBuilderCache.release(sb3), jLJIIIIZZ);
                        PerfData perfData = new PerfData();
                        perfData.serviceName = "traffic";
                        perfData.extraValues = jSONObject3;
                        perfData.LJ = jSONObject;
                        C1284040jPT c1284040jPT = new C1284040jPT("performance_monitor", perfData.packLog());
                        if (this.b.q == null) {
                            this.b.c.LIZJ(c1284040jPT);
                            this.b.d.LIZJ(str);
                            if (C1284350jPy.LIZ()) {
                                Logger.d("APM-Traffic-Detail", "config==null:");
                                return;
                            }
                            return;
                        }
                        C1286670jTi.LIZJ(c1284040jPT, this.b.q.LIZ, str);
                        return;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.per1.tra6.collector.MainProcessCollector$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        MonitorCoreExceptionManager.getInstance().ensureNotReachHere(e2, "apm_error");
                        return;
                    }
                }
                if (C1284350jPy.LIZ()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("stopMetric metric(");
                    sb4.append(str);
                    sb4.append(") not found");
                    Logger.d("APM-Traffic-Detail", StringBuilderCache.release(sb4));
                }
            }
        });
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-Traffic-Detail", "onBackground()");
        }
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-Traffic-Detail", "stop()");
        }
        if (this.b) {
            this.b = false;
            C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.r);
        }
        this.p.LIZ.LIZ(true);
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-Traffic-Detail", "onFront()");
        }
        if (this.q != null) {
            LJIIIIZZ();
        }
        f3126t = "bg_ever_front";
        this.p.LIZ.LIZ(false);
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LIZIZ(C1286900jU5 c1286900jU5) {
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-Traffic-Detail", "updateConfig()");
        }
        this.q = c1286900jU5;
        if (!this.a) {
            if (C1284350jPy.LIZ()) {
                Logger.d("APM-Traffic-Detail", "updateConfig called while TrafficCollector not being initialized already.");
            }
            return;
        }
        if (c1286900jU5.LIZIZ) {
            C1286750jTq c1286750jTq = C1287080jUN.LIZ;
            c1286750jTq.start();
            c1286750jTq.LJIIJ(c1286900jU5.LJFF);
            c1286750jTq.LJIIIIZZ(c1286900jU5.LJI);
        }
        JSONObject jSONObject = c1286900jU5.LIZ;
        while (!this.c.LIZ()) {
            LIZJ(this.c.LIZIZ(), jSONObject, this.d.LIZIZ());
        }
        LJIIIIZZ();
    }

    public final void LJI(PerfData perfData) throws JSONException {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPerfLog[");
            sb.append(perfData.serviceName);
            sb.append("] = ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(perfData.packLog()));
            Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        String strLJ = C0HTA.LIZ().LJ();
        JSONObject jSONObject = perfData.LIZJ;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = ActivityLifeObserver.getInstance().getTopActivityClassName();
            }
            jSONObject.put(Scene.SCENE_SERVICE, strLJ);
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            jSONObject.put("is_main_process", ApmContext.isMainProcess());
            if (jSONObject.isNull("is_front")) {
                jSONObject.put("is_front", ActivityLifeObserver.getInstance().isForeground());
            }
            perfData.LIZJ = jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.per1.ba.CommonDataAssembly", "wrapPerfStatus", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1285770jSG.LIZ(perfData, TextUtils.equals(perfData.serviceName, "memory"));
        C1284700jQX.LJI().LIZIZ(perfData);
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LJIILL(final String str, final boolean z) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.q == null && C1284350jPy.LIZ()) {
                    Logger.d("APM-Traffic-Detail", "startMetric config==null:");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1286670jTi c1286670jTi = this.c;
                Map<String, Pair<Long, Long>> map = c1286670jTi.e;
                if (map == null) {
                    map = new HashMap<>();
                }
                c1286670jTi.e = map;
                this.c.e.put(str, new Pair<>(Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.c.p.LIZ())));
                C1286670jTi c1286670jTi2 = this.c;
                Map<String, Pair<Long, Long>> map2 = c1286670jTi2.f;
                if (map2 == null) {
                    map2 = new HashMap<>();
                }
                c1286670jTi2.f = map2;
                this.c.f.put(str, new Pair<>(Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.c.p.LIZ.LJI())));
                C1286670jTi c1286670jTi3 = this.c;
                Map<String, Pair<Long, Long>> map3 = c1286670jTi3.g;
                if (map3 == null) {
                    map3 = new HashMap<>();
                }
                c1286670jTi3.g = map3;
                this.c.g.put(str, new Pair<>(Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.c.p.LIZ.LJIIIIZZ())));
                if (z) {
                    C1287080jUN.LIZ.LJI(str);
                }
            }
        });
    }

    @Override // X.InterfaceC1287070jUM
    public final void LIZ(boolean z, boolean z2) throws JSONException {
        InterfaceC1283850jPA interfaceC1283850jPA;
        C1286900jU5 config;
        if (this.a) {
            return;
        }
        this.a = true;
        C1283360jON.LIZ(InterfaceC1283850jPA.class);
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-Traffic-Detail", "init()");
        }
        ActivityLifeObserver.getInstance().register(this);
        this.p.LIZIZ();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "traffic_monitor_info", 0);
        long j = sharedPreferences.getLong("init", -1L);
        long j2 = sharedPreferences.getLong("init_ts", 0L);
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initTraffic==");
            sb.append(j);
            Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        if (j > -1) {
            long j3 = sharedPreferences.getLong("usage", 0L);
            long j4 = sharedPreferences.getLong("usage_ts", 0L);
            long j5 = j3 - j;
            if (C1284350jPy.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("statsUsageTraffic==");
                sb2.append(j3);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("statsUsageTrafficTs==");
                sb3.append(j4);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("lastUsageTraffic==");
                sb4.append(j5);
                Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
            }
            if (j5 > 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("total_usage", j5);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("total_usage_duration", ((j4 - j2) / 1000) / 60);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("init_ts", j2);
                    jSONObject3.put("usage_ts", j4);
                    jSONObject3.put("biz_usage", sharedPreferences.getLong("biz_usage", 0L));
                    try {
                        jSONObject3.put("init", j);
                        try {
                            jSONObject3.put("usage", j3);
                            String string = sharedPreferences.getString("biz_json", "");
                            if (C1284350jPy.LIZ()) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("detailUsage==");
                                sb5.append(string);
                                Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb5));
                            }
                            if (!TextUtils.isEmpty(string)) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("usage", new JSONArray(string));
                                jSONObject3.put("detail", jSONObject4);
                            }
                            try {
                                String str = this.p.LIZIZ;
                                if (!TextUtils.isEmpty(str)) {
                                    jSONObject3.put("traffic_impl", str);
                                }
                                PerfData perfData = new PerfData();
                                perfData.serviceName = "traffic";
                                perfData.extraValues = jSONObject;
                                perfData.LIZJ = jSONObject2;
                                perfData.LJ = jSONObject3;
                                C1285410jRg.LIZ("APM-Traffic-Detail", "Init");
                                if (C1285410jRg.LIZIZ) {
                                    C1285410jRg.LIZ("APM-Traffic-Detail", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonUtils.deepCopy(perfData.packLog())));
                                }
                                LJI(perfData);
                            } catch (JSONException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.collector.MainProcessCollector", "in", "org/json/JSONException", ProfileManager.VERSION);
                                this.o = this.p.LIZ();
                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                editorEdit.putLong("init", this.o);
                                editorEdit.putLong("init_ts", System.currentTimeMillis());
                                editorEdit.putLong("usage", 0L);
                                editorEdit.apply();
                                interfaceC1283850jPA = (InterfaceC1283850jPA) C1283360jON.LIZ(InterfaceC1283850jPA.class);
                                if (interfaceC1283850jPA == null) {
                                } else {
                                    return;
                                }
                            }
                        } catch (JSONException e2) {
                            e = e2;
                        }
                    } catch (JSONException e3) {
                        e = e3;
                    }
                } catch (JSONException e4) {
                    e = e4;
                }
            }
        }
        this.o = this.p.LIZ();
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putLong("init", this.o);
        editorEdit2.putLong("init_ts", System.currentTimeMillis());
        editorEdit2.putLong("usage", 0L);
        editorEdit2.apply();
        interfaceC1283850jPA = (InterfaceC1283850jPA) C1283360jON.LIZ(InterfaceC1283850jPA.class);
        if (interfaceC1283850jPA == null && (config = interfaceC1283850jPA.getConfig()) != null) {
            LIZIZ(config);
        }
    }

    public static void LIZJ(C1284040jPT c1284040jPT, JSONObject jSONObject, String str) {
        boolean z;
        boolean zLIZ = C1285970jSa.LIZ("traffic");
        if (jSONObject.optInt(str, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZ || z) {
            boolean z2 = C1284060jPV.LIZ;
            if (c1284040jPT != null) {
                C1283930jPI.LIZ(c1284040jPT);
            }
        }
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSampled=");
            sb.append(zLIZ);
            sb.append(" + metricEnabled=");
            sb.append(z);
            Logger.d("Traffic", StringBuilderCache.release(sb));
        }
    }

    public final void LJ(long j, boolean z, boolean z2) {
        if (j > this.q.LIZJ) {
            C1285410jRg.LIZIZ("APM-TrafficInfo", String.format("periodTrafficBytes: %d, isWifi: %b, isFront: %b", Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
        if (C1284350jPy.LIZ()) {
            Logger.i("APM-TrafficInfo", String.format("periodTrafficBytes: %d, isWifi: %b, isFront: %b", Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
    }

    public final void LJFF(String str, Map map, JSONArray jSONArray) throws JSONException {
        if (map != null && map.size() != 0) {
            try {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectLIZIZ = ((C405580FoX) ((Map.Entry) it.next()).getValue()).LIZIZ(this.q.LJII);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObjectLIZIZ.put("traffic_category", str);
                    }
                    jSONArray.put(jSONObjectLIZIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.collector.MainProcessCollector", "mapToJSONArray", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
