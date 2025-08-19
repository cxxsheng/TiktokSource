package com.bytedance.android.gamecp.download.addownload.compliance;

import X.C11WU;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes35.dex */
public class AppRegInfoActivity extends Activity {
    public static final /* synthetic */ int c = 0;
    public long a;
    public String b;

    @Override // android.app.Activity
    public final void onBackPressed() {
        C11WU.LIZIZ("lp_app_reg_info_click_close", this.a);
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.add1.com6.AppRegInfoActivity", "com_bytedance_android_gamecp_download_addownload_compliance_AppRegInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.do.add1.com6.AppRegInfoActivity", "com_bytedance_android_gamecp_download_addownload_compliance_AppRegInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L14;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r10) throws org.json.JSONException {
        /*
            r9 = this;
            super.onCreate(r10)
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
            java.lang.String r4 = "c.b.a.g.do.add1.com6.AppRegInfoActivity"
            java.lang.String r3 = "1"
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r1 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()     // Catch: java.lang.ClassCastException -> L21
            android.content.res.Resources r0 = r9.getResources()     // Catch: java.lang.ClassCastException -> L21
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.ClassCastException -> L21
            r1.setOrientationForBehind(r9, r0)     // Catch: java.lang.ClassCastException -> L21
            goto L30
        L21:
            r2 = move-exception
            java.lang.String r1 = "java/lang/ClassCastException"
            java.lang.String r0 = "INVOKESPECIAL_com_bytedance_android_gamecp_download_addownload_compliance_AppRegInfoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            java.lang.String r1 = "PadLancet"
            java.lang.String r0 = "setOrientationForBehind error:can't cast to Activity"
            com.ss.android.agilelogger.ALog.e(r1, r0)
        L30:
            r0 = 2131563623(0x7f0d1467, float:1.8752708E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r9, r0)
            android.content.Intent r1 = r9.getIntent()
            java.lang.String r0 = "app_show_compliance_dialog_scene"
            r7 = 0
            int r0 = r1.getIntExtra(r0, r7)
            r2 = 1
            if (r0 != r2) goto Le3
            r8 = 1
        L45:
            android.content.Intent r1 = r9.getIntent()
            java.lang.String r0 = "app_info_id"
            r5 = 0
            long r0 = r1.getLongExtra(r0, r5)
            if (r8 == 0) goto L75
            android.content.Intent r1 = r9.getIntent()
            java.lang.String r0 = "feed_compliance_cid"
            long r0 = r1.getLongExtra(r0, r5)
            r9.a = r0
            android.content.Intent r1 = r9.getIntent()
            java.lang.String r0 = "compliance_reg_url"
            java.lang.String r0 = r1.getStringExtra(r0)
            r9.b = r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L95
        L71:
            com.ss.android.socialbase.appdownloader.AppDownloadUtils.safeFinish(r9)
            return
        L75:
            com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache r5 = com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache.getInstance()
            X.11cY r6 = r5.getAuthInfo(r0)
            if (r6 == 0) goto L71
            java.lang.String r5 = r6.LJI
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L71
            com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache r5 = com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache.getInstance()
            long r0 = r5.getCId(r0)
            r9.a = r0
            java.lang.String r0 = r6.LJI
            r9.b = r0
        L95:
            r0 = 2131378868(0x7f0a42b4, float:1.837798E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(r9, r0)
            r0 = 2131378896(0x7f0a42d0, float:1.8378037E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(r9, r0)
            android.webkit.WebView r5 = (android.webkit.WebView) r5
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 618(0x26a, float:8.66E-43)
            r1.<init>(r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r1)
            android.webkit.WebSettings r1 = r5.getSettings()
            r0 = 16
            r1.setDefaultFontSize(r0)
            r0 = -1
            r1.setCacheMode(r0)
            r1.setJavaScriptEnabled(r2)
            r1.setDomStorageEnabled(r2)
            r1.setMixedContentMode(r7)
            r1.setLoadWithOverviewMode(r2)
            r1.setUseWideViewPort(r2)
            r1.setSupportZoom(r2)
            r1.setBuiltInZoomControls(r2)
            r1.setDisplayZoomControls(r7)
            r1.setSavePassword(r7)
            r1.setAllowFileAccess(r7)
            X.0JSE r0 = new X.0JSE
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(r5, r0)
            goto Le6
        Le3:
            r8 = 0
            goto L45
        Le6:
            java.lang.String r0 = "searchBoxJavaBridge_"
            r5.removeJavascriptInterface(r0)     // Catch: java.lang.Throwable -> Lf6
            java.lang.String r0 = "accessibility"
            r5.removeJavascriptInterface(r0)     // Catch: java.lang.Throwable -> Lf6
            java.lang.String r0 = "accessibilityTraversal"
            r5.removeJavascriptInterface(r0)     // Catch: java.lang.Throwable -> Lf6
            goto Lfe
        Lf6:
            r2 = move-exception
            java.lang.String r1 = "removeJavascriptInterfacesSafe"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
        Lfe:
            r5.setScrollBarStyle(r7)
            java.lang.String r0 = r9.b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.download.addownload.compliance.AppRegInfoActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
