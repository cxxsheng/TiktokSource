package X;

/* renamed from: X.0Bnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303090Bnc {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.util.List r8) {
        /*
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r2 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r2
            r0 = 0
            r3 = 0
            X.0rPs r1 = r2.getRoomDataContext(r3, r0)
            if (r1 == 0) goto L8a
            java.lang.Boolean r0 = r1.isAnchor()
            if (r0 == 0) goto L8a
            boolean r4 = r0.booleanValue()
        L1b:
            com.bytedance.android.live.base.model.user.User r0 = r1.getUser()
            if (r0 == 0) goto L25
            java.lang.String r3 = r0.getIdString()
        L25:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L88
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L88
            boolean r2 = r0.isAdmin()
        L39:
            java.lang.String r1 = "0"
            if (r3 == 0) goto L43
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L53
        L43:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            java.lang.String r3 = r0.getCurrentUserIdStr()
        L53:
            if (r4 != 0) goto L65
            if (r2 == 0) goto L6e
            X.0Bnd r0 = X.C303100Bnd.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6e
        L65:
            if (r6 == 0) goto L6d
            int r0 = r6.length()
            if (r0 != 0) goto L8e
        L6d:
            return r1
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r0 != 0) goto L7c
            if (r8 == 0) goto L85
            boolean r0 = r8.contains(r3)
            if (r0 == 0) goto L85
        L7c:
            if (r6 == 0) goto L6d
            int r0 = r6.length()
            if (r0 != 0) goto L8e
            return r1
        L85:
            if (r7 == 0) goto L6d
            return r7
        L88:
            r2 = 0
            goto L39
        L8a:
            r4 = 0
            if (r1 == 0) goto L25
            goto L1b
        L8e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C303090Bnc.LIZ(java.lang.String, java.lang.String, java.lang.String, java.util.List):java.lang.String");
    }
}
