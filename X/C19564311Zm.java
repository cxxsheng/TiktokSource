package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564311Zm implements InterfaceC19563511Ze {
    public final /* synthetic */ InterfaceC19564111Zk LIZ;
    public final /* synthetic */ List<String> LIZIZ;

    @Override // X.InterfaceC19563511Ze
    public final void onGranted() {
        ((C19563911Zi) this.LIZ).LIZ(true, new ArrayList());
    }

    @Override // X.InterfaceC19563511Ze
    public final void onDenied(String str) {
        InterfaceC19564111Zk interfaceC19564111Zk = this.LIZ;
        new ArrayList();
        ((C19563911Zi) interfaceC19564111Zk).LIZ(false, this.LIZIZ);
    }

    public C19564311Zm(C19563911Zi c19563911Zi, List list) {
        this.LIZ = c19563911Zi;
        this.LIZIZ = list;
    }
}
