package X;

/* renamed from: X.0uzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729070uzG implements InterfaceC1729480uzv {
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, "2") != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a A[PHI: r2
      0x007a: PHI (r2v6 com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) = 
      (r2v4 com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent)
      (r2v7 com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent)
     binds: [B:23:0x0051, B:19:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1729480uzv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C1729490uzw r9) {
        /*
            r8 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = X.C1729080uzH.LIZ
            r7 = 0
            if (r0 != 0) goto Lb
            return r7
        Lb:
            com.bytedance.im.core.model.Message r1 = r9.LIZ
            X.0v5G r0 = X.C1732790v5G.LIZ
            r0.getClass()
            java.lang.String r2 = X.C1732790v5G.LJFF(r1)
            r1 = 1
            if (r2 == 0) goto L94
            int r0 = r2.length()
            if (r0 == 0) goto L94
            java.lang.Long r6 = kotlin.text.StringsKt.toLongOrNull(r2)
            if (r6 == 0) goto L93
            r6.longValue()
            long r4 = java.lang.System.currentTimeMillis()
            com.bytedance.im.core.model.Message r1 = r9.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.PineappleRedPacketSetting.LIZ()
            if (r0 == 0) goto L81
            r3 = 0
            if (r1 == 0) goto L7f
            java.lang.Object r2 = r1.getContentObj()
        L3b:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r2
            if (r2 != 0) goto L7a
        L43:
            if (r1 == 0) goto L78
            java.lang.String r1 = r1.getContent()
        L49:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.class
            java.lang.Object r2 = X.C0K4F.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r2
            if (r2 != 0) goto L7a
            r1 = r3
        L54:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6a
            if (r2 == 0) goto L62
            java.lang.String r3 = r2.getPineapple()
        L62:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L81
        L6a:
            long r0 = r6.longValue()
            long r4 = r4 - r0
            r1 = 300000(0x493e0, double:1.482197E-318)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L77
            r7 = 1
        L77:
            return r7
        L78:
            r1 = r3
            goto L49
        L7a:
            java.lang.String r1 = r2.getPineapple()
            goto L54
        L7f:
            r2 = r3
            goto L3b
        L81:
            long r0 = r6.longValue()
            long r4 = r4 - r0
            int r0 = X.C1729080uzH.LIZIZ
            int r0 = r0 * 60
            int r0 = r0 * 1000
            long r1 = (long) r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L92
            r7 = 1
        L92:
            return r7
        L93:
            return r1
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729070uzG.LIZ(X.0uzw):boolean");
    }
}
