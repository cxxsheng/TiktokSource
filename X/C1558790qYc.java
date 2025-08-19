package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.commercialize.hybrid.AdFeedbackServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdFeedbackService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558790qYc {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static IKitViewService LJ;
    public static final C1558790qYc LIZ = new C1558790qYc();
    public static int LJFF = 1;

    public static void LIZ() throws JSONException {
        long jLIZ;
        boolean z;
        if (!LIZIZ || LIZJ <= 0) {
            return;
        }
        IAdFeedbackService iAdFeedbackServiceLJII = AdFeedbackServiceImpl.LJII();
        if (iAdFeedbackServiceLJII != null) {
            jLIZ = iAdFeedbackServiceLJII.LIZ();
        } else {
            jLIZ = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZJ;
        long j2 = jCurrentTimeMillis - j;
        if (jLIZ > j) {
            z = true;
        } else {
            z = false;
        }
        IKitViewService iKitViewService = LJ;
        if (iKitViewService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stayTime", j2);
            jSONObject.put("landPageFeedbackShown", z);
            iKitViewService.sendEvent("feedVideoAppear", jSONObject);
        }
        LIZJ = 0L;
    }
}
