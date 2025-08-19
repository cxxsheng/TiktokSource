package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0J8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491400J8t {
    public static boolean LIZLLL() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_MORE_PANEL_OPT_CONFIG.toString());
        if (jSONObjectLIZIZ == null) {
            return false;
        }
        return jSONObjectLIZIZ.optBoolean("show_friend_list", false);
    }

    public static String LIZ(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            packageManager = null;
        }
        try {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.app29", "gapp2na", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
        }
        return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
    }

    public static boolean LIZJ(BdpAppContext bdpAppContext, String str) {
        if (bdpAppContext != null && bdpAppContext.getAppInfo() != null) {
            List<String> list = ((SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)).get().c;
            if (list == null) {
                return ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isBlockChannelDefault(str, !bdpAppContext.getAppInfo().isGame());
            }
            return list.contains(str);
        }
        return false;
    }

    public static void LIZIZ(Context context, DisableStateEntity disableStateEntity) {
        if (TextUtils.isEmpty(disableStateEntity.getHintUrl())) {
            ToastManager.getGlobalInstance().showToast(context, disableStateEntity.getHintMessage(), 1L);
        } else {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(context, disableStateEntity.getHintUrl(), "", true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAppbrandDisableState: ");
        sb.append(disableStateEntity.getHintMessage());
        AppBrandLogger.e("AppbrandUtil", StringBuilderCache.release(sb));
    }
}
