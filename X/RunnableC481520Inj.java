package X;

import android.app.Activity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Inj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC481520Inj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Runnable c;

    @Override // java.lang.Runnable
    public final void run() {
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle(null);
        builder.setContent(this.a);
        builder.showCancel(true);
        builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115a1c));
        builder.setCancelColor(null);
        builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f11598c));
        builder.setConfirmColor(null);
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(this.b, builder.build(), new BdpShowModalCallback() { // from class: X.0Ink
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
                Runnable runnable = this.LIZ.c;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
    }

    public RunnableC481520Inj(String str, Activity activity, Runnable runnable) {
        this.a = str;
        this.b = activity;
        this.c = runnable;
    }
}
