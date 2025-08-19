package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.ui.CreatorAcademyCollectDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05MC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05MC {
    @JvmStatic
    public static boolean LIZ() {
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null || Keva.getRepo("creator_academy_new").getBoolean("collect_dialog_shown", false)) {
            return false;
        }
        Keva.getRepo("creator_academy_new").storeBoolean("collect_dialog_shown", true);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.05MB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CreatorAcademyCollectDialog(currentActivity));
            }
        });
        return true;
    }
}
