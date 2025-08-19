package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ine, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481470Ine {
    public static void LIZ(BdpAppContext bdpAppContext, int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
            AppBrandMonitor.statusRate(bdpAppContext, null, null, "mp_block_page", i, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.blo.con8.blo13", "mo", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BlockPageMonitor", e);
        }
    }
}
