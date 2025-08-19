package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.landpage.BulletSplashLandPage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553270qPi {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC21378918em LIZ(FragmentActivity activity, int i, InterfaceC1569450qpo interfaceC1569450qpo) {
        String webUrl;
        String strLJIL;
        String logExtra;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Long lValueOf = null;
        if (interfaceC1569450qpo == null || (webUrl = interfaceC1569450qpo.getWebUrl()) == null) {
            webUrl = "";
        }
        if (interfaceC1569450qpo != null) {
            lValueOf = Long.valueOf(interfaceC1569450qpo.getId());
            strLJIL = interfaceC1569450qpo.LJIL();
            logExtra = interfaceC1569450qpo.getLogExtra();
        } else {
            strLJIL = null;
            logExtra = null;
        }
        Bundle bundle = new Bundle();
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            bundle.putLong("ad_id", jLongValue);
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (iAdLandPagePreloadServiceLJIILL != null) {
                String strLJIIJ = iAdLandPagePreloadServiceLJIILL.LJIIJ(Long.valueOf(jLongValue));
                if (!TextUtils.isEmpty(strLJIIJ)) {
                    bundle.putString("preload_channel_name", strLJIIJ);
                    bundle.putInt("preload_web_status", 4);
                    bundle.putInt("preload_is_web_url", 1);
                }
            }
        }
        if (!TextUtils.isEmpty(logExtra)) {
            bundle.putString("bundle_download_app_log_extra", logExtra);
        }
        if (!TextUtils.isEmpty(webUrl)) {
            bundle.putString("url", webUrl);
        }
        if (!TextUtils.isEmpty(strLJIL)) {
            bundle.putString(MiPushMessage.KEY_TITLE, strLJIL);
        }
        bundle.putBoolean("disable_geo_prompt", true);
        bundle.putBoolean("control_request_url", true);
        bundle.putBoolean("bundle_forbidden_jump", true);
        bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.ConstTextInverse));
        bundle.putString("commerce_enter_from", "SPLASH_AD");
        bundle.putString("enter_from", "splash");
        if (interfaceC1569450qpo != null) {
            String strLJIILIIL = interfaceC1569450qpo.LJIILIIL();
            String strLJJ = interfaceC1569450qpo.LJJ();
            String strLIZIZ = interfaceC1569450qpo.LIZIZ();
            String strLJIILIIL2 = interfaceC1569450qpo.LJIILIIL();
            if (strLJIILIIL2 != null && strLJIILIIL2.length() > 0) {
                return new C1550310qKw(activity, webUrl, bundle, strLJIILIIL, strLJJ, strLIZIZ, i);
            }
        }
        return new BulletSplashLandPage(activity, webUrl, bundle, i);
    }
}
