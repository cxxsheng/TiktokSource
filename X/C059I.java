package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.experencepanel.TopSpeedGuideDialog;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import kotlin.jvm.JvmStatic;

/* renamed from: X.059I, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C059I {
    @JvmStatic
    public static void LIZ(Context context) {
        if (context == null) {
            return;
        }
        Activity activityCastActivity = LiveWindowController.castActivity(context);
        if (activityCastActivity != null && (activityCastActivity.isFinishing() || activityCastActivity.isDestroyed())) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TopSpeedGuideDialog(context));
    }
}
