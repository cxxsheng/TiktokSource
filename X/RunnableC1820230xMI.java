package X;

import android.app.Activity;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.AvCallFrequencyChecker;
import com.bytedance.android.xr.widget.XrLoadingDialog;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xMI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1820230xMI implements Runnable {
    public static final RunnableC1820230xMI a = new RunnableC1820230xMI();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        XrLoadingDialog.Companion.getClass();
        Dialog dialogLJIJI = XrtcHostServiceImpl.LJIJJLI().LJIJI(currentActivity);
        if (dialogLJIJI == null) {
            dialogLJIJI = new XrLoadingDialog(currentActivity);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogLJIJI, AvCallFrequencyChecker.LJ);
        AvCallFrequencyChecker.LIZJ = dialogLJIJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJIJI);
    }
}
