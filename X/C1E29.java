package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;

/* renamed from: X.1E29, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E29 extends AbstractC2278851E1o {
    public boolean LJFF;
    public boolean LJII;
    public final long LIZLLL = 800;
    public final PthreadTimer LJ = new PthreadTimer("ask/DelayTask");
    public int LJI = 2;
    public final Function0<Unit> LJIIIIZZ = new ALambdaS880S0100000_49(this, 68);

    @Override // X.AbstractC2278851E1o
    public final void LJ() {
        this.LJI = 2;
    }

    @Override // X.AbstractC2278851E1o
    public final boolean LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC2278851E1o
    public final void LJFF() {
        super.LJFF();
        this.LJ.cancel();
        this.LJI = 2;
    }

    @Override // X.AbstractC2278851E1o
    public final void LJI() {
        this.LJI = 1;
        if (!this.LJFF && this.LJII) {
            this.LJIIIIZZ.invoke();
        }
    }

    @Override // X.AbstractC2278851E1o
    public final void LJII() {
        this.LJFF = false;
        this.LJII = false;
        this.LJI = 1;
        this.LJ.schedule(new TransmitTimerTask() { // from class: X.1E2A
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    C1E29 c1e29 = this.b;
                    if (!c1e29.LJFF) {
                        if (c1e29.LJI == 1) {
                            c1e29.LJIIIIZZ.invoke();
                        } else {
                            c1e29.LJII = true;
                        }
                    }
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, this.LIZLLL);
    }
}
