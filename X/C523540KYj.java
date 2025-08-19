package X;

/* renamed from: X.0KYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523540KYj extends C0KYM {
    public static final String c = C523540KYj.class.getSimpleName();

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.0KYk] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r19, final com.bytedance.ies.xbridge.XBridgeMethod.Callback r20, com.bytedance.ies.xbridge.XBridgePlatformType r21) {
        /*
            r18 = this;
            java.lang.String r0 = "data"
            r8 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r5 = "url"
            r3 = 0
            java.lang.String r0 = ""
            java.lang.String r9 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r8, r5, r0)
            int r0 = r9.length()
            r7 = 1
            r11 = r20
            r10 = r18
            if (r0 == 0) goto La3
            java.lang.String r1 = "method"
            java.lang.String r0 = ""
            java.lang.String r6 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r8, r1, r0)
            int r0 = r6.length()
            if (r0 == 0) goto La3
            java.lang.String r0 = "body"
            com.bytedance.ies.xbridge.XDynamic r4 = r8.get(r0)
            java.lang.String r1 = "params"
            r0 = 0
            com.bytedance.ies.xbridge.XReadableMap r2 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r8, r1, r0)
            java.lang.String r1 = "header"
            r0 = 0
            com.bytedance.ies.xbridge.XReadableMap r0 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r8, r1, r0)
            X.0KYJ r12 = new X.0KYJ
            r12.<init>()
            r12.LIZ = r9
            r12.LIZIZ = r6
            r12.LIZJ = r4
            r12.LIZLLL = r2
            r12.LJ = r0
            java.lang.String r0 = "addCommonParams"
            boolean r17 = com.bytedance.ies.xbridge.XCollectionsKt.optBoolean(r8, r0, r7)
            X.0KYk r15 = new X.0KYk
            r15.<init>()
            com.bytedance.ies.xbridge.XReadableMap r11 = r12.LJ
            java.lang.Object r4 = r12.LIZJ
            boolean r2 = r4 instanceof com.bytedance.ies.xbridge.XDynamic
            if (r2 != 0) goto L92
            r0 = r3
        L60:
            com.bytedance.ies.xbridge.XDynamic r0 = (com.bytedance.ies.xbridge.XDynamic) r0
            if (r0 == 0) goto L90
            com.bytedance.ies.xbridge.XReadableType r1 = r0.getType()
        L68:
            com.bytedance.ies.xbridge.XReadableType r0 = com.bytedance.ies.xbridge.XReadableType.Map
            if (r1 != r0) goto L8d
            if (r2 != 0) goto L6f
            r4 = r3
        L6f:
            com.bytedance.ies.xbridge.XDynamic r4 = (com.bytedance.ies.xbridge.XDynamic) r4
            if (r4 == 0) goto L8d
            com.bytedance.ies.xbridge.XReadableMap r16 = r4.asMap()
        L77:
            com.bytedance.ies.xbridge.XReadableMap r13 = r12.LIZLLL
            java.lang.String r0 = r12.LIZ
            if (r0 != 0) goto L81
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r3
        L81:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L94
            java.lang.String r0 = "url is empty"
            r15.LIZ(r0, r3)
            return
        L8d:
            r16 = r3
            goto L77
        L90:
            r1 = r3
            goto L68
        L92:
            r0 = r4
            goto L60
        L94:
            java.util.concurrent.ExecutorService r0 = com.bytedance.ies.android.base.runtime.thread.ThreadUtils.LIZIZ()
            X.0KZU r9 = new X.0KZU
            r14 = r21
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r0.execute(r9)
            return
        La3:
            r12 = -3
            r13 = 0
            r15 = 12
            r14 = r13
            r16 = r13
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C523540KYj.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
