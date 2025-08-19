package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.08Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124808Dz {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final String LIZIZ = "show_timer_task_stop_hint";

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019 A[Catch: JsonSyntaxException -> 0x0046, PHI: r5
      0x0019: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {JsonSyntaxException -> 0x0046, blocks: (B:5:0x0006, B:7:0x0010, B:11:0x0019, B:13:0x001f, B:14:0x0023), top: B:22:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: JsonSyntaxException -> 0x0046, PHI: r5
      0x001f: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:10:0x0017, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {JsonSyntaxException -> 0x0046, blocks: (B:5:0x0006, B:7:0x0010, B:11:0x0019, B:13:0x001f, B:14:0x0023), top: B:22:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2046107tA LIZ(java.lang.String r7) {
        /*
            java.lang.String r6 = ""
            r4 = 0
            if (r7 != 0) goto L6
            return r4
        L6:
            java.lang.Class<X.07tA> r0 = X.C2046107tA.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r7, r0)     // Catch: com.google.gson.JsonSyntaxException -> L46
            X.07tA r0 = (X.C2046107tA) r0     // Catch: com.google.gson.JsonSyntaxException -> L46
            if (r0 == 0) goto L16
            java.lang.String r5 = r0.LIZIZ()     // Catch: com.google.gson.JsonSyntaxException -> L46
            if (r5 != 0) goto L19
        L16:
            r5 = r6
            if (r0 == 0) goto L1f
        L19:
            java.util.List r3 = r0.LIZ()     // Catch: com.google.gson.JsonSyntaxException -> L46
            if (r3 != 0) goto L23
        L1f:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()     // Catch: com.google.gson.JsonSyntaxException -> L46
        L23:
            java.lang.String r2 = "PlayletLuckyTaskComponent"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.lang.String r0 = "task scene id="
            r1.append(r0)     // Catch: com.google.gson.JsonSyntaxException -> L46
            r1.append(r5)     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.lang.String r0 = ", task playlet type="
            r1.append(r0)     // Catch: com.google.gson.JsonSyntaxException -> L46
            r1.append(r3)     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: com.google.gson.JsonSyntaxException -> L46
            com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: com.google.gson.JsonSyntaxException -> L46
            X.07tA r0 = new X.07tA     // Catch: com.google.gson.JsonSyntaxException -> L46
            r0.<init>(r5, r3)     // Catch: com.google.gson.JsonSyntaxException -> L46
            return r0
        L46:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ut.pla86"
            java.lang.String r2 = "paluc1tap"
            java.lang.String r1 = "com/google/gson/JsonSyntaxException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "task_params"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = r5.getMessage()
            if (r0 == 0) goto L6a
            r6 = r0
        L6a:
            java.lang.String r0 = "error_msg"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)
            r0 = 1
            r2[r0] = r1
            java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.lang.String r1 = "initLuckyTaskParams"
            java.lang.String r0 = "playlet_lucky_task_params_error"
            X.C1695430u70.LJI(r4, r0, r1, r3, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2124808Dz.LIZ(java.lang.String):X.07tA");
    }
}
