package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0IRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470860IRt {
    public static JSONObject LIZ(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("EXTRA_JSON_STR_ACTIVITY_TRANSMISSION")) != null) {
            try {
                Object objOpt = new JSONObject(string).opt("ad_red_packet_ecp");
                if (objOpt instanceof JSONObject) {
                    return (JSONObject) objOpt;
                }
                if (objOpt instanceof String) {
                    return new JSONObject((String) objOpt);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.red.sho116", "extred7fex", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
