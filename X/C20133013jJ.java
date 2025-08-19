package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20133013jJ {
    public static final C20133013jJ LIZ = new C20133013jJ();
    public static final ConcurrentHashMap<Long, C789860Urt> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(C789860Urt networkExtraInfo, JSONObject netInfo) throws JSONException {
        String host;
        Intrinsics.checkNotNullParameter(networkExtraInfo, "networkExtraInfo");
        Intrinsics.checkNotNullParameter(netInfo, "netInfo");
        String str = networkExtraInfo.LIZ;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            host = new URL(networkExtraInfo.LIZJ).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        } catch (MalformedURLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.net37", "fil1pfosu", "java/net/MalformedURLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            host = "";
        }
        JSONObject jSONObject = new JSONObject(str);
        netInfo.put("flag", 2);
        netInfo.put("status_code", CameraPositionSearchWaitTime.DEFAULT);
        netInfo.put("retry_times", networkExtraInfo.LIZIZ);
        netInfo.put("host", host);
        netInfo.put("redirect_times", jSONObject.optJSONObject("base").optInt("redirect_times"));
        if (netInfo.optInt("redirect_times") > 0) {
            String strOptString = jSONObject.optJSONObject("base").optJSONArray("redirecting_list").optString(netInfo.optInt("redirect_times") - 1);
            if (!TextUtils.isEmpty(strOptString)) {
                Intrinsics.checkNotNull(strOptString);
                netInfo.put("host", new Regex("https?://").replace(strOptString, ""));
            }
        }
        netInfo.put("socket_reuse", JSONObjectProtectorUtils.getBoolean(jSONObject.optJSONObject("socket"), "socket_reused"));
        netInfo.put("handshake", jSONObject.optJSONObject("ssl").optInt("handshake_type"));
        netInfo.put("conn_status", jSONObject.optJSONObject("ssl").optInt("connection_status"));
        netInfo.put("conn_info", jSONObject.optJSONObject("response").optInt("connection_info"));
        netInfo.put("rip", jSONObject.optJSONObject("socket").optString("remote"));
        netInfo.put("ttfb", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("ttfb"));
        netInfo.put("dns", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("dns"));
        netInfo.put("inner", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("inner"));
        netInfo.put("origin", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("origin"));
        netInfo.put("proxy", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("proxy"));
        netInfo.put("tcp", jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("tcp"));
        netInfo.put("dur", jSONObject.optJSONObject("timing").optJSONObject("request").optInt("duration"));
    }
}
