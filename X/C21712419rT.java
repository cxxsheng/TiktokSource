package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.activity.ActivityServiceInterface;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;

/* renamed from: X.19rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21712419rT extends C0JS4 {
    public final /* synthetic */ Runnable LIZIZ;
    public final /* synthetic */ WebView LIZJ;
    public final /* synthetic */ C12N4 LIZLLL;

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LIZJ(this, webView, str);
        }
        if (LIZJ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.man.WxPayManager$1$2", "com_minigame_merge_miniapp_manager_WxPayManager$1$2_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LIZ(WebView webView, String str) {
        if (str.startsWith("weixin://wap/pay")) {
            BdpPool.cancelRunnable(this.LIZIZ);
            C0J9U.LIZLLL(new Runnable() { // from class: X.12N8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19819012Zl.LIZ(this.a.LIZJ);
                    ((ArrayList) C12N6.LIZ).remove(this.a.LIZJ);
                }
            }, true);
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                intent.addFlags(268435456);
                if (C19819012Zl.LJFF(this.LIZLLL.a, intent)) {
                    final C12KK c12kk = (C12KK) this.LIZLLL.b;
                    c12kk.LIZ.onTriggerClientPay();
                    final ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) c12kk.LIZIZ.getAppContext().getService(ActivityServiceInterface.class);
                    activityServiceInterface.registerActivityLifecycleCallbacks(new AbstractC1809260x4b() { // from class: X.19rU
                        @Override // X.AbstractC1809260x4b, X.InterfaceC1809310x4g
                        public final void onActivityResumed(Activity activity) {
                            c12kk.LIZ.onPayOk();
                            activityServiceInterface.unregisterActivityLifecycleCallbacks(this);
                            C482310Ip0.LJJJJIZL(c12kk.LIZIZ.getAppContext(), "微信 H5 支付回调成功");
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZLLL.a, intent);
                    return true;
                }
                ((C12KK) this.LIZLLL.b).LIZ.onClientNotInstalled();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.man.WxPayManager$1$2", "com_minigame_merge_miniapp_manager_WxPayManager$1$2__shouldOverrideUrlLoading$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("WxPayManager", "shouldOverrideUrlLoading", th);
                C12N7 c12n7 = this.LIZLLL.b;
                String strLIZIZ = C0JON.LIZIZ(th);
                C12KK c12kk2 = (C12KK) c12n7;
                c12kk2.getClass();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                c12kk2.LIZ.onPayFail(strLIZIZ);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public static boolean LIZIZ(C21712419rT c21712419rT, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c21712419rT.LIZ(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c21712419rT.LIZ(webView, str);
    }

    public static boolean LIZJ(C21712419rT c21712419rT, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZIZ(c21712419rT, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21712419rT.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c21712419rT.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return LIZIZ(c21712419rT, webView, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21712419rT(C12N4 c12n4, BdpAppContext bdpAppContext, C12N5 c12n5, WebView webView) {
        super(bdpAppContext);
        this.LIZLLL = c12n4;
        this.LIZIZ = c12n5;
        this.LIZJ = webView;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        BdpPool.cancelRunnable(this.LIZIZ);
        C0J9U.LIZLLL(new Runnable() { // from class: X.12N9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19819012Zl.LIZ(this.a.LIZJ);
                ((ArrayList) C12N6.LIZ).remove(this.a.LIZJ);
            }
        }, true);
        C12KK c12kk = (C12KK) this.LIZLLL.b;
        c12kk.getClass();
        if (str == null) {
            str = "";
        }
        c12kk.LIZ.onPayFail(str);
    }
}
