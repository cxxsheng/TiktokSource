package X;

/* renamed from: X.0l6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349430l6w {
    public static final C1349430l6w LIZ = new C1349430l6w();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L10
            X.0l5M r0 = X.C1348450l5M.LIZ
            r0.getClass()
            boolean r0 = X.C1348450l5M.LIZIZ(r4)
            if (r0 != r3) goto L10
        Lf:
            return r2
        L10:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isGovMediaVip()
            if (r0 == r3) goto Lf
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.Boolean r0 = r0.isBaned
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Lf
            if (r4 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L41
            java.lang.Boolean r0 = r0.isBaned
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L41
            return r2
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1349430l6w.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
