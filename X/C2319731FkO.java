package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.mira.Mira;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2319731FkO implements InterfaceC2319891Fke {
    @Override // X.InterfaceC2319891Fke
    public void LIZIZ(JSONArray jSONArray, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("timestamp", Long.valueOf(j));
            jSONObject.putOpt("plugins", jSONArray);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.rep7.DefaultPluginReporter", "reportInstalledPlugin", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("mira_plugin_monitor", jSONObject);
    }

    @Override // X.InterfaceC2319891Fke
    public void LIZ(int i, String str, int i2, long j, long j2, int i3, String str2, List<String> list) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("timestamp", Long.valueOf(j2));
            jSONObject.putOpt("plugin_name", str);
            jSONObject.putOpt("version_code", Integer.valueOf(i2));
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("process", C440040H7f.LIZIZ(Mira.LIZ));
            jSONObject.putOpt("duration", Long.valueOf(j));
            jSONObject.putOpt("is_hit", Integer.valueOf(i3));
            jSONObject.putOpt("main_url", str2);
            if (list != null) {
                string = list.toString();
            } else {
                string = null;
            }
            jSONObject.putOpt("backup_url", string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.rep7.DefaultPluginReporter", "re", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("mira_plugin_monitor", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[Catch: JSONException -> 0x00a0, TryCatch #0 {JSONException -> 0x00a0, blocks: (B:3:0x0005, B:14:0x0059, B:25:0x0079, B:26:0x0082, B:28:0x0096, B:29:0x009a, B:8:0x003c, B:10:0x0047), top: B:35:0x0005 }] */
    @Override // X.InterfaceC2319891Fke
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(int r7, java.lang.String r8, int r9, long r10, int r12, java.lang.Throwable r13, long r14, int r16, java.lang.String r17, java.util.List<java.lang.String> r18) throws org.json.JSONException {
        /*
            r6 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r1 = "timestamp"
            java.lang.Long r0 = java.lang.Long.valueOf(r14)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            java.lang.String r0 = "plugin_name"
            r5.putOpt(r0, r8)     // Catch: org.json.JSONException -> La0
            java.lang.String r1 = "version_code"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            java.lang.String r1 = "status"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            java.lang.String r1 = "process"
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: org.json.JSONException -> La0
            java.lang.String r0 = X.C440040H7f.LIZIZ(r0)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            r2 = 21000(0x5208, float:2.9427E-41)
            r3 = 11000(0x2af8, float:1.5414E-41)
            if (r7 == r3) goto L3c
            if (r7 == r2) goto L3c
            r0 = 31000(0x7918, float:4.344E-41)
            if (r7 != r0) goto L53
        L3c:
            java.lang.String r1 = "duration"
            java.lang.Long r0 = java.lang.Long.valueOf(r10)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            if (r7 != r2) goto L53
            X.1FkP r0 = X.C2319741FkP.LIZ()     // Catch: org.json.JSONException -> La0
            long r1 = r0.LIZ     // Catch: org.json.JSONException -> La0
            java.lang.String r0 = "last_report_list_time"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> La0
            goto L82
        L53:
            r2 = 12999(0x32c7, float:1.8215E-41)
            if (r7 < r3) goto L82
            if (r7 >= r2) goto L68
            java.lang.String r1 = "net_type"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            r0 = 12000(0x2ee0, float:1.6816E-41)
            if (r7 < r0) goto L82
            if (r7 < r2) goto L79
        L68:
            r0 = 22000(0x55f0, float:3.0829E-41)
            if (r7 < r0) goto L82
            r0 = 22999(0x59d7, float:3.2228E-41)
            if (r7 < r0) goto L79
            r0 = 32000(0x7d00, float:4.4842E-41)
            if (r7 < r0) goto L82
            r0 = 32999(0x80e7, float:4.6241E-41)
            if (r7 >= r0) goto L82
        L79:
            java.lang.String r1 = "throwable"
            java.lang.String r0 = X.C460280HuZ.LIZ(r13)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
        L82:
            java.lang.String r1 = "is_hit"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r16)     // Catch: org.json.JSONException -> La0
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            java.lang.String r0 = "main_url"
            r1 = r17
            r5.putOpt(r0, r1)     // Catch: org.json.JSONException -> La0
            java.lang.String r1 = "backup_url"
            if (r18 == 0) goto L9e
            java.lang.String r0 = r18.toString()     // Catch: org.json.JSONException -> La0
        L9a:
            r5.putOpt(r1, r0)     // Catch: org.json.JSONException -> La0
            goto Laf
        L9e:
            r0 = 0
            goto L9a
        La0:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.morpheus.mir.rep7.DefaultPluginReporter"
            java.lang.String r0 = "re"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Laf:
            java.lang.String r0 = "mira_plugin_monitor"
            com.bytedance.framwork.core.monitor.MonitorUtils.monitorCommonLog(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319731FkO.LIZJ(int, java.lang.String, int, long, int, java.lang.Throwable, long, int, java.lang.String, java.util.List):void");
    }
}
