package X;

import android.os.SystemClock;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277410jEm extends AbstractC1268410j0G {
    public final long LIZ;
    public final long LIZIZ;
    public boolean LJ;
    public final int LIZJ = -1;
    public final int LIZLLL = -2;
    public long LJFF = -1;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        long j = this.LIZ;
        if (this.LJFF > 0 && SystemClock.elapsedRealtime() - this.LJFF < this.LIZIZ * 1000) {
            return this.LIZLLL;
        }
        if (!this.LJ) {
            Nita.INSTANCE.getClass();
            Nita.LJFF = true;
            actionContext.LIZIZ().postDelayed(new Runnable() { // from class: X.0jEn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Nita.INSTANCE.getClass();
                    Nita.LJFF = false;
                    this.a.LJ = false;
                }
            }, j);
            this.LJ = true;
            this.LJFF = SystemClock.elapsedRealtime();
            return 0;
        }
        return this.LIZJ;
    }

    public C1277410jEm(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
