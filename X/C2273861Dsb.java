package X;

import com.ss.android.ugc.aweme.experiment.UIRefreshMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Dsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273861Dsb {
    public final int LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final RunnableC2273871Dsc LJ;

    public final boolean LIZ() {
        int i = this.LIZLLL;
        this.LIZLLL = i - 1;
        if (i > 0) {
            return true;
        }
        if (!this.LIZJ) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            RunnableC2273871Dsc runnableC2273871Dsc = this.LJ;
            c978530bSi.getClass();
            C978530bSi.LIZ(runnableC2273871Dsc);
            C978530bSi.LIZIZ(this.LJ, this.LIZ * 1000);
            this.LIZJ = true;
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Dsc] */
    public C2273861Dsb(String tag, int i, int i2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LJ = new Runnable() { // from class: X.1Dsc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2273861Dsb c2273861Dsb = this.a;
                c2273861Dsb.LIZLLL = RangesKt___RangesKt.coerceAtLeast(c2273861Dsb.LIZIZ, 1);
                this.a.LIZJ = false;
                UIRefreshMonitor.LIZ();
            }
        };
    }
}
