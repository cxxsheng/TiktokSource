package X;

import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JDI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JDI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0JDV a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZ.l.setTitleBarLoading(false);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setTitle(C496360JRv.LJIIJJI(R.string.__res_0x7f115a9a));
        builder.showCancel(true);
        builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a31));
        builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115b5f));
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(this.a.LIZ, builder.build(), new C0JDK(this));
    }

    public C0JDI(C0JDV c0jdv) {
        this.a = c0jdv;
    }
}
