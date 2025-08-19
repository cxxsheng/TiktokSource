package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginSolariaManager;
import com.ss.android.ugc.aweme.plugin.experiment.LogControl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319721FkN extends C2319731FkO {
    public static void LJIIIIZZ(String str) {
        try {
            Ensure.ensureNotReachHere(new Exception(O.C("pluginName:", str)), "main_thread_load_plugin");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.uti.PluginLogger", "reportLoadPluginStack", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIL(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("state", Integer.valueOf(i));
            LJII("mira_plugin_install_state", "", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.PluginLogger", "reportUpdatePluginTaskState", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static JSONObject LIZLLL(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("name", jSONObject.optString("packagename", null));
        jSONObject2.putOpt("version_code", Integer.valueOf(jSONObject.optInt("versioncode", -1)));
        jSONObject2.putOpt("rule_id", Integer.valueOf(jSONObject.optInt("rule_id")));
        jSONObject2.putOpt("plugin_pkg_id", Integer.valueOf(jSONObject.optInt("plugin_pkg_id")));
        jSONObject2.putOpt(BuiltinFetcher.BUILTIN_DIR, Boolean.valueOf(jSONObject.optBoolean(BuiltinFetcher.BUILTIN_DIR)));
        jSONObject2.putOpt("revert", Boolean.valueOf(jSONObject.optBoolean("revert")));
        jSONObject2.putOpt("download_type", Integer.valueOf(jSONObject.optInt("download_type", -1)));
        jSONObject2.putOpt("error_msg", jSONObject.optString("debug_info", null));
        return jSONObject2;
    }

    public static void LJI(String str, boolean z) {
        if (z) {
            Lazy lazy = LogControl.LIZ;
            ALog.println(((Number) LogControl.LIZ.getValue()).intValue(), "aweme_plugin", str, FormatUtils.TYPE.MSG);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject) {
        int length;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            try {
                int i3 = i + 1000;
                if (i3 < str.length()) {
                    length = str.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP, i3);
                } else {
                    length = str.length();
                }
                if (i <= length) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("name_list_segment_");
                    sb.append(i2);
                    jSONObject.put(StringBuilderCache.release(sb), str.substring(i, length));
                    i = length + 1;
                    i2++;
                } else {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.uti.PluginLogger", "insertNameListSegment", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(java.lang.String r5, java.lang.String r6) throws org.json.JSONException {
        /*
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L46
            r4.<init>()     // Catch: org.json.JSONException -> L46
            java.lang.String r0 = "name"
            r4.putOpt(r0, r5)     // Catch: org.json.JSONException -> L46
            java.lang.String r0 = "enter_from"
            r4.putOpt(r0, r6)     // Catch: org.json.JSONException -> L46
            X.1Fk4 r0 = X.C2319531Fk4.LIZIZ     // Catch: org.json.JSONException -> L46
            r3 = 0
            if (r0 == 0) goto L43
            X.1Fk4 r0 = X.C2319531Fk4.LIZ()     // Catch: org.json.JSONException -> L46
            r0.getClass()     // Catch: org.json.JSONException -> L46
            java.util.Map<java.lang.String, X.1Fk3> r0 = X.C2319531Fk4.LIZLLL     // Catch: org.json.JSONException -> L46
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: org.json.JSONException -> L46
            java.lang.Object r0 = r0.get(r5)     // Catch: org.json.JSONException -> L46
            X.1Fk3 r0 = (X.C2319521Fk3) r0     // Catch: org.json.JSONException -> L46
            if (r0 == 0) goto L43
            int r3 = r0.LJ     // Catch: org.json.JSONException -> L46
            int r2 = r0.LIZIZ     // Catch: org.json.JSONException -> L46
        L2b:
            java.lang.String r1 = "download_source"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: org.json.JSONException -> L46
            r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> L46
            java.lang.String r1 = "version_code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: org.json.JSONException -> L46
            r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> L46
            java.lang.String r0 = "mira_plugin_install_request"
            LJII(r0, r5, r4)     // Catch: org.json.JSONException -> L46
            goto L45
        L43:
            r2 = -1
            goto L2b
        L45:
            return
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.plu.uti.PluginLogger"
            java.lang.String r2 = "reportPluginUpdateRequest"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319721FkN.LJIIJ(java.lang.String, java.lang.String):void");
    }

    @Override // X.C2319731FkO, X.InterfaceC2319891Fke
    public final void LIZIZ(JSONArray jSONArray, long j) throws JSONException {
        int i;
        super.LIZIZ(jSONArray, j);
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                if (sb.length() > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                String string = JSONObjectProtectorUtils.getString(jSONObject2, "plugin_name");
                String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "version_code");
                sb.append(string);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(string2);
                sb.append(Constants.COLON_SEPARATOR);
                if (C459580HtR.LIZ(string2, string)) {
                    i = 1;
                } else {
                    i = 0;
                }
                sb.append(i);
            }
            String string3 = sb.toString();
            jSONObject.put("name_list", string3);
            LJFF(string3, jSONObject);
            jSONObject.put("timestamp", j);
            LJII("mira_installed_modules", null, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.PluginLogger", "reportInstalledPlugin", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJ(int r10, java.util.Set r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319721FkN.LJ(int, java.util.Set):org.json.JSONObject");
    }

    public static void LJII(String str, String str2, JSONObject jSONObject) {
        try {
            jSONObject = jSONObject;
            for (Map.Entry entry : ((Map) PluginSolariaManager.LIZLLL.getValue()).entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.PluginLogger", "assembleSolariaInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IPluginInternalExperiment.CC.getInstance().LIZJ();
        LJI("reportPluginEvent: " + str + ", name: " + str2 + ", jsonObject: " + jSONObject, false);
        TrackerAttributionWrapper.LJ(str, "com.ss.android.ugc.aweme.plugin.util.PluginLogger", "com.ss.android.ugc.aweme.plugin.util.PluginLogger", "report", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION, jSONObject);
    }

    public static void LJIIJJI(Set<String> set, C1281390jLC c1281390jLC, int i, Boolean bool) throws JSONException {
        long j;
        long j2;
        long j3;
        boolean z;
        if (set != null && set.size() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObjectLJ = LJ(i, set);
                jSONObjectLJ.putOpt("event", Integer.valueOf(i));
                boolean z2 = false;
                if (i != 1 && i != 41 && i != 40) {
                    Iterator<String> it = set.iterator();
                    boolean z3 = true;
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            if (!C2319651FkG.LJFF(next)) {
                                if (C2319651FkG.LIZLLL(next)) {
                                    z3 = false;
                                } else {
                                    z = false;
                                    z3 = false;
                                    break;
                                }
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    jSONObjectLJ.putOpt("already_install", Boolean.valueOf(z));
                    jSONObjectLJ.putOpt("already_load", Boolean.valueOf(z3));
                }
                long j4 = -1;
                if (c1281390jLC != null) {
                    jSONObjectLJ.putOpt("enter_from", c1281390jLC.LIZIZ);
                    jSONObjectLJ.putOpt("enter_method", c1281390jLC.LIZJ);
                    jSONObjectLJ.putOpt(Scene.SCENE_SERVICE, c1281390jLC.LIZ);
                    if (i == 0) {
                        Set<String> set2 = C471350ITq.LIZLLL;
                        if (!((CopyOnWriteArraySet) set2).contains(c1281390jLC.toString())) {
                            ((CopyOnWriteArraySet) set2).add(c1281390jLC.toString());
                            z2 = true;
                        }
                        c1281390jLC.LIZLLL = Boolean.valueOf(z2);
                        c1281390jLC.LJII = jCurrentTimeMillis;
                        c1281390jLC.LJ = set;
                        j3 = -1;
                    } else {
                        if (i == 1) {
                            Set<String> set3 = C471350ITq.LJ;
                            if (!((CopyOnWriteArraySet) set3).contains(c1281390jLC.toString())) {
                                ((CopyOnWriteArraySet) set3).add(c1281390jLC.toString());
                                z2 = true;
                            }
                            jSONObjectLJ.putOpt("firstly_enter", Boolean.valueOf(z2));
                        }
                        long j5 = c1281390jLC.LJII;
                        if (j5 > 0) {
                            j2 = jCurrentTimeMillis - j5;
                        } else {
                            j2 = -1;
                        }
                        long j6 = c1281390jLC.LJI;
                        if (j6 > 0) {
                            j4 = jCurrentTimeMillis - j6;
                        }
                        jSONObjectLJ.putOpt("previous_event", Integer.valueOf(c1281390jLC.LJFF));
                        j3 = j4;
                        j4 = j2;
                    }
                    jSONObjectLJ.putOpt("firstly_trigger", c1281390jLC.LIZLLL);
                    c1281390jLC.LJFF = i;
                    c1281390jLC.LJI = jCurrentTimeMillis;
                    j = j4;
                    j4 = j3;
                } else {
                    j = -1;
                }
                if (bool != null) {
                    jSONObjectLJ.putOpt("is_success", bool);
                }
                jSONObjectLJ.putOpt("timestamp", Long.valueOf(jCurrentTimeMillis));
                jSONObjectLJ.putOpt("duration", Long.valueOf(j4));
                jSONObjectLJ.putOpt("trigger_duration", Long.valueOf(j));
                jSONObjectLJ.putOpt("launch_duration", Long.valueOf(jCurrentTimeMillis - C997103oM.LIZ.LJIIIIZZ));
                LJII("mira_plugins_event", null, jSONObjectLJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.PluginLogger", "reportPluginsEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.C2319731FkO, X.InterfaceC2319891Fke
    public final void LIZ(int i, String str, int i2, long j, long j2, int i3, String str2, List<String> list) throws JSONException {
        super.LIZ(i, str, i2, j, j2, i3, str2, list);
        LJIIIZ(i, str, i2, j, -1, null, j2, i3, str2, list);
    }

    @Override // X.C2319731FkO, X.InterfaceC2319891Fke
    public final void LIZJ(int i, String str, int i2, long j, int i3, Throwable th, long j2, int i4, String str2, List<String> list) throws JSONException {
        super.LIZJ(i, str, i2, j, i3, th, j2, i4, str2, list);
        LJIIIZ(i, str, i2, j, i3, th, j2, i4, str2, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0231 A[Catch: JSONException -> 0x0254, TryCatch #0 {JSONException -> 0x0254, blocks: (B:2:0x0000, B:4:0x0016, B:5:0x0035, B:7:0x003a, B:9:0x0057, B:10:0x005f, B:11:0x0089, B:13:0x008f, B:15:0x009d, B:16:0x00b7, B:20:0x00d4, B:21:0x00e6, B:40:0x01ad, B:42:0x01ba, B:44:0x01cd, B:45:0x01e0, B:46:0x01eb, B:48:0x01ff, B:49:0x0203, B:54:0x0211, B:65:0x0231, B:66:0x023a, B:69:0x0247, B:24:0x0109, B:28:0x0116, B:30:0x015a, B:32:0x016d, B:33:0x017e, B:35:0x0187, B:36:0x0197, B:39:0x01aa), top: B:74:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(int r20, java.lang.String r21, int r22, long r23, int r25, java.lang.Throwable r26, long r27, int r29, java.lang.String r30, java.util.List<java.lang.String> r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319721FkN.LJIIIZ(int, java.lang.String, int, long, int, java.lang.Throwable, long, int, java.lang.String, java.util.List):void");
    }
}
