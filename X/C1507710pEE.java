package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507710pEE {
    public static String LIZ(JsMsg jsMsg) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        boolean z2;
        String queryParameter;
        if (jsMsg != null) {
            jSONObject = jsMsg.params;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            String strOptString = jsMsg.params.optString("url", "");
            boolean z3 = false;
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String strOptString2 = jsMsg.params.optString("method", FetchV3Method.METHOD_GET);
                if (strOptString2 != null && strOptString2.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = strOptString2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (TextUtils.equals(lowerCase, FetchV3Method.METHOD_GET)) {
                        JSONObject jSONObjectOptJSONObject = jsMsg.params.optJSONObject("params");
                        try {
                            Uri uri = Uri.parse(strOptString);
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            if (queryParameterNames == null || queryParameterNames.isEmpty()) {
                                z3 = true;
                            }
                            if (!z3) {
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                for (String str : queryParameterNames) {
                                    if (str != null && (queryParameter = uri.getQueryParameter(str)) != null) {
                                        jSONObjectOptJSONObject.put(str, queryParameter);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.sec25", "pajsrep", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                            C1271880j5r.LIZIZ().getClass();
                            C1271880j5r.LJFF(strOptString, jSONObjectOptJSONObject);
                        }
                    }
                }
            }
        }
        if (TextUtils.isEmpty(jsMsg.callback_id)) {
            return "v2";
        }
        try {
            return JSONObjectProtectorUtils.getString(jsMsg.params, "proto");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.jsr4", "gfetve", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static InterfaceC1506370pC4 LIZIZ(JsMsg jsMsg, JSONObject jSONObject, IESJsBridge iESJsBridge, InterfaceC1506450pCC interfaceC1506450pCC, InterfaceC1507720pEF interfaceC1507720pEF) throws JSONException {
        C0L5Y.LIZ(jsMsg, "JsRequestFactory02");
        String strLIZ = LIZ(jsMsg);
        strLIZ.getClass();
        if (!strLIZ.equals("v2")) {
            return new C21414918ka(jsMsg, jSONObject, iESJsBridge, interfaceC1506450pCC, interfaceC1507720pEF);
        }
        return new C21415118kc(jsMsg, jSONObject, iESJsBridge, interfaceC1506450pCC, interfaceC1507720pEF);
    }
}
