package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292860jdh {
    public static void LIZ(String str, Throwable th) {
        if (th != null && !TextUtils.isEmpty(str)) {
            if ((th instanceof JSONParseException) || (th instanceof JsonSyntaxException)) {
                String stackTraceString = Log.getStackTraceString(th);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("errorUrl", str);
                eventJsonBuilderNewBuilder.addValuePair("errorDesc", stackTraceString);
                eventJsonBuilderNewBuilder.addValuePair("errorResponse", "");
                JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
                if (jSONObjectBuild == null) {
                    jSONObjectBuild = new JSONObject();
                }
                try {
                    if (!TextUtils.isEmpty("")) {
                        jSONObjectBuild.put("service", "");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.jso22", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                MonitorUtils.monitorCommonLog("aweme_parse_error_log", jSONObjectBuild);
            }
        }
    }
}
