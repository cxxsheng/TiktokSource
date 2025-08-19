package X;

import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.pia.core.worker.Worker;
import com.google.gson.JsonObject;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1GCN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCN implements InterfaceC2332831GDe {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Worker LIZIZ;

    @Override // X.InterfaceC2332831GDe
    public final void close() {
        this.LIZ.compareAndSet(false, true);
    }

    public C1GCN(Worker worker) {
        this.LIZIZ = worker;
    }

    @Override // X.InterfaceC2332831GDe
    public final void LIZ(final C1GD4 c1gd4) {
        Worker worker = this.LIZIZ;
        worker.LJ.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GD9
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                C1GCN c1gcn = this.LIZ;
                InterfaceC1508420pFN interfaceC1508420pFN = c1gd4;
                if (!c1gcn.LIZ.get() && obj != null) {
                    interfaceC1508420pFN.accept(obj);
                }
            }
        });
    }

    @Override // X.InterfaceC2332831GDe
    public final void LIZIZ(JsonObject jsonObject) {
        if (this.LIZ.get()) {
            return;
        }
        this.LIZIZ.LJFF.sendWorkerBridgeMessage(WorkerUtils.LIZIZ(jsonObject));
    }
}
