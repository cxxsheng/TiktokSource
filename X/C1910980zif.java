package X;

/* renamed from: X.0zif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910980zif<T> extends C1915940zqf<T> {
    public C1910980zif() {
        super(null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        r2.setAccessible(true);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r10, new java.lang.Object[]{null});
     */
    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void setValue(T r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.lang.Class<androidx.lifecycle.LiveData> r9 = androidx.lifecycle.LiveData.class
            java.lang.reflect.Field[] r5 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "superClass.declaredFields"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> L92
            int r4 = r5.length     // Catch: java.lang.Throwable -> L92
            r8 = 0
            r3 = 0
        Lf:
            r7 = 0
            if (r3 >= r4) goto L23
            r2 = r5[r3]     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "mVersion"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L92
            if (r0 != 0) goto L24
            int r3 = r3 + 1
            goto Lf
        L23:
            r2 = r7
        L24:
            r6 = 1
            if (r2 == 0) goto L42
            r2.setAccessible(r6)     // Catch: java.lang.Throwable -> L92
            java.lang.Object r1 = r2.get(r10)     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L92
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L92
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L92
            r2.set(r10, r0)     // Catch: java.lang.Throwable -> L92
        L42:
            java.lang.reflect.Field[] r5 = r9.getDeclaredFields()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "superClass.declaredFields"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> L92
            int r4 = r5.length     // Catch: java.lang.Throwable -> L92
            r3 = 0
        L4d:
            if (r3 >= r4) goto L63
            r2 = r5[r3]     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "mData"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L6f
            r2.setAccessible(r6)     // Catch: java.lang.Throwable -> L92
            r2.set(r10, r11)     // Catch: java.lang.Throwable -> L92
        L63:
            java.lang.reflect.Method[] r5 = r9.getDeclaredMethods()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "superClass.declaredMethods"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> L92
            int r4 = r5.length     // Catch: java.lang.Throwable -> L92
            r3 = 0
            goto L72
        L6f:
            int r3 = r3 + 1
            goto L4d
        L72:
            if (r3 >= r4) goto L90
            r2 = r5[r3]     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "dispatchingValue"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L8d
            r2.setAccessible(r6)     // Catch: java.lang.Throwable -> L92
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L92
            r0[r8] = r7     // Catch: java.lang.Throwable -> L92
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r10, r0)     // Catch: java.lang.Throwable -> L92
            goto L90
        L8d:
            int r3 = r3 + 1
            goto L72
        L90:
            monitor-exit(r10)
            return
        L92:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910980zif.setValue(java.lang.Object):void");
    }

    public C1910980zif(String str, InterfaceC1911230zj4 interfaceC1911230zj4) {
        super(str, interfaceC1911230zj4);
    }
}
