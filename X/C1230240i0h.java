package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230240i0h {
    public static final void LJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public static final SearchEnterParam LIZJ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return C1168140gOX.LJIJJLI(fragmentActivity);
    }

    public static final int LIZ(Aweme aweme) {
        int iIntValue;
        if (aweme != null) {
            Integer num = (Integer) aweme.getOtherParam("C2_CARD_RECOMMEND_RANK");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return iIntValue + 1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L27
            java.lang.String r4 = r6.getExtra()
        L7:
            java.lang.String r3 = "search_dual_params"
            if (r6 == 0) goto L25
            org.json.JSONObject r0 = r6.getExtraInfoJson()
            if (r0 == 0) goto L25
            java.lang.String r1 = r0.optString(r3)
            if (r1 == 0) goto L25
            int r0 = r1.length()
            if (r0 <= 0) goto L23
            r0 = 1
        L1e:
            if (r0 == 0) goto L25
        L20:
            if (r1 == 0) goto L29
            return r1
        L23:
            r0 = 0
            goto L1e
        L25:
            r1 = r5
            goto L20
        L27:
            r4 = r5
            goto L7
        L29:
            if (r6 == 0) goto L36
            com.ss.ugc.aweme.RecommendReasonData r0 = r6.recommendReasonData
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.reson
        L31:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            goto L38
        L36:
            r0 = r5
            goto L31
        L38:
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L56
            r1.<init>()     // Catch: java.lang.Exception -> L56
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r1 = r1.fromJson(r4, r0)     // Catch: java.lang.Exception -> L56
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Exception -> L56
            boolean r0 = r1.has(r3)     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L55
            com.google.gson.JsonObject r1 = r1.getAsJsonObject(r3)     // Catch: java.lang.Exception -> L56
            java.lang.String r0 = "recall_reason"
            r1.addProperty(r0, r2)     // Catch: java.lang.Exception -> L56
            return r1
        L55:
            return r5
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.hub1.f.ut.HubbleSearchUtilsKt"
            java.lang.String r0 = "getSearchDualParams"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1230240i0h.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.Object");
    }

    public static final String LIZLLL(Aweme aweme) {
        boolean z;
        String asString;
        if (aweme == null) {
            return "";
        }
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(strLIZIZ, JsonObject.class);
            if (!jsonObject.has("impr_id")) {
                asString = "";
            } else {
                asString = jsonObject.get("impr_id").getAsString();
            }
            Intrinsics.checkNotNull(asString);
            return asString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.ut.HubbleSearchUtilsKt", "getUniquePageId", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
