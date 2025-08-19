package X;

/* renamed from: X.0obC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483510obC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x007b, code lost:
    
        if (r5.equals("warn") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0084, code lost:
    
        if (r5.equals("debug") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a1, code lost:
    
        if (r5.equals("verbose") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0072, code lost:
    
        if (r5.equals("info") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "level"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "function"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "bizKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r3.length()
            int r0 = r0 + 100
            r1.<init>(r0)
            java.lang.String r0 = "["
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r7)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "]"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "builder.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "web_"
            r2.append(r0)
            r2.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            int r0 = r5.hashCode()
            java.lang.String r3 = "host"
            switch(r0) {
                case 3237038: goto L6c;
                case 3641990: goto L75;
                case 95458899: goto L7e;
                case 96784904: goto L87;
                case 351107458: goto L9b;
                default: goto L64;
            }
        L64:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal level!"
            r1.<init>(r0)
            throw r1
        L6c:
            java.lang.String r0 = "info"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            goto La3
        L75:
            java.lang.String r0 = "warn"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            goto La3
        L7e:
            java.lang.String r0 = "debug"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            goto La3
        L87:
            java.lang.String r0 = "error"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            java.lang.Class<X.0obD> r0 = X.InterfaceC1483520obD.class
            X.02Xl r0 = com.bytedance.android.annie.Annie.LJIIIZ(r0, r3)
            X.0obD r0 = (X.InterfaceC1483520obD) r0
            r0.e(r2, r1)
            return
        L9b:
            java.lang.String r0 = "verbose"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
        La3:
            java.lang.Class<X.0obD> r0 = X.InterfaceC1483520obD.class
            X.02Xl r0 = com.bytedance.android.annie.Annie.LJIIIZ(r0, r3)
            X.0obD r0 = (X.InterfaceC1483520obD) r0
            r0.i(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1483510obC.LIZ(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
