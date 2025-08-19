package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.ECMallBtmTipDialog;

/* renamed from: X.0N2Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N2Y {
    public static final C0N2Y LIZ = new C0N2Y();

    public static void LIZJ(Context context, boolean z) {
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        if (HybridAppInfoService.LJII() && z) {
            C589050Mwm.LIZ.getClass();
            if (hybridAppInfoService.isLocalTest() && context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ECMallBtmTipDialog(context));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(final java.lang.String r9, final java.util.Map r10, com.bytedance.android.btm.api.model.PageFinder r11, android.content.Context r12, boolean r13) {
        /*
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "pageFinder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r8 = 0
            r6 = 0
            android.net.Uri r7 = android.net.Uri.parse(r9)     // Catch: java.lang.Exception -> L81
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84
            r1.<init>(r10)     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "bcm"
            org.json.JSONObject r3 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "btm"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Exception -> L84
            if (r2 == 0) goto L30
            int r0 = r2.length()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L30
            r0 = 0
            goto L31
        L30:
            r0 = 1
        L31:
            if (r0 != 0) goto L6c
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Exception -> L84
            if (r0 != 0) goto L6c
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: java.lang.Exception -> L84
            com.bytedance.android.bcm.api.model.BcmParams$Companion r0 = com.bytedance.android.bcm.api.model.BcmParams.Companion     // Catch: java.lang.Exception -> L84
            com.bytedance.android.bcm.api.model.BcmParams r0 = r0.fromJSON(r3)     // Catch: java.lang.Exception -> L84
            java.lang.String r5 = r1.createJumpSourceBtmToken(r2, r11, r0)     // Catch: java.lang.Exception -> L84
            if (r5 == 0) goto L51
            int r0 = r5.length()     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L51
            r0 = 0
            goto L52
        L51:
            r0 = 1
        L52:
            if (r0 == 0) goto L93
            LIZJ(r12, r13)     // Catch: java.lang.Exception -> L69
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE     // Catch: java.lang.Exception -> L69
            r0.getClass()     // Catch: java.lang.Exception -> L69
            java.util.concurrent.ExecutorService r1 = com.bytedance.android.ec.hybrid.ECHybrid.LIZIZ()     // Catch: java.lang.Exception -> L69
            X.0Mwx r0 = new X.0Mwx     // Catch: java.lang.Exception -> L69
            r0.<init>()     // Catch: java.lang.Exception -> L69
            r1.submit(r0)     // Catch: java.lang.Exception -> L69
            goto L93
        L69:
            r4 = move-exception
            r6 = r5
            goto L85
        L6c:
            LIZJ(r12, r13)     // Catch: java.lang.Exception -> L84
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE     // Catch: java.lang.Exception -> L84
            r0.getClass()     // Catch: java.lang.Exception -> L84
            java.util.concurrent.ExecutorService r1 = com.bytedance.android.ec.hybrid.ECHybrid.LIZIZ()     // Catch: java.lang.Exception -> L84
            X.0Mwx r0 = new X.0Mwx     // Catch: java.lang.Exception -> L84
            r0.<init>()     // Catch: java.lang.Exception -> L84
            r1.submit(r0)     // Catch: java.lang.Exception -> L84
            return r9
        L81:
            r4 = move-exception
            r5 = r6
            goto L87
        L84:
            r4 = move-exception
        L85:
            r5 = r6
            r6 = r7
        L87:
            java.lang.String r3 = "c.b.a.sh.ma.ho.t.btm4"
            java.lang.String r2 = "apbtmtok"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r7 = r6
        L93:
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            r0.getClass()
            java.util.concurrent.ExecutorService r1 = com.bytedance.android.ec.hybrid.ECHybrid.LIZIZ()
            X.0Mwx r0 = new X.0Mwx
            r0.<init>()
            r1.submit(r0)
            if (r7 == 0) goto Lc6
            if (r5 == 0) goto Lae
            int r0 = r5.length()
            if (r0 != 0) goto Laf
        Lae:
            r8 = 1
        Laf:
            if (r8 != 0) goto Lc6
            android.net.Uri$Builder r1 = r7.buildUpon()
            java.lang.String r0 = "source_btm_token"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r5)
            android.net.Uri r0 = r0.build()
            java.lang.String r9 = r0.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
        Lc6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N2Y.LIZ(java.lang.String, java.util.Map, com.bytedance.android.btm.api.model.PageFinder, android.content.Context, boolean):java.lang.String");
    }
}
