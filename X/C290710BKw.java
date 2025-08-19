package X;

import Y.ADListenerS699S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.flow.LiveMobileFlowDialog;
import com.bytedance.android.livesdk.flow.LiveMobileFlowDialogNew;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.0BKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290710BKw implements InterfaceC273290Age {
    public static boolean LIZIZ;
    public Dialog LIZ;

    @Override // X.InterfaceC273290Age
    public final boolean LIZJ() {
        return LIZLLL();
    }

    @Override // X.InterfaceC273290Age
    public final boolean isDialogShowing() {
        Dialog dialog = this.LIZ;
        if (dialog != null && dialog.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC273290Age
    public final void dismissDialog() {
        Dialog dialog = this.LIZ;
        if (dialog != null) {
            if (dialog.isShowing()) {
                Context baseContext = ((ContextWrapper) this.LIZ.getContext()).getBaseContext();
                if (baseContext instanceof Activity) {
                    Activity activity = (Activity) baseContext;
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        this.LIZ.dismiss();
                    }
                } else {
                    this.LIZ.dismiss();
                }
            }
            this.LIZ = null;
        }
    }

    public static boolean LIZLLL() {
        long jLongValue = LivePluginProperties.MOBILE_FLOW_SHOW_TIME.LIZ().longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(new Date(jLongValue));
        calendar2.setTime(new Date(jCurrentTimeMillis));
        if (calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC273290Age
    public final void LIZ(Context context) {
        if (!LIZIZ || LiveFlavorUtils.isDylite) {
            ToastUtil.systemToast(context, R.string.__res_0x7f11a6bc);
            LIZIZ = true;
        }
    }

    @Override // X.InterfaceC273290Age
    public final void LIZIZ(Context context) {
        Dialog dialog = this.LIZ;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        if (C274560Aih.LIZ.getValue().booleanValue()) {
            LiveMobileFlowDialogNew liveMobileFlowDialogNew = new LiveMobileFlowDialogNew(context);
            this.LIZ = liveMobileFlowDialogNew;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveMobileFlowDialogNew);
            this.LIZ.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.LIZ, new ADListenerS699S0100000_6(this, 14));
        } else if (!LIZLLL()) {
            LiveMobileFlowDialog liveMobileFlowDialog = new LiveMobileFlowDialog(context);
            this.LIZ = liveMobileFlowDialog;
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveMobileFlowDialog);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.uic3.mob30", "soldi", "java/lang/RuntimeException", ProfileManager.VERSION);
                ALogger.i("mobile_flow_dialog", e.getMessage());
            }
            this.LIZ.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.LIZ, new ADListenerS699S0100000_6(this, 15));
        }
        ((IHostApp) ServiceManager.getService(IHostApp.class)).sendHostLogEvent("host_event_flow_free_popups", null);
    }
}
