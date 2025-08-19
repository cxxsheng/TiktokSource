package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import org.json.JSONObject;

/* renamed from: X.0ep2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107690ep2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        CampaignLogger.INSTANCE.i("CoinMonitorHelper", "monitorClosePermanent: pendantId=".concat(str));
        new JSONObject().put("pendant_id", str);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("pendant_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_fcoin_close_permanenet", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinMonitorHelper", "com.ss.android.ugc.campaign.tech.CoinMonitorHelper", "monitorClosePermanent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r9, java.lang.String r10) {
        /*
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "monitorCloseBubbleRequest: pendantId="
            r1.<init>(r0)
            r1.append(r10)
            java.lang.String r0 = ", statusCode="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "CoinMonitorHelper"
            r2.i(r0, r1)
            if (r9 == 0) goto L57
            r0 = 1
            if (r9 == r0) goto L54
            r0 = 2
            if (r9 != r0) goto L57
            java.lang.String r3 = "time_expired"
        L27:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r2 = "pendant_id"
            org.json.JSONObject r0 = r0.put(r2, r10)
            java.lang.String r1 = "error_type"
            r0.put(r1, r3)
            java.lang.String r4 = "ug_close_bubble_request"
            X.0Uy0 r0 = new X.0Uy0
            r0.<init>()
            r0.LJFF(r2, r10)
            r0.LJFF(r1, r3)
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.LIZ
            java.lang.String r6 = "com.ss.android.ugc.campaign.tech.CoinMonitorHelper"
            java.lang.String r7 = "com.ss.android.ugc.campaign.tech.CoinMonitorHelper"
            java.lang.String r8 = "monitorCloseBubbleRequest"
            java.lang.String r9 = "(Ljava/lang/String;I)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L54:
            java.lang.String r3 = "request_too_often"
            goto L27
        L57:
            java.lang.String r3 = "success"
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1107690ep2.LIZ(int, java.lang.String):void");
    }
}
