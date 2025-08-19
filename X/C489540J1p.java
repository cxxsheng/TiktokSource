package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;

/* renamed from: X.0J1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489540J1p {
    public static void LIZ(Activity activity, BdpAppContext bdpAppContext) {
        int i;
        if (activity != null && bdpAppContext != null) {
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            if (miniAppLaunchConfig.isViewModeLaunch()) {
                return;
            }
            boolean z = !miniAppLaunchConfig.isLaunchWithFloatStyle();
            if (activity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()) != null) {
                Window window = activity.getWindow();
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if (z) {
                    i = 4358;
                } else {
                    i = 4356;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 134217728);
            }
        }
    }
}
