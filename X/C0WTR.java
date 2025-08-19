package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanel;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog;

/* renamed from: X.0WTR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTR {
    public static PermissionDialog LIZ(PermissionPanelParams permissionPanelParams) {
        PermissionDialog permissionDialog = new PermissionDialog();
        permissionDialog.params = permissionPanelParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("START!!! onCreate scene ");
        sb.append(permissionPanelParams.getScene().getValue());
        sb.append(", initPermission ");
        sb.append(permissionPanelParams.getInitPermission());
        sb.append(", awemeId ");
        sb.append(permissionPanelParams.getAwemeId());
        sb.append(" isStory ");
        sb.append(permissionPanelParams.isStory());
        C23568095f.LIZ("PermissionDialog", StringBuilderCache.release(sb));
        permissionDialog.permissionPanel = new PermissionPanel(permissionPanelParams);
        return permissionDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams r7) {
        /*
            java.lang.String r6 = "PermissionDialog"
            java.lang.String r0 = "panelParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.lifecycle.LifecycleOwner r1 = r7.getOuterLifecycleOwner()
            boolean r0 = r1 instanceof androidx.fragment.app.Fragment
            r3 = 0
            if (r0 == 0) goto L1a
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L1a
            androidx.fragment.app.FragmentManager r2 = r1.getChildFragmentManager()
            if (r2 != 0) goto L2a
        L1a:
            androidx.lifecycle.LifecycleOwner r1 = r7.getOuterLifecycleOwner()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L30
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L30
            androidx.fragment.app.FragmentManager r2 = r1.getSupportFragmentManager()
        L2a:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            goto L32
        L30:
            r2 = r3
            goto L2a
        L32:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.privacy.experminent.PrivacyPermissionDialogOpenLoadCloseFriendsSettings.LIZ     // Catch: java.lang.IllegalStateException -> L98
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.IllegalStateException -> L98
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.IllegalStateException -> L98
            boolean r0 = r0.booleanValue()     // Catch: java.lang.IllegalStateException -> L98
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService r1 = com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService.INSTANCE     // Catch: java.lang.IllegalStateException -> L98
            boolean r0 = r1.LJIIIZ()     // Catch: java.lang.IllegalStateException -> L98
            if (r0 == 0) goto L6d
            io.reactivex.Observable r4 = r1.ensureCacheLoaded()     // Catch: java.lang.IllegalStateException -> L98
            kotlin.jvm.internal.ALambdaS243S0300000_20 r1 = new kotlin.jvm.internal.ALambdaS243S0300000_20     // Catch: java.lang.IllegalStateException -> L98
            r0 = 18
            r1.<init>(r5, r2, r7, r0)     // Catch: java.lang.IllegalStateException -> L98
            Y.AConsumerS107S0100000_20 r3 = new Y.AConsumerS107S0100000_20     // Catch: java.lang.IllegalStateException -> L98
            r0 = 47
            r3.<init>(r1, r0)     // Catch: java.lang.IllegalStateException -> L98
            r0 = 178(0xb2, float:2.5E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)     // Catch: java.lang.IllegalStateException -> L98
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r2     // Catch: java.lang.IllegalStateException -> L98
            Y.AConsumerS107S0100000_20 r1 = new Y.AConsumerS107S0100000_20     // Catch: java.lang.IllegalStateException -> L98
            r0 = 47
            r1.<init>(r2, r0)     // Catch: java.lang.IllegalStateException -> L98
            r4.subscribe(r3, r1)     // Catch: java.lang.IllegalStateException -> L98
            goto Lb1
        L6d:
            if (r2 == 0) goto L73
            androidx.fragment.app.Fragment r3 = r2.findFragmentByTag(r6)     // Catch: java.lang.IllegalStateException -> L98
        L73:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog     // Catch: java.lang.IllegalStateException -> L98
            if (r0 == 0) goto L79
            if (r3 != 0) goto L7d
        L79:
            com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog r3 = LIZ(r7)     // Catch: java.lang.IllegalStateException -> L98
        L7d:
            r5.element = r3     // Catch: java.lang.IllegalStateException -> L98
            boolean r1 = r3.isAdded()     // Catch: java.lang.IllegalStateException -> L98
            r0 = 1
            if (r1 == r0) goto Lb1
            if (r2 == 0) goto Lb1
            T r0 = r5.element     // Catch: java.lang.IllegalStateException -> L98
            androidx.fragment.app.DialogFragment r0 = (androidx.fragment.app.DialogFragment) r0     // Catch: java.lang.IllegalStateException -> L98
            if (r0 == 0) goto L91
            r0.show(r2, r6)     // Catch: java.lang.IllegalStateException -> L98
        L91:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.IllegalStateException -> L98
            com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog.showTime = r0     // Catch: java.lang.IllegalStateException -> L98
            goto Lb1
        L98:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pri.per9.pa.PermissionDialog$Companion"
            java.lang.String r2 = "showPermissionDialog"
            java.lang.String r1 = "java/lang/IllegalStateException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "e: "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            X.C23568095f.LIZ(r6, r0)
        Lb1:
            T r0 = r5.element
            com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog r0 = (com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog) r0
            if (r0 != 0) goto Lbb
            com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog r0 = LIZ(r7)
        Lbb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WTR.LIZIZ(com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams):com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog");
    }
}
