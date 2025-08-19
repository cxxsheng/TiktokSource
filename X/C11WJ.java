package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WJ {
    public static C11WI LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        try {
            C11WK c11wk = new C11WK();
            c11wk.LIZ = jsonObject.optLong("downloadId");
            c11wk.LIZIZ = jsonObject.optLong("adId");
            c11wk.LIZJ = jsonObject.optLong("extValue");
            c11wk.LIZLLL = jsonObject.optString("packageName");
            c11wk.LJ = jsonObject.optString("appName");
            c11wk.LJFF = jsonObject.optString("logExtra");
            c11wk.LJI = jsonObject.optString("fileName");
            return new C11WI(c11wk);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.mo.DelayInstallModel$Companion", "fj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
