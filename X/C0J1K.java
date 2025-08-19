package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J1K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1K {
    public static void LIZIZ(BdpAppContext bdpAppContext, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf2", "resufmet1fa", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaMonitor", e);
        }
        LIZ(bdpAppContext, 1000, jSONObject);
    }

    public static void LIZ(BdpAppContext bdpAppContext, int i, JSONObject jSONObject) {
        try {
            C486640Ivz.LIZJ(bdpAppContext, null, null, "mp_suffix_meta", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf2", "mo", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaMonitor", e);
        }
    }
}
