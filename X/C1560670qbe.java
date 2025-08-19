package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0qbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560670qbe {
    public final InterfaceC1560910qc2 LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public final void LIZIZ() {
        if (this.LIZLLL.get()) {
            this.LIZIZ = 0;
            Handler handler = C1560830qbu.LIZ.LIZ.LIZ;
            if (handler != null) {
                HandlerMethodProxy.removeMessages(handler, 2);
            }
            this.LIZLLL.set(false);
        }
    }

    public final void LIZ() {
        this.LIZIZ = this.LIZIZ + 1;
        long jFloor = (long) Math.floor((Math.random() + 0.5d) * Math.pow(2.0d, Math.min(r2 - 2, 8)) * 5.0d);
        int i = (int) (this.LIZJ + jFloor);
        this.LIZJ = i;
        if (i > 5115) {
            LIZIZ();
            return;
        }
        AbstractC1561250qca abstractC1561250qca = new AbstractC1561250qca() { // from class: X.0qbf
            @Override // X.AbstractC1561250qca
            public final int LIZIZ() {
                return 2;
            }

            @Override // X.AbstractC1561250qca
            public final void LIZ() {
                this.LIZIZ.LIZ.execute();
                this.LIZIZ.LIZ();
            }
        };
        long j = jFloor * 1000;
        C1570170qqy c1570170qqy = C1560830qbu.LIZ.LIZ;
        if (j < 0) {
            c1570170qqy.getClass();
        } else {
            c1570170qqy.LIZIZ(abstractC1561250qca, j, 0L);
        }
    }

    public C1560670qbe(InterfaceC1560910qc2 interfaceC1560910qc2) {
        this.LIZ = interfaceC1560910qc2;
    }
}
