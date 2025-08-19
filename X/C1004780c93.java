package X;

import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004780c93 {
    public static final InterfaceC1004960c9L LIZIZ(C1021060cZJ c1021060cZJ) {
        InterfaceC1005380cA1 interfaceC1005380cA1;
        C1013470cN4 c1013470cN4;
        Intrinsics.checkNotNullParameter(c1021060cZJ, "<this>");
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
        if (msgReachGlobalContextLIZ != null && (c1013470cN4 = msgReachGlobalContextLIZ.LIZIZ) != null) {
            interfaceC1005380cA1 = c1013470cN4.LJII;
        } else {
            interfaceC1005380cA1 = null;
        }
        if (!(interfaceC1005380cA1 instanceof InterfaceC1004960c9L)) {
            return null;
        }
        return (InterfaceC1004960c9L) interfaceC1005380cA1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012 A[PHI: r1
      0x0012: PHI (r1v12 com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct) = 
      (r1v5 com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct)
      (r1v10 com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct)
      (r1v13 com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct)
     binds: [B:42:0x00a8, B:20:0x0047, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct LIZ(X.C1021060cZJ r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0c9L r0 = LIZIZ(r7)
            r5 = 1
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r1 = r0.LIZLLL()
            if (r1 == 0) goto L36
        L12:
            java.lang.Integer r3 = r1.getBubbleAction()
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction r0 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE
            int r2 = r0.getValue()
            if (r3 == 0) goto L34
            int r0 = r3.intValue()
            if (r0 != r2) goto L34
            int r0 = r1.getNotDotUndertake()
            if (r0 == r5) goto L34
            boolean r0 = X.C1021550ca6.LIZ(r7)
            if (r0 == 0) goto L34
        L30:
            r1.setDotAfterBubbleDismiss(r5)
        L33:
            return r1
        L34:
            r5 = 0
            goto L30
        L36:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.LJIIIIZZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.String r3 = "CLIENT_PARAMS_KEY_GENERAL_BUBBLE_STRUCT"
            java.lang.Object r1 = r0.get(r3)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct
            r6 = 0
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r1 = (com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct) r1
            if (r1 == 0) goto L4a
            goto L12
        L4a:
            java.lang.String r0 = r7.LIZJ     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L74
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r0 = "dsl"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L8b
        L59:
            com.google.gson.Gson r1 = X.C1005190c9i.LIZ()     // Catch: java.lang.Throwable -> L8b
            java.lang.Class<com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct> r0 = com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L8b
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r1 = (com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct) r1     // Catch: java.lang.Throwable -> L8b
            com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r0 = X.C1007780cDt.LIZ(r7)     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L7b
            X.0cN4 r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L7b
            java.lang.String r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L7b
            goto L76
        L74:
            r2 = r6
            goto L59
        L76:
            if (r1 == 0) goto L7b
            r1.setSource(r0)     // Catch: java.lang.Throwable -> L8b
        L7b:
            r0 = 2
            r1.setBlockStage(r0)     // Catch: java.lang.Throwable -> L8b
            r1.setFromMsgReach(r5)     // Catch: java.lang.Throwable -> L8b
            java.util.Map<java.lang.String, java.lang.Object> r0 = r7.LJIIIIZZ     // Catch: java.lang.Throwable -> L8b
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L8b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8b
            goto L9e
        L8b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.not1.bot34.GroupBuyMsgReachClientKt"
            java.lang.String r0 = "getDslStruct"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L9e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto La5
            r6 = r1
        La5:
            r1 = r6
            com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r1 = (com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct) r1
            if (r1 == 0) goto L33
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004780c93.LIZ(X.0cZJ):com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct");
    }
}
