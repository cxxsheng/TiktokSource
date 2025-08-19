package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.placeholder.InteractFARActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Img, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480870Img {
    @JvmStatic
    public static final void LIZ(BdpAppContext appContext, int i, JSONObject param) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = new Intent(currentActivity, (Class<?>) InteractFARActivity.class);
            intent.putExtra("open_type", i);
            intent.putExtra("extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(param));
            boolean z = false;
            List<String> disableClickFinishTypes = SettingsDAO.getListString(currentActivity, Settings.BDP_INTERACT_CONFIG, Settings.BdpInteractConfig.DISABLE_FAR_ACTIVITY_CLICK_FINISH_TYPE);
            if (disableClickFinishTypes != null && !disableClickFinishTypes.isEmpty()) {
                Intrinsics.checkNotNullExpressionValue(disableClickFinishTypes, "disableClickFinishTypes");
                for (String str : disableClickFinishTypes) {
                    if (str != null && str.equals(String.valueOf(i))) {
                        break;
                    }
                }
                z = true;
            } else {
                z = true;
            }
            intent.putExtra("enable_click_finish", z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
        }
    }
}
