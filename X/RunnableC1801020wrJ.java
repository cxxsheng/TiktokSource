package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.aweme.minigame.merge.reenter.ReenterGameDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1801020wrJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RoundedImageView a;
    public final /* synthetic */ ReenterGameDialog b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.mBdpAppContext.getAppInfo().getIcon() != null) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.b.mBdpAppContext.getAppInfo().getIcon(), this.a);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0wrO
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception exc) {
                    this.LIZ.a.setVisibility(8);
                }
            });
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.b.mActivity, bdpLoadImageOptions);
            return;
        }
        this.a.setVisibility(8);
    }

    public RunnableC1801020wrJ(ReenterGameDialog reenterGameDialog, RoundedImageView roundedImageView) {
        this.b = reenterGameDialog;
        this.a = roundedImageView;
    }
}
