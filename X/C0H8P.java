package X;

/* renamed from: X.0H8P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8P {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<android.util.Pair<java.lang.Long, java.lang.Long>> LIZ() {
        /*
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r8 = 0
            r7 = 0
        L7:
            int r0 = X.C0H8Q.LIZ()
            if (r7 >= r0) goto L69
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "/sys/devices/system/cpu/cpu"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = "/cpufreq/scaling_available_frequencies"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = X.C0H8G.LIZIZ(r0)
            if (r0 == 0) goto L67
            java.lang.String r2 = r0.trim()
            java.lang.String r1 = " "
            int r0 = r2.indexOf(r1)
            int r1 = r2.lastIndexOf(r1)
            if (r0 <= 0) goto L67
            if (r1 <= 0) goto L67
            java.lang.String r0 = r2.substring(r8, r0)
            java.lang.String r0 = r0.trim()
            long r5 = X.C0H8N.LIZIZ(r0)
            int r0 = r1 + 1
            java.lang.String r0 = r2.substring(r0)
            java.lang.String r0 = r0.trim()
            long r3 = X.C0H8N.LIZIZ(r0)
            android.util.Pair r2 = new android.util.Pair
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r2.<init>(r1, r0)
        L61:
            r9.add(r2)
            int r7 = r7 + 1
            goto L7
        L67:
            r2 = 0
            goto L61
        L69:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H8P.LIZ():java.util.List");
    }
}
