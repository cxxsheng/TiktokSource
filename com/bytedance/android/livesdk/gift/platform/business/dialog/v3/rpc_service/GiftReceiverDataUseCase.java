package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service;

import X.C07VH;
import X.C1647370srU;
import X.C1647430sra;
import X.C1649250suW;
import X.C1649280suZ;
import X.C1649290sua;
import X.C1649300sub;
import X.InterfaceC1649260suX;
import Y.AFunctionS464S0100000_32;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftReceiverDataUseCase implements InterfaceC1649260suX, C07VH {
    public final C1649250suW a;
    public final C1647430sra b;
    public final C1647370srU c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1649260suX
    public final Observable<C1649280suZ> observeCurrentReceiver() {
        return this.a.f3541m;
    }

    @Override // X.InterfaceC1649260suX
    public final Observable<C1649290sua> observeEntranceReceiverList() {
        Observable map = this.a.l.map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 340), 17));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1649260suX
    public final Observable<C1649300sub> observeReceiverMode() {
        Observable map = this.b.g.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(142), 17));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public GiftReceiverDataUseCase(C1649250suW giftPanelReceiverService, C1647430sra giftReceiverModeService, C1647370srU giftAllMicService) {
        Intrinsics.checkNotNullParameter(giftPanelReceiverService, "giftPanelReceiverService");
        Intrinsics.checkNotNullParameter(giftReceiverModeService, "giftReceiverModeService");
        Intrinsics.checkNotNullParameter(giftAllMicService, "giftAllMicService");
        this.a = giftPanelReceiverService;
        this.b = giftReceiverModeService;
        this.c = giftAllMicService;
    }
}
