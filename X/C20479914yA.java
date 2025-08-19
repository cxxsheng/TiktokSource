package X;

import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.14yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20479914yA implements InterfaceC1222240hnn {
    public final ConcurrentLinkedQueue<InterfaceC20480014yB> LIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<InterfaceC20480114yC> LIZIZ = new ConcurrentLinkedQueue<>();
    public LuckyTimerStatus LIZJ;
    public final C20473814xB LIZLLL;

    @Override // X.InterfaceC1222240hnn
    public final LuckyTimerStatus LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1222240hnn
    public final C20473814xB LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1222240hnn
    public final List<String> LIZ() {
        C20489114ze c20489114zeLIZLLL = this.LIZLLL.LIZLLL();
        if (c20489114zeLIZLLL != null) {
            return c20489114zeLIZLLL.LJIIJ();
        }
        return null;
    }

    public C20479914yA(C20473814xB c20473814xB) {
        this.LIZLLL = c20473814xB;
    }

    @Override // X.InterfaceC1222240hnn
    public final boolean LIZLLL(C20480314yE c20480314yE) {
        boolean z;
        synchronized (this.LIZ) {
            z = !this.LIZ.contains(c20480314yE);
            if (z) {
                this.LIZ.add(c20480314yE);
            }
        }
        return z;
    }

    public final void LJ(LuckyTimerStatus luckyTimerStatus) {
        this.LIZJ = luckyTimerStatus;
        Iterator<InterfaceC20480014yB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(luckyTimerStatus);
        }
    }
}
