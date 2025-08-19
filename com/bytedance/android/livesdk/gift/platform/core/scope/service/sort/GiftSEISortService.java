package com.bytedance.android.livesdk.gift.platform.core.scope.service.sort;

import X.C07VH;
import X.C1643550slK;
import X.C1646440spz;
import X.InterfaceC21066517Pg;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftSEISortService implements C07VH {
    public final C1643550slK a;
    public final InterfaceC21066517Pg b;
    public final CompositeDisposable c;
    public final boolean d;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        if (this.d) {
            RxUtilKt.LIZIZ(this.b.Ox("gift_sort_info").subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 426), 235)), this.c);
        }
    }

    public GiftSEISortService(C1643550slK giftListSortService, InterfaceC21066517Pg seiService) {
        Intrinsics.checkNotNullParameter(giftListSortService, "giftListSortService");
        Intrinsics.checkNotNullParameter(seiService, "seiService");
        this.a = giftListSortService;
        this.b = seiService;
        this.c = new CompositeDisposable();
        this.d = ((Boolean) C1646440spz.LJJLIIIIJ.getValue(null, C1646440spz.LIZ[58])).booleanValue();
    }
}
