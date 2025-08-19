package X;

/* renamed from: X.0OY7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OY7 {
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[PHI: r7
      0x00be: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:50:0x00bb, B:37:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r8, java.util.List r9) {
        /*
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.enableLiveUrlRedirect()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L10
            return r8
        L10:
            java.lang.String r2 = X.C0OYD.LIZ
            r6 = 0
            if (r2 == 0) goto Lec
            int r0 = r2.length()
            if (r0 == 0) goto Lec
            r1 = 2
            r4 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r2, r6, r1, r4)
            if (r0 == 0) goto Lec
            int r0 = r2.length()
            java.lang.String r3 = r8.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.util.List r5 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getNetworkAPIEnableRedirectList()
            if (r5 == 0) goto L5d
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L5d
            java.lang.String r0 = "/"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r0, r6, r1, r4)
            if (r0 == 0) goto L4c
            r0 = r3
        L45:
            boolean r0 = r5.contains(r0)
            if (r0 != 0) goto L5d
            return r8
        L4c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 47
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L45
        L5d:
            if (r9 == 0) goto Lc2
            java.util.Iterator r6 = r9.iterator()
        L63:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.12kK r0 = (X.C19884512kK) r0
            java.lang.String r1 = r0.a
            java.lang.String r0 = "room_id"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
        L7a:
            X.12kK r5 = (X.C19884512kK) r5
            if (r5 == 0) goto Lba
            java.lang.String r7 = r5.b
        L80:
            java.util.Iterator r6 = r9.iterator()
        L84:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.12kK r0 = (X.C19884512kK) r0
            java.lang.String r1 = r0.a
            java.lang.String r0 = "container_room_id"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L84
        L9b:
            X.12kK r5 = (X.C19884512kK) r5
            if (r5 == 0) goto Lbe
            java.lang.String r1 = r5.b
        La1:
            if (r7 == 0) goto Lc2
            int r0 = r7.length()
            if (r0 == 0) goto Lc2
            if (r1 == 0) goto Lc2
            int r0 = r1.length()
            if (r0 == 0) goto Lc2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r0 != 0) goto Lc2
            return r8
        Lb8:
            r5 = r4
            goto L9b
        Lba:
            r7 = r4
            if (r9 == 0) goto Lbe
            goto L80
        Lbe:
            r1 = r4
            goto La1
        Lc0:
            r5 = r4
            goto L7a
        Lc2:
            X.0OV6 r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LIZLLL(r4, r4)
            com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo r0 = r0.LJJJJ()
            if (r0 == 0) goto Lec
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZ
            if (r0 == 0) goto Lec
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lec
            int r0 = r1.length()
            if (r0 == 0) goto Lec
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        Lec:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OY7.LIZ(java.lang.String, java.util.List):java.lang.String");
    }
}
