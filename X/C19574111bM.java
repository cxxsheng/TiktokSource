package X;

import Y.ACListenerS561S0100000_39;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo;

/* renamed from: X.11bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19574111bM implements InterfaceC19569911ag {
    @Override // X.InterfaceC19569911ag
    public final Dialog LIZIZ(final DownloadAlertDialogInfo downloadAlertDialogInfo) {
        AlertDialog alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(downloadAlertDialogInfo.LIZ).setTitle(downloadAlertDialogInfo.LIZIZ).setMessage(downloadAlertDialogInfo.LIZJ).setPositiveButton(downloadAlertDialogInfo.LIZLLL, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 14)).setNegativeButton(downloadAlertDialogInfo.LJ, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 13)));
        alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.setCanceledOnTouchOutside(downloadAlertDialogInfo.LJFF);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow, new DialogInterface.OnCancelListener() { // from class: X.11bN
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                InterfaceC19573911bK interfaceC19573911bK = downloadAlertDialogInfo.LJII;
                if (interfaceC19573911bK != null) {
                    interfaceC19573911bK.onCancel(dialogInterface);
                }
            }
        });
        Drawable drawable = downloadAlertDialogInfo.LJI;
        if (drawable != null) {
            alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.setIcon(drawable);
        }
        return alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow;
    }

    @Override // X.InterfaceC19569911ag
    public final void LIZ(Context context, String str) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
    }
}
