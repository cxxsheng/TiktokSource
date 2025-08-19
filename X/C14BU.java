package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.14BU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14BU {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = 1
            r6 = 0
            r5 = 0
            if (r8 == 0) goto L32
            java.util.List r0 = r8.getCommerceConfigDataList()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L32
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L55
            r4.<init>()     // Catch: java.lang.Exception -> L55
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> L55
        L14:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L33
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L55
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.CommerceConfigData r0 = (com.ss.android.ugc.aweme.feed.model.CommerceConfigData) r0     // Catch: java.lang.Exception -> L55
            int r1 = r0.getType()     // Catch: java.lang.Exception -> L55
            r0 = 25
            if (r1 != r0) goto L2b
            r0 = 1
            goto L2c
        L2b:
            r0 = 0
        L2c:
            if (r0 == 0) goto L14
            r4.add(r2)     // Catch: java.lang.Exception -> L55
            goto L14
        L32:
            r4 = r5
        L33:
            if (r4 == 0) goto L3c
            boolean r0 = r4.isEmpty()     // Catch: java.lang.Exception -> L55
            if (r0 != 0) goto L3c
            r7 = 0
        L3c:
            if (r7 != 0) goto L61
            java.lang.Object r0 = r4.get(r6)     // Catch: java.lang.Exception -> L55
            com.ss.android.ugc.aweme.feed.model.CommerceConfigData r0 = (com.ss.android.ugc.aweme.feed.model.CommerceConfigData) r0     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = r0.getData()     // Catch: java.lang.Exception -> L55
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg> r0 = com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L55
            com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg r0 = (com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg) r0     // Catch: java.lang.Exception -> L55
            java.util.List r0 = r0.getLokiComponent()     // Catch: java.lang.Exception -> L55
            return r0
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.f.lok.lok2"
            java.lang.String r2 = "lokiDataFromUniversalEffect"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14BU.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    public static String LIZ(Aweme aweme, String str) {
        AnchorInfo anchorInfo;
        String extra;
        Object objCreateFailure;
        if (!AnonymousClass1469.LIZIZ(aweme, str) && aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                objCreateFailure = new JSONObject(extra);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.lok2", "lokdfanci", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && jSONObject.optBoolean("is_new_style") && jSONObject.has("loki_component")) {
                Object objOptJSONObject = jSONObject.optJSONObject("loki_component");
                if (objOptJSONObject == null) {
                    objOptJSONObject = jSONObject.optString("loki_component");
                }
                String string = objOptJSONObject.toString();
                if (!StringUtilKt.isNotNullOrEmpty(string)) {
                    string = null;
                }
                if (string != null) {
                    return string;
                }
            }
        }
        return null;
    }
}
