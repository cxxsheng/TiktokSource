package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.12VN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VN {
    @JvmStatic
    public static C12VQ LIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            C12VQ c12vq = new C12VQ();
            try {
                c12vq.LIZ.LIZ = jSONObject.optString("deeplink_success_label");
                c12vq.LIZ.LIZIZ = jSONObject.optString("deeplink_failed_label");
                c12vq.LIZ.LIZJ = jSONObject.optString("open_url_app_label");
                c12vq.LIZ.LIZLLL = jSONObject.optString("tag");
                c12vq.LIZ.LJ = jSONObject.optString("refer");
                c12vq.LIZ.LJFF = jSONObject.optInt("open_scene");
                c12vq.LIZ.LJI = jSONObject.optBoolean("enable_v3_event");
                c12vq.LIZ.LJII = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                c12vq.LIZ.LJIIIZ = jSONObject.optInt("extra_value");
                c12vq.LIZ.LJIIIIZZ = jSONObject.optString("params_json");
                return c12vq;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.AppLinkEventConfig$Companion", "json2Builder", "java/lang/Exception", ProfileManager.VERSION);
                C12W7.LIZIZ("AppLinkEventConfig fromJson", e);
                return c12vq;
            }
        }
        return null;
    }
}
