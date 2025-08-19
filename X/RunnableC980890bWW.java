package X;

import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC980890bWW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyC2Fragment a;
    public final /* synthetic */ C980850bWS b;

    public RunnableC980890bWW(NearbyC2Fragment nearbyC2Fragment, C980850bWS c980850bWS) {
        this.a = nearbyC2Fragment;
        this.b = c980850bWS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CrashlyticsWrapper.log("try scroll diamond triggered by halfscreen");
        this.a.eW(Integer.valueOf(this.b.LJ()));
        this.a.y = null;
    }
}
