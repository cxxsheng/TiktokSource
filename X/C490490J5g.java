package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* renamed from: X.0J5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490490J5g {
    public static int[] LIZIZ(BdpAppContext bdpAppContext) {
        C490500J5h c490500J5hLIZ = LIZ(bdpAppContext);
        return new int[]{(int) c490500J5hLIZ.LIZ, (int) c490500J5hLIZ.LIZIZ};
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C490500J5h LIZ(com.bytedance.bdp.appbase.context.BdpAppContext r12) {
        /*
            android.app.Application r11 = r12.getApplicationContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r12.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.getSchemeInfo()
            r6 = 1
            if (r0 == 0) goto Lac
            boolean r0 = r0.isGame()
            if (r0 == 0) goto Lac
            r10 = 1
        L16:
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r12.getAppInfo()
            boolean r9 = r0.isLandScape()
            android.app.Activity r1 = r12.getCurrentActivity()
            r7 = 0
            if (r1 == 0) goto L5b
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r1 = r1.findViewById(r0)
            r0 = 2131390366(0x7f0a6f9e, float:1.8401301E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r1 == 0) goto L5b
            int r0 = r1.getWidth()
            if (r0 == 0) goto L5b
            int r0 = r1.getHeight()
            if (r0 == 0) goto L5b
            int r0 = r1.getWidth()
            double r2 = (double) r0
            int r0 = r1.getHeight()
            double r4 = (double) r0
            double r4 = r4 * r2
            int r0 = r1.getWidth()
            double r0 = (double) r0
            double r4 = r4 / r0
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 == 0) goto L5b
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 != 0) goto L85
        L5b:
            java.lang.Class<com.tt.miniapp.jsbridge.JsRuntimeService> r0 = com.tt.miniapp.jsbridge.JsRuntimeService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r12.getService(r0)
            com.tt.miniapp.jsbridge.JsRuntimeService r1 = (com.tt.miniapp.jsbridge.JsRuntimeService) r1
            boolean r0 = r1 instanceof com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService
            if (r0 == 0) goto La2
            com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService r1 = (com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService) r1
            com.minigame.merge.miniapp.jsbridge.TMGRuntime r0 = r1.getJsRuntime()
            if (r0 == 0) goto La2
            android.widget.FrameLayout$LayoutParams r1 = r0.LJII
            if (r1 == 0) goto La2
            int r0 = r1.width
            if (r0 > 0) goto L7b
            int r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenWidth(r11)
        L7b:
            double r2 = (double) r0
            int r0 = r1.height
            if (r0 > 0) goto L84
            int r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenHeight(r11)
        L84:
            double r4 = (double) r0
        L85:
            X.0J5h r1 = new X.0J5h
            r1.<init>()
            if (r10 == 0) goto L92
            if (r9 == 0) goto L97
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L9b
        L92:
            r1.LIZ = r2
            r1.LIZIZ = r4
            return r1
        L97:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L92
        L9b:
            r1.LIZJ = r6
            r1.LIZ = r4
            r1.LIZIZ = r2
            return r1
        La2:
            int r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenWidth(r11)
            double r2 = (double) r0
            int r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenHeight(r11)
            goto L84
        Lac:
            r10 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C490490J5g.LIZ(com.bytedance.bdp.appbase.context.BdpAppContext):X.0J5h");
    }
}
