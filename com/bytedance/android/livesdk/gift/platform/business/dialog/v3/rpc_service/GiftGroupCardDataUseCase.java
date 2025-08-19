package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service;

import X.C07VH;
import X.C1651190sxe;
import X.InterfaceC20989616yB;
import Y.AFunctionS465S0100000_33;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftGroupCardDataUseCase implements InterfaceC20989616yB, C07VH {
    public final GiftGroupCardDataStore a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20989616yB
    public final Observable<C1651190sxe> ObservableSelectGroupCard() {
        Observable map = this.a.g.map(new AFunctionS465S0100000_33(AFLambdaS397S0000000_39.get$arr$(158), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public GiftGroupCardDataUseCase(GiftGroupCardDataStore groupCardDataStore) {
        Intrinsics.checkNotNullParameter(groupCardDataStore, "groupCardDataStore");
        this.a = groupCardDataStore;
    }
}
