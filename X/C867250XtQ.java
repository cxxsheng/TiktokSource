package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0XtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867250XtQ {
    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!C868020Xuf.LIZ(aweme).getSecond().booleanValue() && !C0Y4Z.LIZJ(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r1.isMe(r0) != false) goto L22;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative.LIZ()
            java.lang.String r2 = "SPlayerMisc"
            r5 = 0
            if (r0 != 0) goto Lf
            java.lang.String r0 = "[iaaOrIapTimeHide] return false. exp disable"
            X.C1181120gjT.LIZ(r2, r0)
            return r5
        Lf:
            if (r6 != 0) goto L12
            return r5
        L12:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchIaaIapMusicTimeFixSettings.LIZ()
            r4 = 1
            if (r0 == 0) goto L20
            boolean r0 = LIZIZ(r6)
            if (r0 == 0) goto L20
            return r4
        L20:
            java.lang.String r3 = X.C0YYD.LIZ(r6)
            r0 = -1
            X.0Xue r0 = X.C868020Xuf.LIZIZ(r0, r6)
            boolean r0 = r0 instanceof X.C868050Xui
            if (r0 != 0) goto L56
            kotlin.Pair r0 = X.C868020Xuf.LIZ(r6)
            java.lang.Object r0 = r0.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = r0.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getAuthor()
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getUid()
        L50:
            boolean r0 = r1.isMe(r0)
            if (r0 == 0) goto L6c
        L56:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[iaaOrIapTimeHide] return true. by iaa "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZ(r2, r0)
            return r4
        L6a:
            r0 = 0
            goto L50
        L6c:
            int r1 = X.C0Y4Z.LJFF(r6)
            r0 = 2
            if (r1 == r0) goto L8d
            X.0uAl r1 = X.C1697760uAl.LIZIZ
            boolean r0 = r1.LJIILLIIL(r6)
            if (r0 == 0) goto La1
            boolean r0 = r1.LJIIZILJ(r6)
            if (r0 == 0) goto La1
            boolean r0 = com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute.LIZIZ()
            if (r0 == 0) goto La1
            boolean r0 = X.C16EO.LJJJJJL(r6)
            if (r0 == 0) goto La1
        L8d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[iaaOrIapTimeHide] return true. by iap "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZ(r2, r0)
            return r4
        La1:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[iaaOrIapTimeHide] return false. "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZ(r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C867250XtQ.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
