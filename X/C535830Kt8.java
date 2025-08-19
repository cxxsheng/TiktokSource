package X;

/* renamed from: X.0Kt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535830Kt8 extends AbstractC1513900pOD {
    public final String b = "sendLog";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r21, com.bytedance.ies.xbridge.XBridgeMethod.Callback r22, com.bytedance.ies.xbridge.XBridgePlatformType r23) {
        /*
            r20 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r13 = r20
            java.lang.Object r5 = r13.provideContext(r0)
            android.content.Context r5 = (android.content.Context) r5
            r14 = r22
            if (r5 == 0) goto L9b
            java.lang.String r1 = "eventName"
            r16 = 0
            r4 = 2
            java.lang.String r0 = ""
            r2 = r21
            java.lang.String r6 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r1, r0)
            java.lang.String r1 = "labelName"
            java.lang.String r0 = ""
            java.lang.String r8 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r1, r0)
            java.lang.String r1 = "extValue"
            boolean r0 = r2.hasKey(r1)
            if (r0 == 0) goto L98
            com.bytedance.ies.xbridge.XDynamic r3 = r2.get(r1)
            com.bytedance.ies.xbridge.XReadableType r0 = r3.getType()
            int[] r1 = X.C526490Ke4.LIZIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L92
            if (r1 == r4) goto L8c
            r0 = 3
            if (r1 != r0) goto L98
            java.lang.String r0 = r3.asString()
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L98
            long r10 = r0.longValue()
        L51:
            java.lang.String r1 = "value"
            java.lang.String r0 = ""
            java.lang.String r9 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r1, r0)
            java.lang.String r1 = "extJson"
            boolean r0 = r2.hasKey(r1)
            if (r0 == 0) goto L86
            com.bytedance.ies.xbridge.XReadableMap r0 = r2.getMap(r1)
            if (r0 == 0) goto L86
            org.json.JSONObject r12 = new org.json.JSONObject
            java.util.Map r0 = r0.toMap()
            r12.<init>(r0)
        L70:
            com.bytedance.ies.android.base.runtime.depend.IAppLogDepend r4 = X.C1544500qBZ.LIZIZ
            if (r4 == 0) goto L79
            java.lang.String r7 = "umeng"
            r4.onEventV1(r5, r6, r7, r8, r9, r10, r12)
        L79:
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            r17 = 4
            r18 = r16
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onSuccess$default(r13, r14, r15, r16, r17, r18)
            return
        L86:
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            goto L70
        L8c:
            double r0 = r3.asDouble()
            long r10 = (long) r0
            goto L51
        L92:
            int r0 = r3.asInt()
            long r10 = (long) r0
            goto L51
        L98:
            r10 = 0
            goto L51
        L9b:
            r15 = 0
            java.lang.String r16 = "context is missing"
            r17 = 0
            r18 = 8
            r19 = r17
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C535830Kt8.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
