package X;

/* renamed from: X.026s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5771026s {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r5 != null) goto L33;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(android.net.Uri r11, java.util.List<java.lang.String> r12) {
        /*
            boolean r0 = r11.isHierarchical()
            if (r0 == 0) goto L32
            java.lang.String r0 = r11.toString()
            android.net.Uri r3 = android.net.Uri.parse(r0)
        Le:
            java.lang.String r0 = "finalUri"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            java.lang.String r1 = r3.getScheme()
            java.lang.String r0 = "http"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            r0 = r0 ^ 1
            r7 = 0
            if (r0 == 0) goto L34
            java.lang.String r1 = r3.getScheme()
            java.lang.String r0 = "https"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L34
            return r7
        L32:
            r3 = r11
            goto Le
        L34:
            java.lang.String r5 = r3.getHost()
            if (r5 == 0) goto Lf1
            java.lang.String r6 = r3.getEncodedAuthority()
            if (r6 == 0) goto Lf1
            r4 = 0
            r3 = 0
        L42:
            int r0 = r6.length()
            if (r4 >= r0) goto L55
            char r1 = r6.charAt(r4)
            r0 = 64
            if (r1 != r0) goto L52
            int r3 = r3 + 1
        L52:
            int r4 = r4 + 1
            goto L42
        L55:
            r10 = 0
            if (r3 <= r2) goto L87
            java.lang.String r5 = r11.getEncodedAuthority()
            if (r5 == 0) goto Lf0
            r6 = 64
            r9 = 6
            r8 = r7
            int r4 = kotlin.text.StringsKt.lastIndexOf$default(r5, r6, r7, r8, r9, r10)
            int r0 = r5.length()
            int r3 = r0 + (-1)
        L6c:
            if (r3 < 0) goto Le4
            char r1 = r5.charAt(r3)
            r0 = 58
            if (r0 != r1) goto Ld9
            int r0 = r4 + 1
            java.lang.String r1 = r5.substring(r0, r3)
            java.lang.String r0 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
        L81:
            java.lang.String r5 = android.net.Uri.decode(r1)
            if (r5 == 0) goto Lf0
        L87:
            r1 = 92
            r4 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r1, r7, r4, r10)
            if (r0 == 0) goto L94
            java.lang.String r5 = kotlin.text.StringsKt.substringBefore$default(r5, r1, r10, r4, r10)
        L94:
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.util.Iterator r6 = r12.iterator()
        L9a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lf1
            java.lang.Object r3 = r6.next()
            java.lang.String r3 = (java.lang.String) r3
            int r0 = r3.length()
            if (r0 == 0) goto L9a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r0 == 0) goto Lb3
            return r2
        Lb3:
            java.lang.String r0 = "."
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r0, r7, r4, r10)
            if (r0 == 0) goto Lc2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r3, r7, r4, r10)
            if (r0 == 0) goto L9a
            return r2
        Lc2:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 46
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r7, r4, r10)
            if (r0 == 0) goto L9a
            return r2
        Ld9:
            r0 = 48
            if (r1 < r0) goto Le4
            r0 = 57
            if (r1 > r0) goto Le4
            int r3 = r3 + (-1)
            goto L6c
        Le4:
            int r0 = r4 + 1
            java.lang.String r1 = r5.substring(r0)
            java.lang.String r0 = "(this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            goto L81
        Lf0:
            return r7
        Lf1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5771026s.LIZ(android.net.Uri, java.util.List):boolean");
    }
}
