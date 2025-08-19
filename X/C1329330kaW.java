package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329330kaW {
    public static C1556000qU7 LIZ(Activity activity) {
        C1556000qU7 c1556000qU7;
        FrameLayout frameLayoutLIZIZ = LIZIZ(activity);
        if (frameLayoutLIZIZ != null) {
            c1556000qU7 = (C1556000qU7) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLIZIZ, R.id.ams);
        } else {
            c1556000qU7 = null;
        }
        if (!(c1556000qU7 instanceof C1556000qU7)) {
            return null;
        }
        return c1556000qU7;
    }

    public static FrameLayout LIZIZ(Activity activity) {
        if (activity.findViewById(R.id._0c_res_0x7f0a0473) != null) {
            return (FrameLayout) activity.findViewById(R.id._0c_res_0x7f0a0473);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setId(R.id._0c_res_0x7f0a0473);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageView$Companion.getFullScreenLayout()");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(frameLayout, -1, -1);
        return frameLayout;
    }

    @JvmStatic
    public static void LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final C1556000qU7 c1556000qU7LIZ = LIZ(activity);
        if (c1556000qU7LIZ != null) {
            SSWebView webView = c1556000qU7LIZ.getMBulletWebView().getWebView();
            if (webView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
            }
            final WeakReference weakReference = new WeakReference(activity);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0joo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2 = weakReference.get();
                    if (activity2 != null) {
                        C1556000qU7 c1556000qU7 = c1556000qU7LIZ;
                        FrameLayout frameLayoutLIZIZ = C1329330kaW.LIZIZ(activity2);
                        if (frameLayoutLIZIZ != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLIZIZ, c1556000qU7);
                        }
                    }
                }
            });
        }
    }

    public static C1556000qU7 LIZJ(Activity activity, C1556240qUV params) {
        Integer numValueOf;
        FrameLayout frameLayoutLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C1556000qU7 c1556000qU7 = new C1556000qU7(activity);
        c1556000qU7.setId(R.id.ams);
        SceneContextHookUtil.setViewInvokePoint(c1556000qU7, "com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageView$Companion.initLightWebPageView()");
        c1556000qU7.setParams(params);
        FrameLayout frameLayoutLIZIZ2 = LIZIZ(activity);
        if (frameLayoutLIZIZ2 != null) {
            numValueOf = Integer.valueOf(frameLayoutLIZIZ2.getChildCount());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0 && (frameLayoutLIZIZ = LIZIZ(activity)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZIZ);
        }
        FrameLayout frameLayoutLIZIZ3 = LIZIZ(activity);
        if (frameLayoutLIZIZ3 != null) {
            frameLayoutLIZIZ3.addView(c1556000qU7);
        }
        return c1556000qU7;
    }
}
