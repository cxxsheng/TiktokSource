package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21665019jp {
    public static final List<String> LJIJJLI = Collections.singletonList("ConfigManager");
    public final Context LIZ;
    public final C21658919iq LIZIZ;
    public final SharedPreferences LIZJ;
    public final SharedPreferences LIZLLL;
    public final SharedPreferences LJ;
    public volatile String LJFF;
    public volatile JSONObject LJI;
    public volatile HashSet<String> LJIIIZ;
    public long LJIIJ;
    public volatile C21667219kB LJIIJJI;
    public final C21663919je LJIIL;
    public final C21664919jo LJIILIIL;
    public volatile C21663419jZ LJIILJJIL;
    public C21664819jn LJIILL;
    public volatile String LJIILLIIL;
    public volatile String LJIIZILJ;
    public volatile boolean LJIJ = true;
    public final Map<String, List<String>> LJIJI = new ConcurrentHashMap();
    public List<String> LJIJJ = null;
    public final HashSet<String> LJII = new HashSet<>();
    public final HashSet<String> LJIIIIZZ = new HashSet<>();

    public final long LIZIZ() {
        long j = this.LJIIJ;
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && j <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return j;
        }
        return this.LJ.getLong("batch_event_interval", 60000L);
    }

    public final String LIZJ() {
        String string;
        String str = this.LJFF;
        if (TextUtils.isEmpty(str)) {
            synchronized (this) {
                string = this.LIZJ.getString("external_ab_version", "");
                this.LJFF = string;
            }
            return string;
        }
        return str;
    }

    public final JSONObject LIZLLL() {
        String string = this.LJ.getString("log_back", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.man.ConfigManager", "getLogback", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJIILIIL.LJJLIL.LJIILLIIL(null, "json parse to logback failed", th, new Object[0]);
            return null;
        }
    }

    public final String LIZ() {
        String string = this.LIZIZ.LIZJ;
        if (TextUtils.isEmpty(string)) {
            string = this.LIZIZ.LJIILIIL;
        }
        if (TextUtils.isEmpty(string)) {
            try {
                Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(this.LIZ.getPackageManager(), this.LIZ.getPackageName(), 128).metaData;
                if (!TextUtils.isEmpty("UMENG_CHANNEL")) {
                    string = bundle.getString("UMENG_CHANNEL");
                    return string;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.man.ConfigManager", "gcha2", "java/lang/Throwable", ProfileManager.VERSION);
                this.LJIILIIL.LJJLIL.LJIILLIIL(LJIJJLI, "getChannel failed", th, new Object[0]);
            }
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        X.C12ZC.LIZ = r1.processName;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ() throws java.io.IOException {
        /*
            r13 = this;
            X.19iq r4 = r13.LIZIZ
            int r0 = r4.LJIIIIZZ
            r12 = 0
            r3 = 1
            if (r0 != 0) goto Lbf
            android.content.Context r2 = r13.LIZ
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "c.b.app1.uti.Utils"
            java.lang.String r1 = X.C12ZC.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto Lb2
            int r8 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L41
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r2.getSystemService(r0)     // Catch: java.lang.Exception -> L41
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Exception -> L41
            java.util.List r0 = X.C12ZC.LIZLLL(r0)     // Catch: java.lang.Exception -> L41
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L41
        L2c:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L41
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Exception -> L41
            int r0 = r1.pid     // Catch: java.lang.Exception -> L41
            if (r0 != r8) goto L2c
            java.lang.String r0 = r1.processName     // Catch: java.lang.Exception -> L41
            X.C12ZC.LIZ = r0     // Catch: java.lang.Exception -> L41
            goto L4a
        L41:
            r1 = move-exception
            java.lang.String r0 = "getProcessName"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L4a:
            java.lang.String r2 = "getProcessNameFromProc"
            r11 = 0
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L8e
            java.io.InputStreamReader r10 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8e
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L8e
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "/cmdline"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8e
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "iso-8859-1"
            r10.<init>(r9, r0)     // Catch: java.lang.Throwable -> L8e
            r8.<init>(r10)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8c
            r1.<init>()     // Catch: java.lang.Throwable -> L8c
        L7c:
            int r0 = r8.read()     // Catch: java.lang.Throwable -> L8c
            if (r0 <= 0) goto L87
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L8c
            r1.append(r0)     // Catch: java.lang.Throwable -> L8c
            goto L7c
        L87:
            java.lang.String r11 = r1.toString()     // Catch: java.lang.Throwable -> L8c
            goto L97
        L8c:
            r1 = move-exception
            goto L90
        L8e:
            r1 = move-exception
            r8 = r11
        L90:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r7)
            if (r8 == 0) goto L9f
        L97:
            r8.close()     // Catch: java.lang.Exception -> L9b
            goto L9f
        L9b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r2, r6, r7)
        L9f:
            X.C12ZC.LIZ = r11
            X.19kN r2 = X.C21668519kO.LJIJJ()
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = X.C12ZC.LIZ
            r1[r12] = r0
            java.lang.String r0 = "getProcessName: {}"
            r2.LJ(r0, r1)
            java.lang.String r1 = X.C12ZC.LIZ
        Lb2:
            java.lang.String r0 = ":"
            boolean r0 = r1.contains(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc7
            r0 = 1
        Lbd:
            r4.LJIIIIZZ = r0
        Lbf:
            X.19iq r0 = r13.LIZIZ
            int r0 = r0.LJIIIIZZ
            if (r0 != r3) goto Lc6
            r12 = 1
        Lc6:
            return r12
        Lc7:
            r0 = 2
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21665019jp.LJ():boolean");
    }

    public final HashSet<String> LJFF(JSONArray jSONArray) {
        HashSet<String> hashSet = new HashSet<>();
        if (jSONArray == null) {
            try {
                jSONArray = new JSONArray(this.LJ.getString("real_time_events", "[]"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.man.ConfigManager", "parseRealTimeEvents", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        return hashSet;
    }

    public final void LJI(C21663419jZ c21663419jZ) {
        C21664819jn c21664819jn;
        if (c21663419jZ != null && c21663419jZ.equals(this.LJIILJJIL)) {
            return;
        }
        this.LJIILJJIL = c21663419jZ;
        if (this.LJIILJJIL != null && (c21664819jn = this.LJIILL) != null && c21664819jn.i != null) {
            c21664819jn.i.sendEmptyMessage(17);
        }
        if (this.LJIILJJIL != null && !C21667519kE.LIZIZ()) {
            C21667519kE.LIZJ("forward_config", new C0H2H() { // from class: X.19ja
                @Override // X.C0H2H
                public final Object fetch() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("appId", this.LIZ.LJIILIIL.LJIIIIZZ);
                        jSONObject.put("config", this.LIZ.LJIILJJIL.LIZ());
                        return jSONObject;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.man.ConfigManager$2", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final X.C21667219kB r9) {
        /*
            r8 = this;
            android.content.SharedPreferences r1 = r8.LJ
            java.lang.String r0 = "ignore_event_priority"
            r7 = 0
            boolean r0 = r1.getBoolean(r0, r7)
            if (r0 == 0) goto Lc
            return
        Lc:
            if (r9 == 0) goto L62
            X.19kB r3 = r8.LJIIJJI
            if (r3 == 0) goto L62
            int r1 = r3.LIZIZ
            int r0 = r9.LIZIZ
            if (r1 != r0) goto L62
            java.util.Map<java.lang.Integer, X.19kh> r2 = r9.LIZLLL
            java.util.Map<java.lang.Integer, X.19kh> r6 = r3.LIZLLL
            if (r2 == 0) goto L62
            if (r6 == 0) goto L62
            int r1 = r2.size()
            int r0 = r6.size()
            if (r1 != r0) goto L62
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r5 = r0.iterator()
        L32:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r1 = r0.getValue()
            X.19kh r1 = (X.C21670419kh) r1
            if (r2 == 0) goto L62
            if (r1 == 0) goto L62
            boolean r0 = r6.containsKey(r2)
            if (r0 == 0) goto L62
            java.lang.Object r0 = r6.get(r2)
            X.19kh r0 = (X.C21670419kh) r0
            if (r0 == 0) goto L62
            long r3 = r1.LIZLLL
            long r1 = r0.LIZLLL
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L32
        L62:
            r7 = 1
        L63:
            r8.LJIIJJI = r9
            if (r7 == 0) goto L76
            X.19jn r1 = r8.LJIILL
            if (r1 == 0) goto L76
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r1.i
            if (r0 == 0) goto L76
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r1.i
            r0 = 17
            r1.sendEmptyMessage(r0)
        L76:
            boolean r0 = X.C21667519kE.LIZIZ()
            if (r0 != 0) goto L88
            if (r9 == 0) goto L88
            X.19kZ r1 = new X.19kZ
            r1.<init>()
            java.lang.String r0 = "priority_config"
            X.C21667519kE.LIZJ(r0, r1)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21665019jp.LJII(X.19kB):void");
    }

    public final void LJIIJ(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectLIZLLL = LIZLLL();
        if (jSONObjectLIZLLL != null) {
            C0WNT.LIZIZ(jSONObject, jSONObjectLIZLLL);
            jSONObject = jSONObjectLIZLLL;
        }
        if (editor != null) {
            editor.putString("log_back", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            this.LJ.edit().putString("log_back", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        }
    }

    public final void LJIIIIZZ(SharedPreferences.Editor editor, JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            this.LJIJJ = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.LJIJJ.add(strOptString);
                }
            }
            C21664819jn c21664819jn = this.LJIILL;
            if (c21664819jn != null) {
                C21661419jF c21661419jF = c21664819jn.h;
                c21661419jF.LJII(c21661419jF.LJ);
            }
            if (editor != null) {
                editor.putString("header_custom_allow", jSONArray.toString());
                return;
            }
            return;
        }
        this.LJIJJ = null;
        if (editor != null) {
            editor.remove("header_custom_allow");
        }
    }

    public final void LJIIIZ(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        if (!this.LJIJI.isEmpty()) {
            this.LJIJI.clear();
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null && jSONArrayOptJSONArray.length() != 0) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            hashSet.add(strOptString);
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        this.LJIJI.put(next, new ArrayList(hashSet));
                    }
                }
            }
        }
        if (editor != null) {
            if (this.LJIJI.isEmpty()) {
                editor.remove("params_block");
            } else {
                editor.putString("params_block", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }

    public C21665019jp(C21664919jo c21664919jo, Context context, C21658919iq c21658919iq) {
        C21667219kB c21667219kB;
        C21663419jZ c21663419jZ = null;
        this.LJIILIIL = c21664919jo;
        this.LIZ = context;
        this.LIZIZ = c21658919iq;
        this.LJ = KevaSpAopHook.getSharedPreferences(context, c21658919iq.LJJI, 0);
        this.LIZJ = KevaSpAopHook.getSharedPreferences(context, C21663019jV.LIZIZ(c21664919jo, "header_custom"), 0);
        this.LIZLLL = KevaSpAopHook.getSharedPreferences(context, C21663019jV.LIZIZ(c21664919jo, "last_sp_session"), 0);
        this.LJIIL = new C21663919je(c21664919jo, this, LIZIZ());
        if (c21664919jo.LJJIIJ) {
            List<String> list = C21666719k6.LIZ;
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, C21663019jV.LIZIZ(c21664919jo, "priority_list"), 0);
            int i = sharedPreferences.getInt("priority_version", -1);
            if (i == -1) {
                c21667219kB = null;
            } else {
                c21667219kB = new C21667219kB();
                c21667219kB.LIZ = i;
                c21667219kB.LIZIZ = sharedPreferences.getInt("base_interval", 5);
                String string = sharedPreferences.getString("priorities", null);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        C21666719k6.LIZ(c21664919jo, this, c21667219kB, new JSONArray(string));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.app1.pri7.EventPriorityLoader", "parseEventPriorityFromLocal", "org/json/JSONException", ProfileManager.VERSION);
                        c21664919jo.LJJLIL.LJIILLIIL(C21666719k6.LIZ, "parseEventPriorityFromLocal failed", e, new Object[0]);
                    }
                }
            }
            LJII(c21667219kB);
        }
        if (c21664919jo.LJJLIIIIJ) {
            C21663419jZ c21663419jZ2 = new C21663419jZ();
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(c21664919jo.LJIIIZ, C21663019jV.LIZIZ(c21664919jo, "applog_forward"), 0);
            int i2 = sharedPreferences2.getInt("version", -1);
            if (i2 != -1) {
                c21663419jZ2.LIZ = i2;
                c21663419jZ2.LIZIZ = sharedPreferences2.getLong("interval", 60000L);
                c21663419jZ2.LIZJ.addAll(sharedPreferences2.getStringSet("events", new HashSet()));
                c21663419jZ2.LJ = sharedPreferences2.getString("forward_report_path", "");
                c21663419jZ2.LIZLLL = sharedPreferences2.getString("forward_report_host", "");
                c21663419jZ2.LJFF = sharedPreferences2.getInt("forward_open", 0);
                c21663419jZ = c21663419jZ2;
            }
            LJI(c21663419jZ);
        }
    }
}
