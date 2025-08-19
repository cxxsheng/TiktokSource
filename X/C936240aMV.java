package X;

import java.util.HashMap;

/* renamed from: X.0aMV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936240aMV {
    public static final HashMap<String, Long> LIZ = new HashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.lang.Long> LIZ(android.content.Context r7) {
        /*
            int r3 = android.os.Process.myPid()
            if (r7 == 0) goto L2c
            r0 = 1
            int[] r2 = new int[r0]
            r1 = 0
            r2[r1] = r3
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            if (r0 == 0) goto L2c
            android.os.Debug$MemoryInfo[] r0 = r0.getProcessMemoryInfo(r2)
            if (r0 == 0) goto L2c
            r3 = r0[r1]
        L1e:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            if (r3 == 0) goto Lce
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 23
            if (r1 <= r0) goto Lce
            goto L2e
        L2c:
            r3 = 0
            goto L1e
        L2e:
            java.lang.String r2 = "mem_summary_java_heap"
            java.lang.String r0 = "summary.java-heap"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            r6 = 1024(0x400, double:5.06E-321)
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            java.lang.String r2 = "mem_summary_native_heap"
            java.lang.String r0 = "summary.native-heap"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            java.lang.String r2 = "mem_summary_code"
            java.lang.String r0 = "summary.code"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            java.lang.String r2 = "mem_summary_stack"
            java.lang.String r0 = "summary.stack"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            java.lang.String r2 = "mem_summary_private_other"
            java.lang.String r0 = "summary.private-other"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            java.lang.String r2 = "mem_summary_system"
            java.lang.String r0 = "summary.system"
            java.lang.String r0 = r3.getMemoryStat(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> La9
            long r0 = r0 * r6
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> La9
            r5.put(r2, r0)     // Catch: java.lang.NumberFormatException -> La9
            return r5
        La9:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.pe.mem8"
            java.lang.String r2 = "memoryInfo2Map"
            java.lang.String r1 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "memInfo2Map: "
            r1.append(r0)
            java.lang.String r0 = r4.toString()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MemoryUtils"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        Lce:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C936240aMV.LIZ(android.content.Context):java.util.Map");
    }
}
