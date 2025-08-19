package X;

import Y.AObjectS197S0200000_29;
import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;

/* renamed from: X.0lZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367350lZq implements InterfaceC744600T2p {
    public final /* synthetic */ ViewPager LIZ;
    public final /* synthetic */ C1375460lmv LIZIZ;

    @Override // X.InterfaceC744600T2p
    public final void LIZIZ(C1374850llw c1374850llw) {
    }

    @Override // X.InterfaceC744600T2p
    public final void LIZJ(C1374850llw c1374850llw) {
    }

    public C1367350lZq(C1375460lmv c1375460lmv, ViewPager viewPager) {
        this.LIZIZ = c1375460lmv;
        this.LIZ = viewPager;
    }

    @Override // X.InterfaceC744600T2p
    public final void LIZ(C1374850llw c1374850llw, boolean z) throws Resources.NotFoundException {
        CreativeMonitorExperiment.LJII("click_prop_tab", new AObjectS197S0200000_29(this, c1374850llw, 2));
        this.LIZ.setCurrentItem(c1374850llw.LIZLLL, true);
    }
}
