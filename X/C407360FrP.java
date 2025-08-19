package X;

/* renamed from: X.0FrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407360FrP {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r6 = 0
            if (r8 == 0) goto L23
            java.util.List r1 = r8.getSimplePromotions()
        L7:
            if (r1 == 0) goto L21
            int r0 = r1.size()
            if (r0 <= 0) goto L21
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.commerce.model.SimplePromotion r0 = (com.ss.android.ugc.aweme.commerce.model.SimplePromotion) r0
            if (r0 == 0) goto L21
            java.lang.String r7 = r0.getProductId()
        L1c:
            java.lang.String r3 = "shop_id"
            if (r8 == 0) goto L40
            goto L25
        L21:
            r7 = r6
            goto L1c
        L23:
            r1 = r6
            goto L7
        L25:
            com.ss.ugc.aweme.CommerceLabelStruct r0 = r8.commerceBelowLabel     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L40
            org.json.JSONObject r0 = X.C405390FoE.LIZ(r0)     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L40
            java.lang.String r4 = r0.optString(r3, r6)     // Catch: java.lang.Exception -> L34
            goto L41
        L34:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ut.vis23"
            java.lang.String r0 = "bufedi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
        L40:
            r4 = r6
        L41:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r8 == 0) goto L87
            java.lang.String r1 = r8.getAid()
        L4c:
            java.lang.String r0 = "aweme_id"
            r2.putOpt(r0, r1)
            if (r8 == 0) goto L85
            java.lang.String r1 = r8.getAuthorUid()
        L57:
            java.lang.String r0 = "author_id"
            r2.putOpt(r0, r1)
            java.lang.String r0 = "product_id"
            r2.putOpt(r0, r7)
            if (r8 == 0) goto L73
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L73
            long r0 = r0.roomId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r6 = r0.toString()
        L73:
            java.lang.String r0 = "room_id"
            r2.putOpt(r0, r6)
            r2.putOpt(r3, r4)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L85:
            r1 = r6
            goto L57
        L87:
            r1 = r6
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C407360FrP.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
