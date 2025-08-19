package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.15gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20624015gJ {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Context context) throws Resources.NotFoundException {
        Resources resourcesPluginResources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        int dimensionPixelSize = 0;
        if (!ScreenUtils.navigationBarExist(ScreenUtils.scanForActivity(context)) || ScreenUtils.vivoNavigationGestureEnabled(context)) {
            return 0;
        }
        if (context != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resourcesPluginResources = PluginResourcesKt.pluginResources(context)), "navigation_bar_height", "dimen", "android")) > 0) {
            try {
                dimensionPixelSize = resourcesPluginResources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                return dimensionPixelSize;
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.ut.UiUtils", "getNavigationBarHeight", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
            }
        }
        return dimensionPixelSize;
    }
}
