package X;

import com.bytedance.apm6.cpu.exception.StateType;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282440jMt extends AbstractC1282450jMu {
    public final C1282460jMv LIZIZ;
    public volatile boolean LIZJ;

    @Override // X.InterfaceC1282470jMw
    public final StateType provideType() {
        return StateType.COOL_DOWN;
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZJ() {
        super.LIZJ();
        C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.LIZIZ);
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZ(boolean z) {
        super.LIZ(z);
        this.LIZJ = z;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0jMv] */
    public C1282440jMt(final C1282520jN1 c1282520jN1) {
        final long j;
        super(c1282520jN1);
        if (this.LIZJ) {
            j = 1200000;
        } else {
            j = 120000;
        }
        this.LIZIZ = new AbstractRunnableC1267520iyp(j) { // from class: X.0jMv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1282440jMt c1282440jMt = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cool down task run, is back?: ");
                sb.append(this.b.LIZJ);
                c1282440jMt.LIZLLL(StringBuilderCache.release(sb));
                C1282520jN1 c1282520jN12 = c1282520jN1;
                synchronized (c1282520jN12) {
                    c1282520jN12.LIZ(c1282520jN12.LJIIJJI);
                }
            }
        };
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZIZ(C1282330jMi c1282330jMi, boolean z) {
        super.LIZIZ(c1282330jMi, z);
        C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(this.LIZIZ);
    }
}
