package X;

import com.bytedance.android.bst.impl.pipeline.SampleMachine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1F2Y, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2Y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SampleMachine a;

    public C1F2Y(SampleMachine sampleMachine) {
        this.a = sampleMachine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SampleMachine sampleMachine = this.a;
        if (sampleMachine.LIZ && !sampleMachine.LIZIZ.isEmpty()) {
            SampleMachine sampleMachine2 = this.a;
            if (sampleMachine2.LJI) {
                sampleMachine2.LJI = false;
                System.currentTimeMillis();
                this.a.LIZJ(true);
                return;
            }
            sampleMachine2.LIZJ(false);
            return;
        }
        SampleMachine sampleMachine3 = this.a;
        sampleMachine3.LJIIIIZZ = false;
        C2219781BnZ c2219781BnZ = sampleMachine3.LIZJ;
        if (c2219781BnZ == null) {
            return;
        }
        c2219781BnZ.cancel();
    }
}
