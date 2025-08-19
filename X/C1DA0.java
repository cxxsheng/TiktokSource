package X;

/* renamed from: X.1DA0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DA0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /* JADX WARN: Type inference failed for: r1v17, types: [androidx.fragment.app.DialogFragment] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentManager r9, X.C1DA1 r10) {
        /*
            java.lang.String r0 = "fragmentManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r5 = "DuetAndDownloadPermissionBottomSheetDialog"
            androidx.fragment.app.Fragment r1 = r9.findFragmentByTag(r5)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog
            r6 = 0
            if (r0 == 0) goto L19
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            if (r1 != 0) goto L70
        L19:
            X.1DAh r4 = r10.LIZIZ
            android.os.Bundle r7 = r10.LIZ
            int r8 = r10.LIZJ
            android.widget.PopupWindow$OnDismissListener r3 = r10.LIZLLL
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r4 == 0) goto L7d
            java.lang.String r1 = r4.LJFF
        L2a:
            java.lang.String r0 = "extra_aweme_id"
            r2.putString(r0, r1)
            java.lang.String r0 = "last_dialog_height"
            r2.putInt(r0, r8)
            if (r4 == 0) goto L7b
            int r1 = r4.LIZ
        L38:
            java.lang.String r0 = "extra_enter_from"
            r2.putInt(r0, r1)
            if (r4 == 0) goto L79
            java.lang.String r1 = r4.LJIIIIZZ
        L41:
            java.lang.String r0 = "extra_enter_from_string"
            r2.putString(r0, r1)
            if (r7 == 0) goto L53
            java.lang.String r0 = ""
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r7.getString(r1, r0)
            r2.putString(r1, r0)
        L53:
            if (r4 == 0) goto L77
            int r1 = r4.LIZIZ
        L57:
            java.lang.String r0 = "permission"
            r2.putInt(r0, r1)
            com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams r0 = r10.LJ
            com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog r1 = new com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog
            r1.<init>()
            r1.setArguments(r2)
            r1.onClickCancelListener = r3
            if (r4 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r4.LJII
        L6c:
            r1.mAweme = r6
            r1.newParams = r0
        L70:
            boolean r0 = r1.isAdded()
            if (r0 != 0) goto L92
            goto L7f
        L77:
            r1 = -1
            goto L57
        L79:
            r1 = r6
            goto L41
        L7b:
            r1 = 3
            goto L38
        L7d:
            r1 = r6
            goto L2a
        L7f:
            r1.show(r9, r5)     // Catch: java.lang.Exception -> L83
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pri.due6"
            java.lang.String r2 = "s"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DA0.LIZ(androidx.fragment.app.FragmentManager, X.1DA1):void");
    }
}
