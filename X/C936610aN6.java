package X;

/* renamed from: X.0aN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936610aN6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[PHI: r0 r9
      0x009a: PHI (r0v28 com.bytedance.android.livesdk.user.IMiddlewareUserCenter) = 
      (r0v19 com.bytedance.android.livesdk.user.IMiddlewareUserCenter)
      (r0v30 com.bytedance.android.livesdk.user.IMiddlewareUserCenter)
     binds: [B:36:0x0098, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:36:0x0098, B:34:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(long r13, com.bytedance.android.live.base.model.user.IBaseUser r15, java.lang.String r16) {
        /*
            java.lang.String r0 = "origin"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "anchor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            android.net.Uri r6 = android.net.Uri.parse(r1)
            if (r6 == 0) goto L2c
            java.lang.String r0 = r6.getScheme()
            if (r0 == 0) goto L1f
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            return r1
        L1f:
            java.lang.String r0 = r6.getHost()
            if (r0 == 0) goto L2c
            int r0 = r0.length()
            if (r0 != 0) goto L2c
            return r1
        L2c:
            android.net.Uri$Builder r0 = r6.buildUpon()
            android.net.Uri$Builder r3 = r0.clearQuery()
            java.util.Set r1 = r6.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r12 = r1.iterator()
        L41:
            boolean r0 = r12.hasNext()
            java.lang.String r4 = "toString(...)"
            if (r0 == 0) goto Lf3
            java.lang.Object r5 = r12.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = r6.getQueryParameter(r5)
            if (r1 == 0) goto L41
            int r0 = r1.length()
            if (r0 <= 0) goto L41
            java.lang.String r0 = "url"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Le6
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r10 = r15.getIdString()
            java.lang.String r7 = r15.getSecUid()
            java.lang.String r8 = ""
            if (r7 != 0) goto L79
            r7 = r8
        L79:
            java.lang.String r2 = r15.getNickName()
            if (r2 != 0) goto L80
            r2 = r8
        L80:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto Le4
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L96
            java.lang.String r9 = r0.getCurrentUserIdStr()
            if (r9 != 0) goto L9a
        L96:
            java.lang.String r9 = "0"
            if (r0 == 0) goto La1
        L9a:
            java.lang.String r0 = r0.getSecUserId(r9)
            if (r0 == 0) goto La1
            r8 = r0
        La1:
            android.net.Uri$Builder r11 = r1.buildUpon()
            java.lang.String r1 = "room_id"
            java.lang.String r0 = java.lang.String.valueOf(r13)
            android.net.Uri$Builder r1 = r11.appendQueryParameter(r1, r0)
            java.lang.String r0 = "anchor_id"
            r10.toString()
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r10)
            java.lang.String r0 = "user_id"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r9)
            java.lang.String r0 = "sec_user_id"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r8)
            java.lang.String r0 = "sec_anchor_id"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r7)
            java.lang.String r0 = "anchor_name"
            android.net.Uri$Builder r2 = r1.appendQueryParameter(r0, r2)
            java.lang.String r1 = "dark_mode"
            java.lang.String r0 = "1"
            android.net.Uri$Builder r0 = r2.appendQueryParameter(r1, r0)
            java.lang.String r1 = r0.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
        Ldf:
            r3.appendQueryParameter(r5, r1)
            goto L41
        Le4:
            r0 = 0
            goto L96
        Le6:
            java.lang.String r0 = "fallback_url"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ldf
            java.lang.String r1 = LIZ(r13, r15, r1)
            goto Ldf
        Lf3:
            java.lang.String r1 = "group_apply_enter_from"
            java.lang.String r0 = "live"
            r3.appendQueryParameter(r1, r0)
            java.lang.String r1 = "group_apply_enter_method"
            java.lang.String r0 = "click_group_list"
            r3.appendQueryParameter(r1, r0)
            java.lang.String r1 = "group_apply_room_id"
            java.lang.String r0 = java.lang.String.valueOf(r13)
            r3.appendQueryParameter(r1, r0)
            java.lang.String r0 = r3.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C936610aN6.LIZ(long, com.bytedance.android.live.base.model.user.IBaseUser, java.lang.String):java.lang.String");
    }
}
