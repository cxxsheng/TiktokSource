package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service;

import X.C07VH;
import X.C1651730syW;
import X.InterfaceC1651050sxQ;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTabDataUseCase implements InterfaceC1651050sxQ, C07VH {
    public final GiftTabDataStore a;
    public final GiftDialogStateDataStore b;
    public final CompositeDisposable c;
    public boolean d;

    @Override // X.InterfaceC1651050sxQ
    public final Observable<C1651730syW> observeTabList() {
        return this.a.j;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.a.n.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 341), CameraPositionSearchWaitTime.DEFAULT)), this.c);
    }

    public GiftTabDataUseCase(GiftTabDataStore giftTabDataStore, GiftDialogStateDataStore giftDialogStateDataStore) {
        Intrinsics.checkNotNullParameter(giftTabDataStore, "giftTabDataStore");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        this.a = giftTabDataStore;
        this.b = giftDialogStateDataStore;
        this.c = new CompositeDisposable();
        this.d = true;
    }
}
