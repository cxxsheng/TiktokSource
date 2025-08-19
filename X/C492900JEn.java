package X;

import Y.ARunnableS347S0100000_11;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.minigame.merge.miniapp.view.LaunchLoadingView;

/* renamed from: X.0JEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492900JEn implements BdpBitmapLoadCallback {
    public final /* synthetic */ LaunchLoadingView LIZ;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onFail(Exception exc) {
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onSuccess() {
        C0J9U.LIZLLL(new ARunnableS347S0100000_11(this, 35), true);
    }

    public C492900JEn(LaunchLoadingView launchLoadingView) {
        this.LIZ = launchLoadingView;
    }
}
