package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650380swL implements InterfaceC1650410swO, C07VH {
    public final C21196417qR a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650410swO
    public final Observable<C21196817qV> observeRechargeIconInfo() {
        return this.a.i;
    }

    public C1650380swL(C21196417qR giftRechargeDataStore) {
        Intrinsics.checkNotNullParameter(giftRechargeDataStore, "giftRechargeDataStore");
        this.a = giftRechargeDataStore;
    }
}
