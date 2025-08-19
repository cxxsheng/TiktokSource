package X;

/* renamed from: X.0jQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284800jQh {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public StackTraceElement[] LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r9 = this;
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"start\":"
            r4.append(r0)
            long r0 = r9.LIZ
            r4.append(r0)
            java.lang.String r0 = ",\"end\":"
            r4.append(r0)
            long r0 = r9.LIZIZ
            r4.append(r0)
            java.lang.String r0 = ",\"parcel_size\":"
            r4.append(r0)
            long r0 = r9.LIZJ
            r4.append(r0)
            java.lang.String r0 = ",\"cost_millis\":"
            r4.append(r0)
            long r2 = r9.LIZIZ
            long r0 = r9.LIZ
            long r2 = r2 - r0
            r4.append(r2)
            java.lang.String r0 = ",\"java_stack\":\""
            r4.append(r0)
            java.lang.StackTraceElement[] r0 = r9.LIZLLL
            java.util.List<X.0jQh> r1 = com.bytedance.monitor.collector.BinderMonitor.LJFF
            r5 = 0
            if (r0 == 0) goto L62
            int r1 = r0.length
            if (r1 == 0) goto L71
            r3 = 0
        L3f:
            int r1 = r0.length
            if (r3 >= r1) goto L53
            r1 = r0[r3]
            java.lang.String r2 = "saveBinderInfo"
            java.lang.String r1 = r1.getMethodName()
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L54
            int r3 = r3 + 1
            goto L3f
        L53:
            r3 = 0
        L54:
            int r2 = r3 + 1
            int r1 = r0.length
            if (r2 > r1) goto L71
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOfRange(r0, r2, r1)
            java.lang.StackTraceElement[] r0 = (java.lang.StackTraceElement[]) r0
            if (r0 != 0) goto L71
        L62:
            java.lang.String r0 = "Invalid Stack\n"
        L64:
            r4.append(r0)
            java.lang.String r0 = "\"}"
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            return r0
        L71:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r3 = r0.length
            r2 = 0
        L78:
            if (r5 >= r3) goto Lc5
            r8 = r0[r5]
            int r2 = r2 + 1
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "\\tat "
            r7.append(r1)
            java.lang.String r1 = r8.getClassName()
            r7.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r7)
            r6.append(r1)
            java.lang.String r1 = "."
            r6.append(r1)
            java.lang.String r1 = r8.getMethodName()
            r6.append(r1)
            java.lang.String r1 = "("
            r6.append(r1)
            java.lang.String r1 = r8.getFileName()
            r6.append(r1)
            java.lang.String r1 = ":"
            r6.append(r1)
            int r1 = r8.getLineNumber()
            r6.append(r1)
            java.lang.String r1 = ")\\n"
            r6.append(r1)
            r1 = 40
            if (r2 > r1) goto Lc5
            int r5 = r5 + 1
            goto L78
        Lc5:
            java.lang.String r0 = r6.toString()
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284800jQh.toString():java.lang.String");
    }
}
