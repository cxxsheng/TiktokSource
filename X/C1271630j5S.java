package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1271630j5S extends TerminalMonitor {
    public static final C1271640j5T LIZ = new C1271640j5T();

    public static void LJIIJJI(EventJsonBuilder eventJsonBuilder) throws JSONException {
        monitorCommonLog("service_monitor", "aweme_delete_duplicated_items", eventJsonBuilder.build());
        try {
            if (!TextUtils.isEmpty("aweme_delete_duplicated_items")) {
                JSONObject jSONObjectBuild = eventJsonBuilder.build();
                jSONObjectBuild.put("service", "aweme_delete_duplicated_items");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("monitor_common_log", jSONObjectBuild, "com.ss.android.ugc.aweme.app.AwemeMonitor", "com.ss.android.ugc.aweme.app.AwemeMonitor", "monitorCommonLogSyncTea", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/app/event/EventJsonBuilder;)V", ProfileManager.VERSION);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.awe17", "mocomlsytea1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("service", str2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.awe17", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog(str, jSONObject);
    }
}
