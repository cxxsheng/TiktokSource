package X;

import O.O;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21724119tM {
    public static String LIZ(String str, String str2, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        JSONObject jSONObject3 = null;
        if (!TextUtils.isEmpty(str)) {
            jSONObject2 = new JSONObject();
            C455730HnE.LIZIZ(jSONObject2, "multi_scheme", str);
        } else if (!TextUtils.isEmpty(str2)) {
            jSONObject2 = new JSONObject();
            C455730HnE.LIZIZ(jSONObject2, "cb", str2);
        } else {
            jSONObject2 = null;
        }
        String strOptString = "";
        if (jSONObject2 == null) {
            return "";
        }
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null) {
            C455730HnE.LIZIZ(jSONObject2, "zlink_update_version_code", String.valueOf(iZlinkDependLIZ.getUpdateVersionCode()));
        }
        byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes();
        Uri.Builder builderBuildUpon = Uri.parse("https://zlink.toutiao.com/api/cb_d").buildUpon();
        if (builderBuildUpon == null) {
            string = "";
        } else {
            builderBuildUpon.appendQueryParameter("device_platform", "android");
            builderBuildUpon.appendQueryParameter("os_version", Build.VERSION.RELEASE);
            builderBuildUpon.appendQueryParameter("sdk_version", "1.2.4.1-bugfix");
            if (iZlinkDependLIZ != null) {
                builderBuildUpon.appendQueryParameter(Constants.APP_ID, iZlinkDependLIZ.getAppId());
                builderBuildUpon.appendQueryParameter("device_id", iZlinkDependLIZ.getDeviceId());
            }
            string = builderBuildUpon.toString();
        }
        Application applicationLIZ = C21722719t8.LIZ();
        List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
        long jOptLong = C20341814bt.LIZIZ(applicationLIZ).optLong("clipboard_verify_timeout", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZJ = NetworkUtils.LIZJ(string, new HashMap(), bytes, jOptLong, jSONObject);
        C455730HnE.LIZ(jSONObject, "total_duration", System.currentTimeMillis() - jCurrentTimeMillis);
        C455730HnE.LIZ(jSONObject, "clipboard_verify_timeout", jOptLong);
        if (TextUtils.isEmpty(strLIZJ)) {
            if (!TextUtils.isEmpty(str2)) {
                C0IPD.LIZ(C21722719t8.LIZ());
                if (C0IPD.LIZ != null && !TextUtils.isEmpty("KEY_LAST_CB_D_EEROR_TTCB_CONTENT")) {
                    SharedPreferences.Editor editorEdit = C0IPD.LIZ.edit();
                    editorEdit.putString("KEY_LAST_CB_D_EEROR_TTCB_CONTENT", str2);
                    editorEdit.apply();
                }
            }
        } else {
            try {
                jSONObject3 = new JSONObject(strLIZJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.CBDInterfaceResolveUtils", "pares1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (jSONObject3 != null) {
                int iOptInt = jSONObject3.optInt("code", -1);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("scheme");
                    }
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("scheme", strOptString);
                        C21727119tq.LIZJ("request scheme success", "clipboard_invoke", jSONObject4, C21724519tQ.LIZ);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onRequestSchemeSuccess", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    String strOptString2 = jSONObject3.optString("message");
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("code", iOptInt);
                        jSONObject5.put("message", strOptString2);
                        C462750HyY.LIZJ(new RunnableC21727219tr("clipboard_invoke", "request scheme error", jSONObject5, C21724519tQ.LIZ));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onRequestSchemeError", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C462740HyX.LIZ("ClipboardSecurityUtils", O.C("the request of clipboard check is failed, the message is : ", strOptString2));
                }
                if (!TextUtils.isEmpty(str2)) {
                    C21726319ti.LIZ(C21722719t8.LIZ());
                }
                C455730HnE.LIZIZ(jSONObject, "code", String.valueOf(iOptInt));
                C455730HnE.LIZIZ(jSONObject, "scheme", strOptString);
                return strOptString;
            }
        }
        return "";
    }
}
