package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1375790lnS implements InterfaceC1375780lnR {
    public abstract void LIZ(String str, C1375900lnd c1375900lnd, String str2);

    @Override // X.InterfaceC1375780lnR
    public final void LJLJLLL(int i, String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // X.InterfaceC1375780lnR
    public final void LJLLI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LIZ(uuid, null, "timeout");
    }

    @Override // X.InterfaceC1375780lnR
    public final void LJLLILLLL(String uuid, C1375900lnd result) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(result, "result");
        LIZ(uuid, result, null);
    }

    @Override // X.InterfaceC1375780lnR
    public final void LJLL(int i, String uuid, String errorMsg) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LIZ(uuid, null, errorMsg);
    }
}
