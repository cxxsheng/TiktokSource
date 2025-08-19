package X;

import com.ss.android.ugc.aweme.teen.protection.api.TimeLockApi;

/* renamed from: X.0kDC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314870kDC {
    public static final TimeLockApi LIZ;

    static {
        TimeLockApi.LIZ.getClass();
        LIZ = C1311860k8L.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab A[PHI: r5
      0x00ab: PHI (r5v1 org.json.JSONArray) = (r5v0 org.json.JSONArray), (r5v3 org.json.JSONArray) binds: [B:14:0x0054, B:25:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final int r26, final long r27, java.util.List r29, kotlin.jvm.functions.Function2 r30, int r31) throws org.json.JSONException {
        /*
            r25 = r30
            r1 = r29
            r0 = r31 & 4
            if (r0 == 0) goto La8
            r6 = 1
        L9:
            r0 = r31 & 8
            r5 = 0
            if (r0 == 0) goto Lf
            r1 = r5
        Lf:
            r0 = r31 & 16
            if (r0 == 0) goto L15
            r25 = r5
        L15:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start update server record, scene: "
            r4.append(r0)
            r14 = r26
            r4.append(r14)
            java.lang.String r0 = ", duration: "
            r4.append(r0)
            r2 = r27
            r4.append(r2)
            java.lang.String r0 = ", clearLocalCache:"
            r4.append(r0)
            r4.append(r6)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r0 = "TeenTimeLock"
            com.ss.android.agilelogger.ALog.i(r0, r4)
            long r23 = android.os.SystemClock.elapsedRealtime()
            boolean r19 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIJI()
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r19 == 0) goto La5
            java.util.TimeZone r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIIJJI()
            int r20 = r0.getRawOffset()
            int r20 = r20 / r4
        L54:
            if (r1 == 0) goto Lab
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r7.<init>(r0)
            java.util.Iterator r13 = r1.iterator()
        L6a:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r10 = r13.next()
            kotlin.Pair r10 = (kotlin.Pair) r10
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.Object r0 = r10.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r11 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r11
            java.lang.String r9 = "start_time_sec"
            r8.put(r9, r0)
            java.lang.Object r0 = r10.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r0 = r0 / r11
            java.lang.String r9 = "end_time_sec"
            r8.put(r9, r0)
            org.json.JSONArray r0 = r5.put(r8)
            r7.add(r0)
            goto L6a
        La5:
            r20 = 0
            goto L54
        La8:
            r6 = 0
            goto L9
        Lab:
            r22 = 0
            goto Lc4
        Lae:
            X.0kDD r0 = X.C1314890kDE.LIZ()
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto Lc2
            long r9 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJ()
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 != 0) goto Lab
        Lc2:
            r22 = 1
        Lc4:
            com.ss.android.ugc.aweme.teen.protection.api.TimeLockApi r13 = X.C1314870kDC.LIZ
            long r15 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJ
            long r0 = (long) r4
            long r15 = r15 / r0
            long r17 = r2 / r0
            r21 = r5
            io.reactivex.Observable r1 = r13.updateServerRecord(r14, r15, r17, r19, r20, r21, r22)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.0kD7 r0 = new X.0kD7
            r21 = r0
            r22 = r6
            r26 = r14
            r27 = r2
            r21.<init>()
            r1.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1314870kDC.LIZ(int, long, java.util.List, kotlin.jvm.functions.Function2, int):void");
    }
}
