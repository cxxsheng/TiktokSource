package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151830fyE {
    public static boolean LIZ;

    public static boolean LIZLLL() {
        if (C0HTS.LIZ()) {
            return C0IJR.LIZIZ("com.xiaomi.market");
        }
        if (!C0HTS.LIZIZ()) {
            return false;
        }
        if (!C0IJR.LIZIZ("com.oppo.market") && !C0IJR.LIZIZ("com.heytap.market")) {
            return false;
        }
        return true;
    }

    public static final void LJ(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", str);
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_go_to_market", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.BridgeUtils", "sendGoToMarketEvent", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    public static BridgeResult LIZ(int i, JSONObject jSONObject, String str) throws JSONException {
        if (!LIZ) {
            C556401zT.LIZ(LuckyCatConfigManager.getInstance().getAppContext(), "3.0 JSBRIDGE");
            LIZ = true;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("bridge_version", UPnP.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.BridgeUtils", "gres", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i == 1) {
            return BridgeResult.Companion.createSuccessResult(jSONObject, str);
        }
        if (i == 0) {
            return BridgeResult.Companion.createErrorResult(str, jSONObject);
        }
        BridgeResult bridgeResultCreateSuccessResult = BridgeResult.Companion.createSuccessResult();
        bridgeResultCreateSuccessResult.setCode(i);
        bridgeResultCreateSuccessResult.setData(jSONObject);
        bridgeResultCreateSuccessResult.setMessage(str);
        return bridgeResultCreateSuccessResult;
    }

    public static void LIZJ(IBridgeContext iBridgeContext, String str, JSONArray jSONArray, String str2) {
        if (jSONArray == null || jSONArray.length() == 0) {
            iBridgeContext.callback(LIZ(0, null, "market pkg list is null"));
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i, "");
            if (!TextUtils.isEmpty(strOptString) && C461600Hwh.LIZJ(iBridgeContext.getActivity(), strOptString)) {
                LJ(str2);
                C461600Hwh.LIZIZ(iBridgeContext.getActivity(), strOptString, str);
                iBridgeContext.callback(LIZ(1, null, "success"));
                return;
            }
        }
    }

    public static void LIZIZ(Context context, C1151110fx4 c1151110fx4, String str, JSONArray jSONArray, String str2) {
        if (jSONArray == null || jSONArray.length() == 0) {
            c1151110fx4.LIZ(0, new JSONObject(), "market pkg list is null");
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i, "");
            if (!TextUtils.isEmpty(strOptString) && C461600Hwh.LIZJ(context, strOptString)) {
                LJ(str2);
                C461600Hwh.LIZIZ(context, strOptString, str);
                c1151110fx4.LIZ(1, new JSONObject(), "success");
                return;
            }
        }
    }
}
