package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650370swK implements InterfaceC1650390swM, C07VH {
    public final C21196417qR a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650390swM
    public final Observable<C21178717na> observeExchangeInfo() {
        return this.a.l;
    }

    public C1650370swK(C21196417qR rechargeDataStore) {
        Intrinsics.checkNotNullParameter(rechargeDataStore, "rechargeDataStore");
        this.a = rechargeDataStore;
    }
}
