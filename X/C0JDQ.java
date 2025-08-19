package X;

import android.app.Dialog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.view.AppbrandSwitch;

/* renamed from: X.0JDQ, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JDQ implements C0JDW {
    public final /* synthetic */ C0JDO LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ AppbrandSwitch LIZJ;
    public final /* synthetic */ Dialog LIZLLL;
    public final /* synthetic */ PermissionSettingActivity LJ;

    public final void LIZ() {
        final String strLJIIJJI;
        final PermissionSettingActivity permissionSettingActivity = this.LJ;
        boolean z = this.LIZIZ;
        permissionSettingActivity.getClass();
        if (z) {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115a62);
        } else {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115a5a);
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ToastManager.getGlobalInstance().showToast(permissionSettingActivity, strLJIIJJI);
            }
        });
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL.dismiss();
            }
        });
    }

    public C0JDQ(PermissionSettingActivity permissionSettingActivity, C0JDO c0jdo, boolean z, AppbrandSwitch appbrandSwitch, Dialog dialog) {
        this.LJ = permissionSettingActivity;
        this.LIZ = c0jdo;
        this.LIZIZ = z;
        this.LIZJ = appbrandSwitch;
        this.LIZLLL = dialog;
    }
}
