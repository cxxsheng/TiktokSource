package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC977680bRL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2Fragment a;
    public final /* synthetic */ C978060bRx b;

    public RunnableC977680bRL(NearbyC2Fragment nearbyC2Fragment, C978060bRx c978060bRx) {
        this.a = nearbyC2Fragment;
        this.b = c978060bRx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CrashlyticsWrapper.log("try scroll top triggered by halfscreen");
        NearbyC2Fragment nearbyC2Fragment = this.a;
        Integer numValueOf = Integer.valueOf(this.b.LIZLLL());
        InterfaceC980900bWX interfaceC980900bWX = nearbyC2Fragment.E;
        if (interfaceC980900bWX != null) {
            interfaceC980900bWX.AF(numValueOf, null, true, 0, 0);
        }
        final NearbyC2Fragment nearbyC2Fragment2 = this.a;
        nearbyC2Fragment2.G = new Runnable() { // from class: X.0bRK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC980900bWX interfaceC980900bWX2 = nearbyC2Fragment2.E;
                if (interfaceC980900bWX2 != null) {
                    interfaceC980900bWX2.Fb(FeedTab.RECOMMEND.getTabId());
                }
            }
        };
        nearbyC2Fragment2.z = null;
    }
}
