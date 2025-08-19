package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.worker.Worker;

/* renamed from: X.1GCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final /* synthetic */ class C2332771GCy implements InterfaceC1508420pFN {
    public final /* synthetic */ Worker LIZ;
    public final /* synthetic */ InterfaceC1508420pFN LIZIZ;

    public /* synthetic */ C2332771GCy(InterfaceC1508420pFN interfaceC1508420pFN, Worker worker) {
        this.LIZ = worker;
        this.LIZIZ = interfaceC1508420pFN;
    }

    @Override // X.InterfaceC1508420pFN
    public final void accept(Object obj) {
        Worker worker = this.LIZ;
        InterfaceC1508420pFN interfaceC1508420pFN = this.LIZIZ;
        String str = (String) obj;
        worker.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(worker.LJII);
        sb.append("Handle message from worker (Message: ");
        sb.append(str);
        sb.append(")");
        C1GBK.LJFF(StringBuilderCache.release(sb));
        interfaceC1508420pFN.accept(str);
    }
}
