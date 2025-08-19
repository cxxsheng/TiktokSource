package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151750fy6 extends AbstractC1152060fyb {
    public final String a = "luckycatShowRewardVideoAd";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    public static void LJ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        Boolean boolValueOf;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.getAppId() != 35) {
            return;
        }
        if (jSONObject2 != null) {
            boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("isNeedCacheData"));
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheAdData, isNeedCacheData = ");
        sb.append(boolValueOf);
        C1160410gC4.LIZJ("LuckyCatAdXBridge", StringBuilderCache.release(sb));
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ad_code", 1);
            jSONObject3.put("ad_data", jSONObject);
            C1150310fvm.LIZ().LJI("luckycat_ad_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3.put("ad_msg", str)));
            C1160410gC4.LIZ("LuckyCatAdXBridge", "cacheAdData success");
            return;
        }
        C1160410gC4.LIZ("LuckyCatAdXBridge", "cacheAdData, return");
    }

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
        JSONObject jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_exciting_video_ad_request", jSONObjectXReadableMapToJSONObject);
        String strOptString = jSONObjectXReadableMapToJSONObject.optString("group");
        String strOptString2 = jSONObjectXReadableMapToJSONObject.optString("task_id");
        String strOptString3 = jSONObjectXReadableMapToJSONObject.optString("task_key");
        String strOptString4 = jSONObjectXReadableMapToJSONObject.optString("ad_rit");
        String strOptString5 = jSONObjectXReadableMapToJSONObject.optString("ad_alias_position");
        int iOptInt = jSONObjectXReadableMapToJSONObject.optInt("amount");
        if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
            boolean zOptBoolean = jSONObjectXReadableMapToJSONObject.optBoolean("need_reward", true);
            LuckyCatConfigManager.getInstance().startExcitingVideoAd(getCurActivity(), strOptString4, strOptString5, strOptString3, iOptInt, jSONObjectXReadableMapToJSONObject, new C1152760fzj(this, jSONObjectXReadableMapToJSONObject.optBoolean("need_sdk_reward", false), jSONObjectXReadableMapToJSONObject.optString("token", ""), strOptString, strOptString2, jSONObjectXReadableMapToJSONObject, c1151110fx4, zOptBoolean, strOptString3));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", 3);
            jSONObject.put("error_msg", "input_params_empty");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc21", "h", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input params, JSONException:");
            sb.append(e.getMessage());
            C1160410gC4.LIZIZ("LuckyCatAdXBridge", StringBuilderCache.release(sb));
        }
        C1156380g5Z.LJ(false, 90012, jSONObjectXReadableMapToJSONObject);
        C1160410gC4.LIZJ("LuckyCatAdXBridge", "invoke before: input params empty");
        c1151110fx4.LIZ(1, jSONObject, "failed");
    }
}
