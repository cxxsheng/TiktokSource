package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.plugin.config.PluginDownloadStateExt;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289440jYB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, PluginDownloadStateExt state) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("launch_duration", Long.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
            jSONObject.putOpt(Constants.PACKAGE_NAME, str);
            jSONObject.putOpt("state", Integer.valueOf(state.value));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mira_download_ext", jSONObject, "com.ss.android.ugc.aweme.plugin.util.MiraMonitor", "com.ss.android.ugc.aweme.plugin.util.MiraMonitor", "report", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.MiraMonitor", "reportPluginPreDownloadExt", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", str);
            jSONObject.putOpt("fetch_source", Integer.valueOf(i));
            jSONObject.putOpt("launch_duration", Long.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
            jSONObject.putOpt("state", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mira_fetch_plugins", jSONObject, "com.ss.android.ugc.aweme.plugin.util.MiraMonitor", "com.ss.android.ugc.aweme.plugin.util.MiraMonitor", "report", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.MiraMonitor", "reportFetchPlugins", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
