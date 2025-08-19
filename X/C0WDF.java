package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.GlobalProxyLancet;
import com.bytedance.feelgood.wrapper.DialogWrapper;

/* renamed from: X.0WDF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WDF {
    public static void LIZ(DialogWrapper dialogWrapper) {
        if (dialogWrapper != null && dialogWrapper.isShowing()) {
            Context baseContext = ((ContextWrapper) dialogWrapper.getContext()).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity = (Activity) baseContext;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    dialogWrapper.dismiss();
                    return;
                }
                return;
            }
            dialogWrapper.dismiss();
        }
    }

    public static void LIZIZ(DialogWrapper dialogWrapper) {
        if (dialogWrapper != null && !dialogWrapper.isShowing()) {
            Context baseContext = ((ContextWrapper) dialogWrapper.getContext()).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity = (Activity) baseContext;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogWrapper);
                }
            }
        }
    }
}
