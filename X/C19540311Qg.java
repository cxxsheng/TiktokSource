package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19540311Qg {
    public static boolean LIZJ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject != null && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("official_enter_from"), "game_center")) {
            return true;
        }
        return false;
    }

    public static void LIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (LIZJ(jSONObject)) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject == null) {
                        C1EWE.LIZIZ(3, "GameCenterMini", "extra == null");
                        return;
                    }
                    String strOptString = jSONObject.optString("g_jsb_method_name");
                    if (!Intrinsics.areEqual("gsdk.subscribeApp", strOptString) && !Intrinsics.areEqual("gsdk.downloadApp", strOptString)) {
                        C1EWE.LIZIZ(3, "GameCenterMini", O.C("methodName:", strOptString, "无需上报全渠埋点"));
                        return;
                    }
                    if (jSONObject.has("is_install_package") && jSONObject.has("installed_package_name")) {
                        C1EWE.LIZIZ(3, "GameCenterMini", "已经添加了字段，无需重复添加");
                        return;
                    }
                    Map mapLJFF = C19543711Ro.LJFF(jSONObjectOptJSONObject.optString("unified_game_id"));
                    if (mapLJFF != null && !mapLJFF.isEmpty()) {
                        jSONObject.put("is_install_package", mapLJFF.get("is_install_package"));
                        jSONObject.put("installed_package_name", mapLJFF.get(Constants.PACKAGE_NAME));
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterService$Companion", "bualcha2p", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZIZ(6, "AbsMiniAppMethod.gsdk.subscribeApp", e.getMessage());
                return;
            }
        }
        C1EWE.LIZIZ(3, "GameCenterMini", "not from game center return");
    }

    public static void LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!LIZJ(jSONObject)) {
            C1EWE.LIZIZ(3, "GameCenterMini", "not from game center return");
            return;
        }
        if (!TextUtils.equals(jSONObject.optString("biz_type"), "live_union")) {
            C1EWE.LIZIZ(3, "GameCenterMini", "not live_union return");
            return;
        }
        Integer value = C1921330zzM.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSup:");
        sb.append(value);
        C1EWE.LIZIZ(3, "GameCenterMini", StringBuilderCache.release(sb));
        if (value != null && value.intValue() == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.putOpt(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("package_info");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("version");
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObjectOptJSONObject.putOpt("version_name", strOptString);
                        jSONObjectOptJSONObject.putOpt("gamecp_version_name", strOptString);
                    }
                }
                String strOptString2 = jSONObject.optString("icon");
                if (!TextUtils.isEmpty(strOptString2)) {
                    jSONObjectOptJSONObject.putOpt("icon", strOptString2);
                    jSONObjectOptJSONObject.putOpt("gamecp_icon_url", strOptString2);
                }
                int iOptInt = jSONObject.optInt("version_code", 0);
                if (iOptInt > 0) {
                    jSONObjectOptJSONObject.putOpt("version_code", Integer.valueOf(iOptInt));
                    jSONObjectOptJSONObject.putOpt("gamecp_version_code", Integer.valueOf(iOptInt));
                }
                double dOptDouble = jSONObject.optDouble("package_size");
                if (dOptDouble > 0.0d) {
                    jSONObjectOptJSONObject.putOpt("package_size", Double.valueOf(dOptDouble));
                    jSONObjectOptJSONObject.putOpt("gamecp_package_size", Double.valueOf(dOptDouble));
                    return;
                }
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterService$Companion", "buex", "org/json/JSONException", ProfileManager.VERSION);
                C1EWE.LIZIZ(6, "AbsMiniAppMethod.gsdk.subscribeApp buildExtra", e.getMessage());
                return;
            }
        }
        C1EWE.LIZIZ(3, "GameCenterMini", "isSupCustomInstall false");
    }
}
