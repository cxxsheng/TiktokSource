package Y;

import android.content.DialogInterface;

/* loaded from: classes26.dex */
public class ACListenerS24S1300000_31 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS24S1300000_31 r12, android.content.DialogInterface r13, int r14) {
        /*
            r0 = -3
            java.lang.String r2 = "location"
            r4 = 0
            r1 = 1
            if (r14 == r0) goto L7f
            r0 = -2
            if (r14 == r0) goto L29
            r0 = -1
            if (r14 != r0) goto L25
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r1, r4)
            java.lang.Object r4 = r12.l2
            com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient r4 = (com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient) r4
            java.lang.Object r3 = r12.l3
            androidx.appcompat.app.AppCompatActivity r3 = (androidx.appcompat.app.AppCompatActivity) r3
            java.lang.Object r2 = r12.l1
            android.webkit.GeolocationPermissions$Callback r2 = (android.webkit.GeolocationPermissions.Callback) r2
            java.lang.String r0 = r12.s0
            r4.LJIIIIZZ(r3, r2, r0, r1)
        L25:
            r13.dismiss()
            return
        L29:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r4, r4)
            java.lang.Object r9 = r12.l1
            android.webkit.GeolocationPermissions$Callback r9 = (android.webkit.GeolocationPermissions.Callback) r9
            java.lang.String r2 = r12.s0
            r5 = 100012(0x186ac, float:1.40147E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r0 != 0) goto L7b
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r4] = r2
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10[r1] = r0
            r3 = 2
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L7b
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;ZZ)V"
            r12.<init>(r4, r0)
            r0 = 1617120304(0x60634c30, float:6.5514075E19)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 100012(0x186ac, float:1.40147E-40)
            java.lang.String r7 = "android/webkit/GeolocationPermissions$Callback"
            java.lang.String r8 = "invoke"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7b
            goto L25
        L7b:
            r9.invoke(r2, r4, r1)
            goto L25
        L7f:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r1, r1)
            java.lang.Object r3 = r12.l2
            com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient r3 = (com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient) r3
            java.lang.Object r2 = r12.l3
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            java.lang.Object r1 = r12.l1
            android.webkit.GeolocationPermissions$Callback r1 = (android.webkit.GeolocationPermissions.Callback) r1
            java.lang.String r0 = r12.s0
            r3.LJIIIIZZ(r2, r1, r0, r4)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS24S1300000_31.onClick$0(Y.ACListenerS24S1300000_31, android.content.DialogInterface, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS24S1300000_31 r12, android.content.DialogInterface r13, int r14) {
        /*
            r0 = -3
            java.lang.String r2 = "location"
            r4 = 0
            r1 = 1
            if (r14 == r0) goto L7f
            r0 = -2
            if (r14 == r0) goto L29
            r0 = -1
            if (r14 != r0) goto L25
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r1, r4)
            java.lang.Object r4 = r12.l2
            com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient r4 = (com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient) r4
            java.lang.Object r3 = r12.l3
            androidx.appcompat.app.AppCompatActivity r3 = (androidx.appcompat.app.AppCompatActivity) r3
            java.lang.Object r2 = r12.l1
            android.webkit.GeolocationPermissions$Callback r2 = (android.webkit.GeolocationPermissions.Callback) r2
            java.lang.String r0 = r12.s0
            r4.LJIIIIZZ(r3, r2, r0, r1)
        L25:
            r13.dismiss()
            return
        L29:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r4, r4)
            java.lang.Object r9 = r12.l1
            android.webkit.GeolocationPermissions$Callback r9 = (android.webkit.GeolocationPermissions.Callback) r9
            java.lang.String r2 = r12.s0
            r5 = 100012(0x186ac, float:1.40147E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r0 != 0) goto L7b
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r4] = r2
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10[r1] = r0
            r3 = 2
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L7b
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;ZZ)V"
            r12.<init>(r4, r0)
            r0 = 846088466(0x326e4912, float:1.3870038E-8)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 100012(0x186ac, float:1.40147E-40)
            java.lang.String r7 = "android/webkit/GeolocationPermissions$Callback"
            java.lang.String r8 = "invoke"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7b
            goto L25
        L7b:
            r9.invoke(r2, r4, r1)
            goto L25
        L7f:
            kotlin.Lazy r0 = com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZ
            java.lang.String r0 = r12.s0
            com.bytedance.ies.bullet.secure.WebViewPermissionKeva.LIZJ(r0, r2, r1, r1)
            java.lang.Object r3 = r12.l2
            com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient r3 = (com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient) r3
            java.lang.Object r2 = r12.l3
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            java.lang.Object r1 = r12.l1
            android.webkit.GeolocationPermissions$Callback r1 = (android.webkit.GeolocationPermissions.Callback) r1
            java.lang.String r0 = r12.s0
            r3.LJIIIIZZ(r2, r1, r0, r4)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS24S1300000_31.onClick$1(Y.ACListenerS24S1300000_31, android.content.DialogInterface, int):void");
    }

    public ACListenerS24S1300000_31(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj3;
        this.l3 = obj2;
    }
}
