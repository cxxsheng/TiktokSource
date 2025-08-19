package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jLB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281380jLB {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str, C1281390jLC c1281390jLC, int i, long j) {
        long jCurrentTimeMillis;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", str);
            if (c1281390jLC != null && c1281390jLC.LJ != null) {
                StringBuilder sb = new StringBuilder();
                for (String str2 : c1281390jLC.LJ) {
                    if (!TextUtils.isEmpty(str2)) {
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(str2);
                    }
                }
                jSONObject.putOpt("name_list", sb);
                jSONObject.putOpt("enter_from", c1281390jLC.LIZIZ);
                jSONObject.putOpt("enter_method", c1281390jLC.LIZJ);
                jSONObject.putOpt(Scene.SCENE_SERVICE, c1281390jLC.LIZ);
                if (c1281390jLC.LJII > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - c1281390jLC.LJII;
                } else {
                    jCurrentTimeMillis = -1;
                }
                jSONObject.putOpt("trigger_duration", Long.valueOf(jCurrentTimeMillis));
            }
            jSONObject.putOpt("event", Integer.valueOf(i));
            jSONObject.putOpt("duration", Long.valueOf(j));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mira_plugin_dialog", jSONObject, "com.ss.android.ugc.aweme.plugin.common.monitor.PluginMonitor", "com.ss.android.ugc.aweme.plugin.common.monitor.PluginMonitor", "report", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.mon.PluginMonitor", "reportPluginDialog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
