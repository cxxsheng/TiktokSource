package X;

import android.os.Bundle;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import ho.n;

/* renamed from: X.1DiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2267511DiM implements C0IU5 {
    public final /* synthetic */ C2267501DiL LIZ;

    public C2267511DiM(C2267501DiL c2267501DiL) {
        this.LIZ = c2267501DiL;
    }

    public final void LIZ(Bundle bundle) {
        n.b bVar;
        int iLIZJ;
        C2215191BgA.LIZJ("RH", "onRelayDataUpdate, bundle=%s", bundle);
        if (C2267501DiL.LIZ(this.LIZ.LIZIZ.get())) {
            bVar = n.b.BROWSER;
        } else {
            bVar = n.b.APP_INTENT;
        }
        C2267521DiN c2267521DiN = C2267551DiQ.LIZ;
        Bundle bundleLIZIZ = this.LIZ.LIZIZ();
        if (!c2267521DiN.LIZ()) {
            iLIZJ = -1;
        } else {
            iLIZJ = c2267521DiN.LIZJ.LIZJ(c2267521DiN.LIZ, bVar, bundleLIZIZ);
        }
        getClass();
        HandoffCallback handoffCallback = C2267571DiS.LJIIIIZZ;
        if (iLIZJ == 0 && handoffCallback != null) {
            handoffCallback.onHandoffDone();
        }
    }
}
