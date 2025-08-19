package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.AdLightWebPageViewOptExp;
import com.ss.android.ugc.aweme.experiment.AdVideoOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552860qP3 {
    public static void LJ() {
        Runnable runnable;
        if (AdVideoOptAB.LIZJ && !TextUtils.isEmpty(C1555950qU2.A)) {
            HashMap map = (HashMap) C1555950qU2.B;
            Reference reference = (Reference) map.get(C1555950qU2.A);
            if (reference != null && (runnable = (Runnable) reference.get()) != null) {
                runnable.run();
            }
            map.remove(C1555950qU2.A);
            C1555950qU2.A = "";
        }
    }

    public static C1555950qU2 LIZ(int i, Activity activity) {
        C1555950qU2 c1555950qU2;
        FrameLayout frameLayoutLIZIZ = LIZIZ(i, activity);
        if (frameLayoutLIZIZ != null) {
            c1555950qU2 = (C1555950qU2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLIZIZ, i);
        } else {
            c1555950qU2 = null;
        }
        if (!(c1555950qU2 instanceof C1555950qU2)) {
            return null;
        }
        return c1555950qU2;
    }

    public static FrameLayout LIZIZ(int i, Activity activity) {
        boolean z;
        ViewStub viewStub;
        int i2;
        WeakReference<FrameLayout> weakReference;
        FrameLayout frameLayout;
        if (AdLightWebPageViewOptExp.LIZ() && (weakReference = C1555950qU2.D.get(new C964250b5g(activity, i))) != null && (frameLayout = weakReference.get()) != null) {
            return frameLayout;
        }
        if (i == R.id._0f_res_0x7f0a0476) {
            z = true;
            viewStub = (ViewStub) activity.findViewById(R.id.zl);
        } else {
            z = false;
            viewStub = (ViewStub) activity.findViewById(R.id.zm);
        }
        if (viewStub != null) {
            if (viewStub.getLayoutResource() == 0) {
                CrashlyticsWrapper.log("AdLightWebPage ViewStub layoutResId is Illegal");
            }
            if (viewStub.getLayoutResource() != 0) {
                View viewInflate = viewStub.inflate();
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                return (FrameLayout) viewInflate;
            }
        }
        if (z) {
            i2 = R.id.zk;
        } else {
            i2 = R.id.e;
        }
        return (FrameLayout) activity.findViewById(i2);
    }

    @JvmStatic
    public static C1555950qU2 LIZJ(Activity activity, C1556020qU9 params) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Integer num = params.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id._0d_res_0x7f0a0474;
        }
        C1555950qU2 c1555950qU2LIZ = LIZ(iIntValue, activity);
        if (c1555950qU2LIZ == null) {
            c1555950qU2LIZ = new C1555950qU2(activity);
            c1555950qU2LIZ.setId(iIntValue);
            SceneContextHookUtil.setViewInvokePoint(c1555950qU2LIZ, "com.ss.android.ugc.aweme.commercialize.views.AdLightWebPageView$Companion.init()");
            c1555950qU2LIZ.setParams(params);
            FrameLayout frameLayoutLIZIZ = LIZIZ(iIntValue, activity);
            if (frameLayoutLIZIZ != null) {
                frameLayoutLIZIZ.addView(c1555950qU2LIZ);
                if (AdLightWebPageViewOptExp.LIZ()) {
                    C1555950qU2.D.put(new C964250b5g(activity, iIntValue), new WeakReference<>(frameLayoutLIZIZ));
                }
            }
        }
        return c1555950qU2LIZ;
    }

    @JvmStatic
    public static void LIZLLL(int i, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (AdLightWebPageViewOptExp.LIZ()) {
            HashMap<C964250b5g, WeakReference<FrameLayout>> map = C1555950qU2.D;
            if (map.isEmpty() || !map.containsKey(new C964250b5g(activity, i))) {
                return;
            }
        }
        C1555950qU2 c1555950qU2LIZ = LIZ(i, activity);
        if (c1555950qU2LIZ != null) {
            C1555950qU2.C = true;
            SSWebView webView = c1555950qU2LIZ.getMBulletWebView().getWebView();
            if (webView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
            }
            c1555950qU2LIZ.k = false;
            c1555950qU2LIZ.l = false;
            FrameLayout frameLayoutLIZIZ = LIZIZ(i, activity);
            if (frameLayoutLIZIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLIZIZ, c1555950qU2LIZ);
            }
            if (AdLightWebPageViewOptExp.LIZ()) {
                C1555950qU2.D.remove(new C964250b5g(activity, i));
            }
        }
    }
}
