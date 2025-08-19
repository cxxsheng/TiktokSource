package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import java.util.HashSet;

/* renamed from: X.0WV1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WV1 {
    public static final boolean LIZ = ToolUtils.isMiui();
    public static final int LIZIZ = -1;
    public static final int LIZJ = -1;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("HUAWEI C8812");
        hashSet.add("HUAWEI C8812E");
        hashSet.add("HUAWEI C8825D");
        hashSet.add("HUAWEI U8825D");
        hashSet.add("HUAWEI C8950D");
        hashSet.add("HUAWEI U8950D");
        HashSet hashSet2 = new HashSet();
        hashSet2.add("ZTE V955");
        hashSet2.add("ZTE N881E");
        hashSet2.add("ZTE N881F");
        hashSet2.add("ZTE N880G");
        hashSet2.add("ZTE N880F");
        hashSet2.add("ZTE V889F");
    }

    public static void LIZ(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.setWebChromeClient(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient());
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, webView);
            try {
                webView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.ap.web11", "clewebodes", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(Context context, WebView webView) {
        if (context != null && webView != null) {
            if (CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).getWebViewDestroyMode() == 0) {
                int i = LIZIZ;
                if (i < 0) {
                    if (!LIZ) {
                        return;
                    }
                } else if (i <= 0) {
                    return;
                }
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing()) {
                    try {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.new3.loa15", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (LIZJ > 0) {
                            View rootView = webView.getRootView();
                            if (rootView instanceof ViewGroup) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) rootView, 0);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setDrawingCacheEnabled(true);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getDrawingCache());
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setDrawingCacheEnabled(false);
                                ImageView imageView = new ImageView(activity);
                                imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                imageView.setVisibility(0);
                                ((ViewGroup) rootView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.new3.ap.web11", "twpauiffin7", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Logger.debug();
                }
            }
        }
    }
}
