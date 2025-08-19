package X;

import O.O;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11QH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        String str3;
        if (jSONObject != null) {
            try {
                GameCPLogger.LIZ("game-promote", O.C("eventName:", str, " tagName: ", str2));
                if (UtilsKt.LIZIZ(jSONObject.optString(str2))) {
                    return;
                }
                if (jSONObject.optInt("from_order") == 1) {
                    str3 = "order_download";
                } else {
                    str3 = "embeded_ad";
                }
                jSONObject.put(str2, str3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ord.ord39", "setag", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.e("game-promote", "handleNotificationEvent", e);
            }
        }
    }
}
