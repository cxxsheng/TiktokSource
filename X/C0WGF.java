package X;

import android.content.res.Resources;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.timon.permission.ui.PermissionRetainDialog;
import com.bytedance.timon.permission_keeper.activity.TimonPermissionManagerActivity;
import com.bytedance.timon.permission_keeper.dialog.PermissionKeeperSceneManageDialog;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;

/* renamed from: X.0WGF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WGF implements C06R4 {
    public final /* synthetic */ PermissionKeeperSceneManageDialog LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Switch LIZJ;

    @Override // X.C06R4
    public final void onGranted() {
        PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog = this.LIZ;
        permissionKeeperSceneManageDialog.doToggleCheck(permissionKeeperSceneManageDialog.sceneId, this.LIZIZ, true);
    }

    @Override // X.C06R4
    public final void onDenied() {
        this.LIZJ.setChecked(false);
        String str = C0WGJ.LIZ;
        if (!this.LIZ.activity.shouldShowRequestPermissionRationale(this.LIZIZ)) {
            PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog = this.LIZ;
            TimonPermissionManagerActivity timonPermissionManagerActivity = permissionKeeperSceneManageDialog.activity;
            String str2 = this.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PermissionRetainDialog(timonPermissionManagerActivity, new String[]{str2}, PermissionKeeperUtil.LIZIZ(str2, permissionKeeperSceneManageDialog.sceneId), new C05GE() { // from class: X.0WGH
                @Override // X.C05GE
                public final void onDenied() {
                    this.LIZ.LIZ.dismiss();
                }

                @Override // X.C05GE
                public final void onGranted() throws Resources.NotFoundException {
                    C0HDC c0hdc = C0HDC.LIZIZ;
                    TimonPermissionManagerActivity timonPermissionManagerActivity2 = this.LIZ.LIZ.activity;
                    c0hdc.getClass();
                    C0HDC.LJFF(timonPermissionManagerActivity2);
                }
            }));
        }
    }

    public C0WGF(PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog, String str, Switch r3) {
        this.LIZ = permissionKeeperSceneManageDialog;
        this.LIZIZ = str;
        this.LIZJ = r3;
    }
}
