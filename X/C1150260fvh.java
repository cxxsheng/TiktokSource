package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150260fvh implements InterfaceC1150420fvx {
    @Override // X.InterfaceC1150420fvx
    public final void LIZ(Activity activity, Activity activity2, View view) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("preActivity", activity.getClass().getSimpleName());
            if (activity2 != null) {
                jSONObject.put("currentActivity", activity2.getClass().getSimpleName());
            }
            if (view != null) {
                jSONObject.put("surfaceView", view.toString());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendSlideFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckcyat_slide_failed", jSONObject);
    }
}
