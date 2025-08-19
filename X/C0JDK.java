package X;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JDK, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JDK implements BdpShowModalCallback {
    public final /* synthetic */ C0JDI LIZ;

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
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.a.LIZ.l.setTitleBarLoading(true);
            }
        });
        PermissionSettingActivity permissionSettingActivity = this.LIZ.a.LIZ;
        permissionSettingActivity.getClass();
        BdpThreadUtil.runOnWorkIO(new C0JDG(permissionSettingActivity, new C0JDV(permissionSettingActivity)));
    }

    public C0JDK(C0JDI c0jdi) {
        this.LIZ = c0jdi;
    }
}
