package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651180sxd implements InterfaceC1651200sxf, C07VH {
    public final C1651210sxg a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1651200sxf
    public final void sendLog(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public C1651180sxd(C1651210sxg groupCardDataStore) {
        Intrinsics.checkNotNullParameter(groupCardDataStore, "groupCardDataStore");
        this.a = groupCardDataStore;
    }

    @Override // X.InterfaceC1651200sxf
    public final void selectGroupCard(int i, String str, long j) {
        C1651210sxg c1651210sxg = this.a;
        C1651190sxe c1651190sxe = new C1651190sxe();
        c1651190sxe.LIZJ(i);
        c1651190sxe.LIZLLL(str);
        c1651190sxe.LJ(j);
        c1651210sxg.getClass();
    }
}
