package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service;

import X.C07VH;
import X.C1650650swm;
import X.InterfaceC1650400swN;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftActivityProgressDataUseCase implements InterfaceC1650400swN, C07VH {
    public final GiftMVICarnivalDataStore a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650400swN
    public final Observable<C1650650swm> observeGiftPanelTopBar() {
        Observable map = this.a.f.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(141), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public GiftActivityProgressDataUseCase(GiftMVICarnivalDataStore carnivalDataStore) {
        Intrinsics.checkNotNullParameter(carnivalDataStore, "carnivalDataStore");
        this.a = carnivalDataStore;
    }
}
