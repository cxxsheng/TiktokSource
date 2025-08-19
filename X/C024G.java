package X;

import java.util.LinkedHashMap;

/* renamed from: X.024G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C024G {
    public final LinkedHashMap<Long, Integer> LIZ = new LinkedHashMap<>();
    public int LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r17 = this;
            r0 = r17
            java.util.LinkedHashMap<java.lang.Long, java.lang.Integer> r0 = r0.LIZ
            java.util.Set r1 = r0.keySet()
            java.lang.String r0 = "id2Index.keys"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.isEmpty()
            java.lang.String r7 = ""
            if (r0 == 0) goto L16
            return r7
        L16:
            int r0 = r1.size()
            long[] r5 = new long[r0]
            java.util.Iterator r4 = r1.iterator()
            r12 = 0
            r3 = 0
        L22:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            int r0 = r3 + 1
            r5[r3] = r1
            r3 = r0
            goto L22
        L38:
            java.lang.String[] r6 = com.bytedance.jarvis.stacktrace.JavaStack.LIZJ(r5)     // Catch: java.lang.Throwable -> L7b
            if (r6 == 0) goto L7a
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7b
            r8.<init>()     // Catch: java.lang.Throwable -> L7b
            int r5 = r6.length     // Catch: java.lang.Throwable -> L7b
            r4 = 0
        L45:
            if (r4 >= r5) goto L69
            r3 = r6[r4]     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L60
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L7b
            r2 = 1
            if (r0 <= 0) goto L54
            r0 = 1
            goto L55
        L54:
            r0 = 0
        L55:
            if (r0 == 0) goto L60
            char r1 = r3.charAt(r12)     // Catch: java.lang.Throwable -> L7b
            r0 = 60
            if (r1 == r0) goto L60
            goto L61
        L60:
            r2 = 0
        L61:
            if (r2 == 0) goto L66
            r8.add(r3)     // Catch: java.lang.Throwable -> L7b
        L66:
            int r4 = r4 + 1
            goto L45
        L69:
            java.lang.String r9 = "\n"
            r10 = 0
            r15 = 62
            r11 = r10
            r13 = r10
            r14 = r10
            r16 = r10
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L7a
            return r0
        L7a:
            return r7
        L7b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.sca8.big3.MethodMapping"
            java.lang.String r0 = "genMapping"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C024G.LIZ():java.lang.String");
    }
}
