package X;

import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;

/* renamed from: X.0XO6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XO6 {
    public static int LIZIZ(RecentlyUser recentlyUser) {
        if (recentlyUser != null) {
            if (C19315810an.LIZJ(recentlyUser)) {
                return 2;
            }
            if (C19315810an.LIZLLL(recentlyUser) || C19315810an.LJI(recentlyUser)) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser r6) {
        /*
            r5 = 1
            r1 = 0
            if (r6 == 0) goto L16
            boolean r0 = r6.getFromSideBarCache()
            if (r0 != r5) goto Lb
            return r1
        Lb:
            r3 = 0
            if (r6 == 0) goto L16
            long r1 = r6.roomId
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L16
            goto L17
        L16:
            r5 = 0
        L17:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkEnableLiveStatus canShow:"
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = ", roomId:"
            r2.append(r0)
            if (r6 == 0) goto L37
            long r0 = r6.roomId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L30:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r5
        L37:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XO6.LIZ(com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser):boolean");
    }
}
