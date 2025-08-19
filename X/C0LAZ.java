package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* renamed from: X.0LAZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAZ {
    public static void LIZIZ(Dialog dialog) {
        try {
            dialog.dismiss();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.dia6", "diswtrcat1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.v.w.dia6", "diswtrcat1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void LIZ(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            Context baseContext = ((ContextWrapper) dialog.getContext()).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity = (Activity) baseContext;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    LIZIZ(dialog);
                    return;
                }
                return;
            }
            LIZIZ(dialog);
        }
    }

    public static void LIZJ(BottomSheetDialog bottomSheetDialog) {
        if (bottomSheetDialog == null) {
            return;
        }
        Context context = bottomSheetDialog.getContext();
        if (((context instanceof Activity) && ((Activity) context).isFinishing()) || bottomSheetDialog.isShowing()) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.v.w.dia6", "s", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
