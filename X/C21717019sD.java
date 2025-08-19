package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21717019sD {
    public final C21716319s6 LIZ;
    public Context LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public int LJFF;
    public TTVNetClient LJI;

    public static C21717019sD LJFF() {
        return C0IN3.LIZ;
    }

    public final void LJI() {
        final C21716319s6 c21716319s6;
        if (this.LJFF != 0 && this.LIZIZ != null && (c21716319s6 = this.LIZ) != null) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.19s7
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "all";

                /* JADX WARN: Removed duplicated region for block: B:17:0x006a A[Catch: all -> 0x00de, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x000f, B:14:0x0057, B:13:0x0049, B:15:0x0066, B:17:0x006a, B:19:0x006e, B:20:0x007d, B:22:0x0085, B:31:0x00d9, B:23:0x0097, B:25:0x00c2, B:30:0x00d2, B:27:0x00c8, B:29:0x00cc, B:7:0x0022, B:11:0x0045), top: B:39:0x0005, inners: #0 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r11 = this;
                        X.19s6 r5 = r2
                        java.lang.String r6 = r11.a
                        monitor-enter(r5)
                        long r1 = r5.LJI     // Catch: java.lang.Throwable -> Lde
                        r9 = 1
                        int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                        r7 = 0
                        r8 = 1
                        if (r0 >= 0) goto L66
                        java.util.HashMap<java.lang.String, X.19s5> r1 = r5.LJ     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "common"
                        java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> Lde
                        X.19s5 r2 = (X.C21716219s5) r2     // Catch: java.lang.Throwable -> Lde
                        android.content.Context r0 = r5.LIZJ     // Catch: java.lang.Throwable -> Lde
                        android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> Lde
                        r2.LJI(r0)     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "fetch_interval"
                        int r0 = r2.LIZ(r0, r7)     // Catch: java.lang.Throwable -> L48
                        r5.LJII = r0     // Catch: java.lang.Throwable -> L48
                        java.lang.String r0 = "config_version"
                        long r0 = r2.LIZJ(r0)     // Catch: java.lang.Throwable -> L48
                        r5.LJIIIIZZ = r0     // Catch: java.lang.Throwable -> L48
                        java.lang.String r0 = "local_cache_expire"
                        long r0 = r2.LIZJ(r0)     // Catch: java.lang.Throwable -> L48
                        r5.LJI = r0     // Catch: java.lang.Throwable -> L48
                        java.lang.String r0 = "use_local_cache"
                        int r0 = r2.LIZ(r0, r8)     // Catch: java.lang.Throwable -> L48
                        if (r0 <= 0) goto L44
                        r0 = 1
                        goto L45
                    L44:
                        r0 = 0
                    L45:
                        r5.LJFF = r0     // Catch: java.lang.Throwable -> L48
                        goto L57
                    L48:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.vodsetting.SettingsManager"
                        java.lang.String r2 = "_loadLocalSettings"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lde
                        r4.toString()     // Catch: java.lang.Throwable -> Lde
                    L57:
                        java.lang.String r0 = "vod"
                        r5.LIZ(r0)     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "mdl"
                        r5.LIZ(r0)     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "upload"
                        r5.LIZ(r0)     // Catch: java.lang.Throwable -> Lde
                    L66:
                        X.19sF r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> Lde
                        if (r0 == 0) goto L97
                        int r2 = r5.LJII     // Catch: java.lang.Throwable -> Lde
                        if (r2 >= r8) goto L7d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "set fetch interval fail. interval = "
                        r1.append(r0)     // Catch: java.lang.Throwable -> Lde
                        r1.append(r2)     // Catch: java.lang.Throwable -> Lde
                        com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lde
                    L7d:
                        X.19sF r3 = r5.LIZLLL     // Catch: java.lang.Throwable -> Lde
                        long r0 = r5.LJIIIIZZ     // Catch: java.lang.Throwable -> Lde
                        int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                        if (r2 >= 0) goto Ld9
                        r3.getClass()     // Catch: java.lang.Throwable -> Lde
                        java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r2 = "set config version fail. version = "
                        r3.append(r2)     // Catch: java.lang.Throwable -> Lde
                        r3.append(r0)     // Catch: java.lang.Throwable -> Lde
                        com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Throwable -> Lde
                    L97:
                        long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lde
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = "use cache: "
                        r2.append(r0)     // Catch: java.lang.Throwable -> Lde
                        boolean r0 = r5.LJFF     // Catch: java.lang.Throwable -> Lde
                        r2.append(r0)     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = ", expire = "
                        r2.append(r0)     // Catch: java.lang.Throwable -> Lde
                        long r0 = r5.LJI     // Catch: java.lang.Throwable -> Lde
                        r2.append(r0)     // Catch: java.lang.Throwable -> Lde
                        java.lang.String r0 = ", curTimeMs = "
                        r2.append(r0)     // Catch: java.lang.Throwable -> Lde
                        r2.append(r3)     // Catch: java.lang.Throwable -> Lde
                        com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> Lde
                        boolean r0 = r5.LJFF     // Catch: java.lang.Throwable -> Lde
                        if (r0 == 0) goto Lc8
                        long r1 = r5.LJI     // Catch: java.lang.Throwable -> Lde
                        int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                        if (r0 > 0) goto Ld2
                    Lc8:
                        X.19sF r1 = r5.LIZLLL     // Catch: java.lang.Throwable -> Lde
                        if (r1 == 0) goto Ld2
                        r1.LIZLLL = r7     // Catch: java.lang.Throwable -> Lde
                        r0 = 0
                        r1.LIZIZ(r6, r0)     // Catch: java.lang.Throwable -> Lde
                    Ld2:
                        int r0 = r5.LJII     // Catch: java.lang.Throwable -> Lde
                        long r0 = (long) r0     // Catch: java.lang.Throwable -> Lde
                        r5.LIZJ(r0)     // Catch: java.lang.Throwable -> Lde
                        goto Ldc
                    Ld9:
                        r3.LIZJ = r0     // Catch: java.lang.Throwable -> Lde
                        goto L97
                    Ldc:
                        monitor-exit(r5)
                        return
                    Lde:
                        r0 = move-exception
                        monitor-exit(r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21716419s7.run():void");
                }
            }));
        }
    }

    public C21717019sD() {
        C21716319s6 c21716319s6;
        synchronized (C21716319s6.class) {
            if (C21716319s6.LJIIJJI == null) {
                C21716319s6.LJIIJJI = new C21716319s6();
            }
            c21716319s6 = C21716319s6.LJIIJJI;
        }
        this.LIZ = c21716319s6;
        final C21716319s6 c21716319s6LJ = C21716319s6.LJ();
        InterfaceC469780INp interfaceC469780INp = new InterfaceC469780INp(c21716319s6LJ) { // from class: X.0INo
            public final WeakReference<C21716319s6> LIZ;

            {
                this.LIZ = new WeakReference<>(c21716319s6LJ);
            }

            @Override // X.InterfaceC469780INp
            public final void LIZ(String str) {
                JSONObject jSONObjectLIZIZ;
                JSONObject jSONObjectOptJSONObject;
                if (this.LIZ.get() != null && (jSONObjectLIZIZ = C0IN3.LIZ.LIZ.LJ.get(str).LIZIZ()) != null) {
                    C0IOV.LIZ.LJIIIZ().setSettingsInfo(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
                    C469750INm c469750INm = C469760INn.LIZ;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
                    if (!TextUtils.isEmpty(str) && str.equals("vod")) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.d("PortraitEngine", O.C("updateLabelBySettings key: ", str, "value: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        }
                        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                            try {
                                JSONObject jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                if (jSONObject.has("portrait_engine") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("portrait_engine")) != null) {
                                    if (jSONObjectOptJSONObject.has("clinet_quality_speed")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("clinet_quality_speed")), "clinet_quality_speed");
                                    }
                                    if (jSONObjectOptJSONObject.has("clinet_quality_stability")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("clinet_quality_stability")), "clinet_quality_stability");
                                    }
                                    if (jSONObjectOptJSONObject.has("rebuf_label")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("rebuf_label")), "rebuf_label");
                                    }
                                    if (jSONObjectOptJSONObject.has("ff_label")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("ff_label")), "ff_label");
                                    }
                                    if (jSONObjectOptJSONObject.has("seek_label")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("seek_label")), "seek_label");
                                    }
                                    if (jSONObjectOptJSONObject.has("watch_duration")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("watch_duration")), "watch_duration");
                                    }
                                    if (jSONObjectOptJSONObject.has("first_frame")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("first_frame")), "first_frame");
                                    }
                                    if (jSONObjectOptJSONObject.has("rebuffering")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("rebuffering")), "rebuffering");
                                    }
                                    if (jSONObjectOptJSONObject.has("user_enter_full_screen")) {
                                        c469750INm.LIZIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("user_enter_full_screen")), "user_enter_full_screen");
                                    }
                                    if (jSONObjectOptJSONObject.has("scene_count_per_100vv")) {
                                        c469750INm.LIZIZ(Double.valueOf(jSONObjectOptJSONObject.optDouble("scene_count_per_100vv")), "scene_count_per_100vv");
                                    }
                                    if (jSONObjectOptJSONObject.has("user_quality_sensitivity")) {
                                        c469750INm.LIZIZ(Double.valueOf(jSONObjectOptJSONObject.optDouble("user_quality_sensitivity")), "user_quality_sensitivity");
                                    }
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.por.por10", "ulabbset1", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    if (!str.equals("vod")) {
                        str.equals("mdl");
                    }
                }
            }
        };
        c21716319s6.LIZ.writeLock().lock();
        c21716319s6.LIZIZ.add(interfaceC469780INp);
        c21716319s6.LIZ.writeLock().unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[PHI: r2
      0x0057: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:8:0x0029, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            r6 = this;
            int r0 = r6.LJFF
            java.lang.String r3 = ""
            if (r0 != 0) goto L7
            return r3
        L7:
            X.19s6 r0 = r6.LIZ
            java.util.HashMap<java.lang.String, X.19s5> r1 = r0.LJ
            java.lang.String r0 = "vod"
            java.lang.Object r5 = r1.get(r0)
            X.19s5 r5 = (X.C21716219s5) r5
            r5.getClass()
            java.lang.String r4 = "vs_impression_id"
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L7c
            android.content.Context r0 = r5.LIZJ
            r5.LJI(r0)
            int r0 = r5.LJ
            r0 = r0 & 1
            r2 = 0
            r1 = 0
            if (r0 <= 0) goto L57
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.LIZ
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            org.json.JSONObject r0 = r5.LIZIZ
            if (r0 == 0) goto L4a
            boolean r0 = r0.isNull(r4)
            if (r0 != 0) goto L4a
            org.json.JSONObject r0 = r5.LIZIZ
            java.lang.String r2 = r0.optString(r4)
            org.json.JSONObject r0 = r5.LIZIZ
            int r1 = r0.length()
        L4a:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.LIZ
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            if (r1 != 0) goto L7d
            if (r2 != 0) goto L7d
        L57:
            int r0 = r5.LJ
            r0 = r0 & 2
            if (r0 <= 0) goto L7d
            android.content.SharedPreferences r0 = r5.LJFF
            if (r0 == 0) goto L7d
            java.lang.String r3 = r0.getString(r4, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get string from SP, key = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", retValue = "
            r1.append(r0)
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L7c:
            return r3
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21717019sD.LJ():java.lang.String");
    }

    public final void LIZIZ() {
        if (!TextUtils.isEmpty(C21717719sK.LJFF)) {
            if (C21717719sK.LJFF.equals("cn-north-1")) {
                C970610bFw.LIZLLL = "cn-north-1";
            } else if (C21717719sK.LJFF.equals("singapore")) {
                C970610bFw.LIZLLL = "ap-singapore-1";
            } else {
                C970610bFw.LIZLLL = C21717719sK.LJFF;
            }
        }
        HashMap map = new HashMap();
        map.put("aid", Integer.valueOf(C21717719sK.LIZ));
        map.put("app_name", C21717719sK.LIZIZ);
        String str = C21717719sK.LJ;
        if (str == null) {
            str = "";
        }
        map.put("device_id", str);
        map.put("app_channel", C21717719sK.LIZJ);
        map.put(Constants.EXTRA_KEY_APP_VERSION, C21717719sK.LIZLLL);
        C970610bFw.LJ = map;
        HashMap map2 = new HashMap();
        map2.put("sdk_version", "1.10.174.1");
        if (this.LIZJ == null) {
            this.LIZJ = TTPlayerConfiger.getValue(14, "");
        }
        map2.put("player_version", this.LIZJ);
        if (this.LIZLLL == null) {
            int i = DataLoaderHelper.LJJLIL;
            this.LIZLLL = C0IQ1.LIZ.LJJJJL(6);
        }
        map2.put("mdl_version", this.LIZLLL);
        map2.put("settings_version", "2.1.1");
        C970610bFw.LJFF = map2;
    }

    public final void LJIIIIZZ(int i) {
        this.LJFF = i;
        if (C970610bFw.LIZLLL != null) {
            LIZIZ();
            LJI();
        }
    }

    public final JSONObject LIZLLL(String str) {
        JSONObject jSONObjectOptJSONObject;
        SharedPreferences sharedPreferences;
        if (this.LJFF == 0) {
            return null;
        }
        C21716219s5 c21716219s5 = this.LIZ.LJ.get("vod");
        c21716219s5.getClass();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        c21716219s5.LJI(c21716219s5.LIZJ);
        if ((c21716219s5.LJ & 1) > 0) {
            c21716219s5.LIZ.readLock().lock();
            JSONObject jSONObject = c21716219s5.LIZIZ;
            if (jSONObject != null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            } else {
                jSONObjectOptJSONObject = null;
            }
            c21716219s5.LIZ.readLock().unlock();
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject == null) {
            try {
                if ((c21716219s5.LJ & 2) > 0 && (sharedPreferences = c21716219s5.LJFF) != null) {
                    String string = sharedPreferences.getString(str, "");
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject2 = new JSONObject(string);
                        jSONObject2.toString();
                        return jSONObject2;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "gjob", "org/json/JSONException", ProfileManager.VERSION);
                e.toString();
                return null;
            }
        }
        return jSONObjectOptJSONObject;
    }

    public final void LJII(Context context) {
        this.LIZIZ = context;
        if (this.LIZ != null) {
            C21716319s6 c21716319s6 = this.LIZ;
            if (c21716319s6.LIZJ == null) {
                c21716319s6.LIZJ = context;
                Iterator<C21716219s5> it = c21716319s6.LJ.values().iterator();
                while (it.hasNext()) {
                    it.next().LIZJ = context;
                }
                context.getApplicationContext();
                c21716319s6.LIZLLL = new C21717219sF(new C21716519s8(c21716319s6, c21716319s6));
            }
            C21716319s6 c21716319s62 = this.LIZ;
            boolean z = this.LJ;
            C21717219sF c21717219sF = c21716319s62.LIZLLL;
            c21717219sF.LIZIZ = z;
            c21717219sF.LJFF = new C21717119sE(this);
        }
    }

    public final int LIZJ(int i, String str) {
        if (this.LJFF == 0) {
            return i;
        }
        return this.LIZ.LJ.get("vod").LIZ(str, i);
    }

    public static String LIZ(String str, Map map) {
        if (str != null) {
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (Map.Entry entry : map2.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                return builderBuildUpon.build().toString();
            }
            return str;
        }
        return str;
    }
}
