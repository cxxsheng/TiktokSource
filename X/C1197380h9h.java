package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0h9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197380h9h {
    public static final C1197380h9h LIZ = new C1197380h9h();

    public static int LIZIZ(String str) {
        try {
            if (str != null) {
                return Integer.parseInt(str);
            }
            Result.m1866constructorimpl(null);
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.mas2.sea17", "str2tint3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel r6) {
        /*
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            if (r6 == 0) goto L45
            java.util.List r0 = r6.al1()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L45
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> L4d
        L11:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L47
            java.lang.Object r4 = r6.next()     // Catch: java.lang.Throwable -> L4d
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r4 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder) r4     // Catch: java.lang.Throwable -> L4d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4d
            r3.<init>()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = "time"
            X.0h9f r0 = r4.b     // Catch: java.lang.Throwable -> L4d
            java.lang.Long r0 = r0.LJI     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L42
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L4d
        L2e:
            r3.put(r2, r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r1 = "query"
            X.0h9f r0 = r4.b     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = r0.LJIILJJIL     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L3b
            java.lang.String r0 = ""
        L3b:
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L4d
            r5.put(r3)     // Catch: java.lang.Throwable -> L4d
            goto L11
        L42:
            r0 = 0
            goto L2e
        L45:
            r0 = 0
            goto L49
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4d
        L49:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4d
            return r5
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.mas2.sea17"
            java.lang.String r2 = "gmashisd"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197380h9h.LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel):org.json.JSONArray");
    }
}
