package X;

import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bRN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC977700bRN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2PageControlComponent a;
    public final /* synthetic */ C978060bRx b;

    public RunnableC977700bRN(NearbyC2PageControlComponent nearbyC2PageControlComponent, C978060bRx c978060bRx) {
        this.a = nearbyC2PageControlComponent;
        this.b = c978060bRx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CrashlyticsWrapper.log("try scroll top triggered by halfscreen");
        NearbyC2PageControlComponent nearbyC2PageControlComponent = this.a;
        int iLIZLLL = this.b.LIZLLL();
        int i = this.b.LJI;
        InterfaceC980900bWX interfaceC980900bWXQy = nearbyC2PageControlComponent.b.Qy();
        if (interfaceC980900bWXQy != null) {
            interfaceC980900bWXQy.TO0(Integer.valueOf(iLIZLLL), true, 0, i);
        }
        nearbyC2PageControlComponent.i = new RunnableC977690bRM(false, nearbyC2PageControlComponent, iLIZLLL, i);
        this.a.l = null;
    }
}
