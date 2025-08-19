package X;

import Y.ACallableS414S0100000_27;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295660jiD {
    public final String LIZ;
    public final int LIZIZ;
    public final EventJsonBuilder LIZJ;

    public final void LIZIZ() {
        Task.callInBackground(new ACallableS414S0100000_27(this, 37));
    }

    public final void LIZ(Exception exc) {
        if (exc != null) {
            String strLIZJ = C1079690e5s.LIZJ(exc);
            if (strLIZJ != null) {
                this.LIZJ.addValuePair("log_id", strLIZJ);
            }
            String strLIZIZ = C1079690e5s.LIZIZ(exc);
            if (strLIZIZ != null) {
                this.LIZJ.addValuePair("err_msg", strLIZIZ);
            }
            this.LIZJ.addValuePair("err_code", Integer.valueOf(C1079690e5s.LIZ(exc)));
        }
    }

    public C1295660jiD(String event, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = i;
        this.LIZJ = EventJsonBuilder.newBuilder();
    }
}
