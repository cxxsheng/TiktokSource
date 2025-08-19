package X;

import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.AppbrandSwitch;
import java.util.Iterator;

/* renamed from: X.0JDH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JDH implements AppbrandSwitch.ToggleInterceptor {
    public final /* synthetic */ C0JDO LIZ;
    public final /* synthetic */ C0JDU LIZIZ;
    public final /* synthetic */ AppbrandSwitch LIZJ;
    public final /* synthetic */ PermissionSettingActivity LIZLLL;

    @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
    public final boolean intercept() {
        final boolean z = !this.LIZ.LIZ;
        Iterator<C0JDO> it = this.LIZIZ.LIZ.iterator();
        boolean z2 = false;
        while (true) {
            if (it.hasNext()) {
                if (it.next().LIZ) {
                    if (z2) {
                        break;
                    }
                    z2 = true;
                }
            } else if (z2 && !z) {
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setTitle(C496360JRv.LJIIJJI(R.string.__res_0x7f115983));
                builder.showCancel(true);
                builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a59));
                builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115982));
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(this.LIZLLL, builder.build(), new BdpShowModalCallback() { // from class: X.0JDM
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        C0JDH c0jdh = this.LIZIZ;
                        c0jdh.LIZLLL.Z3(c0jdh.LIZ, z, c0jdh.LIZJ);
                    }
                });
                return true;
            }
        }
        this.LIZLLL.Z3(this.LIZ, z, this.LIZJ);
        return true;
    }

    public C0JDH(PermissionSettingActivity permissionSettingActivity, C0JDO c0jdo, C0JDU c0jdu, AppbrandSwitch appbrandSwitch) {
        this.LIZLLL = permissionSettingActivity;
        this.LIZ = c0jdo;
        this.LIZIZ = c0jdu;
        this.LIZJ = appbrandSwitch;
    }
}
