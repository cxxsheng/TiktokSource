package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1CDK, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CDK implements InterfaceC2230871CDa {
    public final /* synthetic */ C1CDA LIZ;
    public final /* synthetic */ C1CDB LIZIZ;

    @Override // X.InterfaceC2230871CDa
    public final boolean LIZ() {
        Activity activityLIZIZ = this.LIZIZ.LIZIZ();
        if (this.LIZIZ.c && activityLIZIZ != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activityLIZIZ, new Runnable() { // from class: X.1CDT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.LIZ();
                }
            });
            return true;
        }
        return false;
    }

    public C1CDK(C1CDB c1cdb, C1CD7 c1cd7) {
        this.LIZIZ = c1cdb;
        this.LIZ = c1cd7;
    }
}
