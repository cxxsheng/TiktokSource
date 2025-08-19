package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final /* synthetic */ class CallableC1220180hkT implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openudid", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "android_id"));
            if (!TextUtils.isEmpty(C1290670jaA.LIZ)) {
                jSONObject.put("did", C1290670jaA.LIZ);
            }
            jSONObject.put("event", "feed_banned");
            jSONObject.put(Scene.SCENE_SERVICE, "feed");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.pre6.nea2", "lambda$reportDataEmpty$9", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AppLog.recordMiscLog(AppContextManager.INSTANCE.getApplicationContext(), "app_perf", jSONObject);
        return null;
    }
}
