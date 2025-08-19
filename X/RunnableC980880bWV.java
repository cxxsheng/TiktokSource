package X;

import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageControlComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC980880bWV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2PageControlComponent a;
    public final /* synthetic */ C980850bWS b;

    public RunnableC980880bWV(NearbyC2PageControlComponent nearbyC2PageControlComponent, C980850bWS c980850bWS) {
        this.a = nearbyC2PageControlComponent;
        this.b = c980850bWS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CrashlyticsWrapper.log("try scroll diamond triggered by halfscreen");
        this.a.LJJIFFI(Integer.valueOf(this.b.LJ()));
        this.a.j = null;
    }
}
