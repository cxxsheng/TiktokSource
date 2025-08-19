package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.19th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21726219th {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
        } else {
            jSONObject2 = jSONObject;
        }
        C21721319su.LIZ("zlink_open_market", jSONObject2);
        try {
            C21727119tq.LIZJ("OpenMarket", "market", jSONObject, C21724519tQ.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onTryOpenMarket", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
