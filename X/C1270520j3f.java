package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.IExposureService;
import com.bytedance.dataplatform.INetService;
import com.bytedance.dataplatform.ISerializationService;
import com.bytedance.dataplatform.Worker;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.CacheRepositoryLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270520j3f {
    public static boolean LJIIJ;
    public static Map<String, String> LJIIJJI = new ConcurrentHashMap();
    public final String LIZ;
    public final Context LIZIZ;
    public JSONObject LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final ISerializationService LJFF;
    public final INetService LJI;
    public final C1270540j3h LJII;
    public Future LJIIIIZZ;
    public final Map<String, Object> LJ = new ConcurrentHashMap();
    public final Map<String, Runnable> LJIIIZ = new ConcurrentHashMap();

    public final void LIZLLL() {
        try {
            StringBuilder sb = new StringBuilder(this.LIZ);
            if (!LJIIJJI.isEmpty()) {
                if (this.LIZ.indexOf(63) >= 0) {
                    sb.append("&");
                } else {
                    sb.append("?");
                }
                boolean z = true;
                for (Map.Entry<String, String> entry : LJIIJJI.entrySet()) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append("&");
                    }
                    sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                }
            }
            JSONObject jSONObject = new JSONObject(this.LJI.request(sb.toString()));
            if (!jSONObject.has("code") || !jSONObject.has("data") || jSONObject.optInt("code", -1) != 0) {
                return;
            }
            LJ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dataplatform.ExperimentCache", "requestExperimentValue", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final synchronized void LIZJ(Map<String, String> map) {
        Future future = this.LJIIIIZZ;
        if (future != null) {
            future.cancel(true);
        }
        if (map != null) {
            LJIIJJI.putAll(map);
        }
        this.LJIIIIZZ = Worker.scheduleWithFixedDelay(new Runnable() { // from class: X.0j3u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL();
            }
        }, 0L, 3600000L);
    }

    public final void LJFF(String str) {
        C1270540j3h c1270540j3h = this.LJII;
        c1270540j3h.getClass();
        if (TextUtils.isEmpty(str) || "0".equals(str)) {
            str = "";
        }
        if (!TextUtils.equals(c1270540j3h.LJI, str)) {
            c1270540j3h.LJI = str;
            Context context = c1270540j3h.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SP_EXPERIMENT_EXPOSURE_CACHE_");
            sb.append(c1270540j3h.LJI);
            c1270540j3h.LJ = C1259900imX.LIZJ(context, StringBuilderCache.release(sb));
            Worker.run(new RunnableC1270570j3k(c1270540j3h.LJI, c1270540j3h.LIZ, "SP_EXPERIMENT_CACHE", "ab_test_current_uid"));
            c1270540j3h.LIZLLL();
        }
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        Object objOpt;
        String string;
        long jOptLong;
        final JSONObject jSONObject3 = new JSONObject();
        final HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, next);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.dataplatform.ExperimentCache", "updateExperimentValue", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (LJIIJ) {
                objOpt = jSONObject2.opt("val");
                if (objOpt == null) {
                }
            } else {
                objOpt = jSONObject2.get("val");
            }
            jSONObject3.put(next, objOpt);
            if (!LJIIJ) {
                string = JSONObjectProtectorUtils.getString(jSONObject2, "vid");
            } else {
                string = jSONObject2.optString("vid", null);
            }
            if (!TextUtils.isEmpty(string)) {
                map.put(next, string);
                if (LJIIJ) {
                    jOptLong = jSONObject2.optLong("et", 0L);
                } else {
                    jOptLong = JSONObjectProtectorUtils.getLong(jSONObject2, "et");
                }
                if (jOptLong > 0) {
                    map2.put(string, Long.valueOf(jOptLong));
                }
            }
        }
        ((ConcurrentHashMap) this.LJ).clear();
        this.LIZJ = jSONObject3;
        final Context context = this.LIZIZ;
        if (C1258500ikH.LIZIZ) {
            CacheRepositoryLancet.run(new CacheRepositoryLancet.SaveJSONObjectRunnable(jSONObject3));
        }
        Worker.run(new Runnable() { // from class: X.0imY
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "SP_EXPERIMENT_CACHE";
            public final /* synthetic */ String c = "SP_EXPERIMENT_CACHE";

            @Override // java.lang.Runnable
            public final void run() {
                C1259900imX.LIZIZ(context, this.b).edit().putString(this.c, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)).apply();
            }
        });
        C1270540j3h c1270540j3h = this.LJII;
        c1270540j3h.LJIIIIZZ = map;
        final Context context2 = c1270540j3h.LIZ;
        Worker.run(new Runnable() { // from class: X.0imZ
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "SP_EXPERIMENT_EXPOSURE_CACHE";

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences.Editor editorEdit = C1259900imX.LIZIZ(context2, this.b).edit();
                editorEdit.clear().apply();
                for (String str : map.keySet()) {
                    editorEdit.putString(str, (String) map.get(str));
                }
                editorEdit.apply();
            }
        });
        c1270540j3h.LIZJ.retainAll(c1270540j3h.LJIIIIZZ.values());
        Worker.run(new RunnableC1270560j3j(c1270540j3h.LIZ, "SP_EXPERIMENT_EXPOSURE_CACHE", c1270540j3h.LIZJ));
        c1270540j3h.LIZLLL();
    }

    public final <T> T LIZ(final String str, final ClientDataSource<T> clientDataSource, boolean z) {
        ClientGroup<T>[] clientGroupArr;
        final int iNextInt;
        if (clientDataSource == null || TextUtils.isEmpty(clientDataSource.LIZ) || (clientGroupArr = clientDataSource.LIZJ) == null || clientGroupArr.length == 0) {
            return null;
        }
        final String str2 = clientDataSource.LIZ;
        synchronized (this) {
            if (((ConcurrentHashMap) this.LIZLLL).containsKey(str2)) {
                iNextInt = ((Integer) ((ConcurrentHashMap) this.LIZLLL).get(str2)).intValue();
            } else {
                iNextInt = new Random().nextInt(1000);
                ((ConcurrentHashMap) this.LIZLLL).put(str2, Integer.valueOf(iNextInt));
                final Context context = this.LIZIZ;
                Worker.run(new Runnable() { // from class: X.0j3i
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "CLIENT_EXPERIMENT_CACHE_TAG";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1259900imX.LIZIZ(context, this.b).edit().putInt(str2, iNextInt).apply();
                    }
                });
            }
        }
        int i = (int) (clientDataSource.LIZIZ * 1000.0d);
        if (iNextInt < i) {
            return null;
        }
        for (ClientGroup<T> clientGroup : clientDataSource.LIZJ) {
            if (clientGroup != null && iNextInt < (i = (int) (i + (clientGroup.LIZIZ * 1000.0d)))) {
                RunnableC1270610j3o runnableC1270610j3o = new RunnableC1270610j3o(this, str, clientDataSource, clientGroup);
                if (z) {
                    runnableC1270610j3o.run();
                } else {
                    ((ConcurrentHashMap) this.LJIIIZ).put(str, runnableC1270610j3o);
                }
                return clientGroup.LIZJ;
            }
        }
        Worker.run(new Runnable() { // from class: X.0j3r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LJII.LIZIZ(str, clientDataSource, null);
            }
        });
        return null;
    }

    public final Object LIZIZ(final String str, Type type, boolean z, final boolean z2) {
        Object objValueOf = null;
        if (type != Boolean.class && type != Boolean.TYPE) {
            if (type != Integer.class && type != Short.class && type != Integer.TYPE && type != Short.TYPE) {
                if (type != Float.class && type != Float.TYPE) {
                    if (type != Long.class && type != Long.TYPE) {
                        if (type != Double.class && type != Double.TYPE) {
                            if (type == String.class) {
                                objValueOf = this.LIZJ.optString(str, null);
                            } else {
                                try {
                                    if (((ConcurrentHashMap) this.LJ).containsKey(str) && ((ConcurrentHashMap) this.LJ).get(str).getClass() == type) {
                                        objValueOf = ((ConcurrentHashMap) this.LJ).get(str);
                                    } else {
                                        Object object = this.LJFF.parseObject(this.LIZJ.optString(str, ""), type);
                                        if (object == null) {
                                            ((ConcurrentHashMap) this.LJ).remove(str);
                                        } else {
                                            ((ConcurrentHashMap) this.LJ).put(str, object);
                                            objValueOf = object;
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.dataplatform.ExperimentCache", "gob", "java/lang/Exception", ProfileManager.VERSION);
                                    ((ConcurrentHashMap) this.LJ).remove(str);
                                }
                            }
                        } else if (this.LIZJ.has(str)) {
                            objValueOf = Double.valueOf(this.LIZJ.optDouble(str));
                        }
                    } else if (this.LIZJ.has(str)) {
                        objValueOf = Long.valueOf(this.LIZJ.optLong(str));
                    }
                } else if (this.LIZJ.has(str)) {
                    objValueOf = Float.valueOf((float) this.LIZJ.optDouble(str));
                }
            } else if (this.LIZJ.has(str)) {
                objValueOf = Integer.valueOf(this.LIZJ.optInt(str));
            }
        } else if (this.LIZJ.has(str)) {
            objValueOf = Boolean.valueOf(this.LIZJ.optBoolean(str));
        }
        Runnable runnable = new Runnable() { // from class: X.0j3g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1270540j3h c1270540j3h = this.c.LJII;
                String str2 = str;
                boolean z3 = z2;
                if (c1270540j3h.LJIIIIZZ.containsKey(str2)) {
                    if (z3 && TextUtils.isEmpty(c1270540j3h.LJI)) {
                        return;
                    }
                    String str3 = c1270540j3h.LJIIIIZZ.get(str2);
                    if (TextUtils.isEmpty(str3)) {
                        return;
                    }
                    if (!((ConcurrentSkipListSet) c1270540j3h.LIZJ).contains(str3) && !((ConcurrentSkipListSet) c1270540j3h.LJ).contains(str3)) {
                        if (z3) {
                            ((ConcurrentSkipListSet) c1270540j3h.LJ).add(str3);
                            Context context = c1270540j3h.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SP_EXPERIMENT_EXPOSURE_CACHE_");
                            sb.append(c1270540j3h.LJI);
                            Worker.run(new RunnableC1270560j3j(context, StringBuilderCache.release(sb), c1270540j3h.LJ));
                        } else {
                            ((ConcurrentSkipListSet) c1270540j3h.LIZJ).add(str3);
                            Worker.run(new RunnableC1270560j3j(c1270540j3h.LIZ, "SP_EXPERIMENT_EXPOSURE_CACHE", c1270540j3h.LIZJ));
                        }
                        c1270540j3h.LIZLLL();
                    }
                    IExposureService iExposureService = c1270540j3h.LIZIZ;
                    if (iExposureService == null || str2 == null || str3 == null) {
                        return;
                    }
                    iExposureService.LIZIZ(str2, str3, c1270540j3h.LJII);
                }
            }
        };
        if (z) {
            runnable.run();
            return objValueOf;
        }
        ((ConcurrentHashMap) this.LJIIIZ).put(str, runnable);
        return objValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1270520j3f(android.app.Application r7, java.lang.String r8, boolean r9, com.bytedance.dataplatform.ISerializationService r10, com.bytedance.dataplatform.IExposureService r11, com.bytedance.dataplatform.INetService r12, java.util.Map<java.lang.String, java.lang.String> r13, java.util.Set<java.lang.String> r14) {
        /*
            r6 = this;
            r6.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r6.LJ = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r6.LJIIIZ = r0
            r6.LIZ = r8
            X.C1270520j3f.LJIIJJI = r13
            r6.LIZIZ = r7
            java.lang.String r2 = "SP_EXPERIMENT_CACHE"
            boolean r0 = X.C1258500ikH.LIZIZ
            if (r0 == 0) goto L88
            r4 = 1
            r3 = 0
            com.bytedance.keva.Keva r5 = X.C1258500ikH.LIZLLL
            if (r5 != 0) goto L2b
            java.lang.String r0 = "pson_opt_keva_repo"
            com.bytedance.keva.Keva r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(r0, r4)
            X.C1258500ikH.LIZLLL = r5
        L2b:
            byte[] r1 = X.C1258500ikH.LIZ
            java.lang.String r0 = "SP_EXPERIMENT_CACHE_COPY"
            byte[] r0 = r5.getBytesJustDisk(r0, r1)
            if (r0 == r1) goto L39
            org.json.JSONObject r3 = X.C284700Az3.LIZ(r0)
        L39:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getJSONObject "
            r1.append(r0)
            if (r3 == 0) goto L45
            r4 = 0
        L45:
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r3 == 0) goto L88
        L4d:
            r6.LIZJ = r3
            android.content.Context r1 = r6.LIZIZ
            java.lang.String r0 = "CLIENT_EXPERIMENT_CACHE_TAG"
            android.content.SharedPreferences r0 = X.C1259900imX.LIZIZ(r1, r0)
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            java.util.Map r0 = r0.getAll()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L68:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto L68
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L68
        L88:
            android.content.SharedPreferences r1 = X.C1259900imX.LIZIZ(r7, r2)     // Catch: org.json.JSONException -> L98
            java.lang.String r0 = ""
            java.lang.String r0 = r1.getString(r2, r0)     // Catch: org.json.JSONException -> L98
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L98
            r3.<init>(r0)     // Catch: org.json.JSONException -> L98
            goto L4d
        L98:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.dataplatform.cac2"
            java.lang.String r0 = "com_bytedance_dataplatform_CacheRepository__getJSONObject$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            goto L4d
        Laa:
            r6.LIZLLL = r4
            X.0j3h r0 = new X.0j3h
            r0.<init>(r7, r11, r14)
            r6.LJII = r0
            r6.LJFF = r10
            r6.LJI = r12
            if (r9 == 0) goto Lc9
            X.0j3t r4 = new X.0j3t
            r4.<init>()
            r2 = 2000(0x7d0, double:9.88E-321)
            r0 = 3600000(0x36ee80, double:1.7786363E-317)
            java.util.concurrent.Future r0 = com.bytedance.dataplatform.Worker.scheduleWithFixedDelay(r4, r2, r0)
            r6.LJIIIIZZ = r0
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1270520j3f.<init>(android.app.Application, java.lang.String, boolean, com.bytedance.dataplatform.ISerializationService, com.bytedance.dataplatform.IExposureService, com.bytedance.dataplatform.INetService, java.util.Map, java.util.Set):void");
    }
}
