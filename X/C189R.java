package X;

/* renamed from: X.189R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189R {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r3
      0x0014: PHI (r3v1 java.lang.Object) = (r3v0 java.lang.Object), (r3v4 java.lang.Object) binds: [B:3:0x0007, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C212791189a r4) {
        /*
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.Context r3 = r4.LIZIZ
            if (r3 != 0) goto L14
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r3 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            if (r3 == 0) goto L33
        L14:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L33
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            androidx.fragment.app.FragmentManager r2 = r3.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.bytedance.android.live.broadcast.dialog.AnnounceRedPackageLinkDialog r1 = new com.bytedance.android.live.broadcast.dialog.AnnounceRedPackageLinkDialog
            r1.<init>()
            r1.setConfig(r4)
            java.lang.String r0 = r1.getTag()
            r1.showNow(r2, r0)
            return
        L33:
            java.lang.String r2 = com.bytedance.android.live.broadcast.dialog.AnnounceRedPackageLinkDialog.tag
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "create AnnounceRedPackageDialog, invalid context: "
            r1.append(r0)
            if (r3 != 0) goto L4c
            r0 = 1
        L41:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            return
        L4c:
            r0 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C189R.LIZ(X.189a):void");
    }
}
