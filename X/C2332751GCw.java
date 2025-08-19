package X;

import com.bytedance.pia.core.api.bridge.PiaMethod;

/* renamed from: X.1GCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final /* synthetic */ class C2332751GCw implements InterfaceC1508420pFN {
    public final /* synthetic */ C1GCT LIZ;
    public final /* synthetic */ Object LIZIZ;
    public final /* synthetic */ InterfaceC1508420pFN LIZJ;

    public /* synthetic */ C2332751GCw(C1GCT c1gct, String str, Object obj, long j, InterfaceC1508420pFN interfaceC1508420pFN) {
        this.LIZ = c1gct;
        this.LIZIZ = obj;
        this.LIZJ = interfaceC1508420pFN;
    }

    @Override // X.InterfaceC1508420pFN
    public final void accept(Object obj) {
        C1GCT c1gct = this.LIZ;
        InterfaceC1508420pFN interfaceC1508420pFN = this.LIZJ;
        c1gct.getClass();
        PiaMethod.Error error = (PiaMethod.Error) obj;
        c1gct.LIZJ(error.getCode(), null, error.getMessage(), error.getCause());
        C1GCT.LIZLLL(interfaceC1508420pFN, error);
    }
}
