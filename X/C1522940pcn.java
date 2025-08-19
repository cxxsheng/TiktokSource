package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522940pcn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String result, String errMsg, JSONObject configJson) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(configJson, "configJson");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", result);
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        jSONObject.put("configJson", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(configJson));
        jSONObject.put("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_ofg_jsb_config", jSONObject, "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "sendJsbConfigEvent", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;J)V", "0");
    }

    public static void LIZJ(String scope, String clientKey, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1522960pcp c1522960pcp = C1522950pco.LIZ;
        C1522960pcp c1522960pcp2 = (C1522960pcp) settingsManager.getValueSafely("open_for_good_native_interceptor_config", C1522960pcp.class, c1522960pcp);
        if (c1522960pcp2 != null) {
            c1522960pcp = c1522960pcp2;
        }
        if (!c1522960pcp.LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scope", scope);
        jSONObject.put("clientKey", clientKey);
        if (str == null) {
            str = "";
        }
        jSONObject.put("appId", str);
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        jSONObject.put("canInvoke", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_ofg_native_invoke", jSONObject, "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "sendNativeInvokeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(String methodName, String url, String str, InvokeStatus invokeStatus, String party) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(invokeStatus, "invokeStatus");
        Intrinsics.checkNotNullParameter(party, "party");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", methodName);
        jSONObject.put("url", url);
        if (str == null) {
            str = "";
        }
        jSONObject.put("clientKey", str);
        jSONObject.put("invokeStatus", invokeStatus.getStatus());
        jSONObject.put("party", party);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_ofg_jsb_invoke", jSONObject, "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "com.ss.android.ugc.aweme.openplatform_ofg_impl.utils.EventHelper", "sendJsbInvokeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/openplatform_ofg_api/jsbridge/entity/InvokeStatus;Ljava/lang/String;)V", "0");
    }
}
