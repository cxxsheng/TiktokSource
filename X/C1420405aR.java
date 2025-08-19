package X;

import Y.ARunnableS144S0200000_2;
import Y.ARunnableS6S1400000_2;
import Y.ARunnableS75S0300000_2;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;

/* renamed from: X.05aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1420405aR implements BdpCustomLaunchViewConfig.LaunchLoadingListener {
    public BdpCustomLaunchViewConfig.ILaunchLoadingController LIZ;
    public final /* synthetic */ FrameLayout LIZIZ;
    public final /* synthetic */ View LIZJ;
    public final /* synthetic */ View LIZLLL;
    public final /* synthetic */ C1800910wr8 LJ;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig.LaunchLoadingListener
    public final void onLoadingEnd() {
        BdpThreadUtil.runOnUIThread(new ARunnableS144S0200000_2(this.LIZIZ, this.LIZJ, 7));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig.LaunchLoadingListener
    public final void onLoadingStart(BdpCustomLaunchViewConfig.ILaunchLoadingController iLaunchLoadingController) {
        this.LIZ = iLaunchLoadingController;
        BdpThreadUtil.runOnUIThread(new ARunnableS75S0300000_2(this, this.LIZIZ, this.LIZJ, 2));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig.LaunchLoadingListener
    public final void onLoadingFail(String str) {
        BdpThreadUtil.runOnUIThread(new ARunnableS6S1400000_2(this, this.LIZIZ, this.LIZJ, str, this.LIZLLL, 1));
    }

    public C1420405aR(C1800910wr8 c1800910wr8, FrameLayout frameLayout, View view, View view2) {
        this.LJ = c1800910wr8;
        this.LIZIZ = frameLayout;
        this.LIZJ = view;
        this.LIZLLL = view2;
    }
}
