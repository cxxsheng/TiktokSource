package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service;

import X.C07VH;
import X.C21200317r4;
import X.C21207217sB;
import X.C21207517sE;
import X.InterfaceC21185417of;
import Y.AFunctionS474S0100000_42;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PrivilegeDataUseCase implements InterfaceC21185417of, C07VH {
    public final C21200317r4 a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21185417of
    public final Observable<C21207217sB> observePayGrade() {
        Observable map = this.a.l.map(new AFunctionS474S0100000_42(AFLambdaS402S0000000_43.get$arr$(113), 3));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21185417of
    public final Observable<C21207517sE> observeTouchPositionInfo() {
        Observable map = this.a.k.map(new AFunctionS474S0100000_42(AFLambdaS402S0000000_43.get$arr$(114), 3));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public PrivilegeDataUseCase(C21200317r4 profitDataStore) {
        Intrinsics.checkNotNullParameter(profitDataStore, "profitDataStore");
        this.a = profitDataStore;
    }
}
