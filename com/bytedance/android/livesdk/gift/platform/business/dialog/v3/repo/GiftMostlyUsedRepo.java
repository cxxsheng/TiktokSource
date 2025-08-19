package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo;

import X.C07VH;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1637570sbg;
import X.C1643180skj;
import X.C1647440srb;
import X.C17HY;
import X.C2511309m0;
import X.C945080aal;
import X.InterfaceC1643320skx;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0102200_32;
import kotlin.jvm.internal.ALambdaS1S0002100_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class GiftMostlyUsedRepo implements C07VH {
    public final InterfaceC1643320skx a;
    public final C1647440srb b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    public GiftMostlyUsedRepo(InterfaceC1643320skx giftListRepository, C1647440srb giftReceiverService) {
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftReceiverService, "giftReceiverService");
        this.a = giftListRepository;
        this.b = giftReceiverService;
        this.c = new CompositeDisposable();
    }

    public final void LIZIZ(int i, int i2, long j) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("sort_strategy", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/mostly_used_page/pin_page_top/", TypesJVMKt.getJavaType(Reflection.typeOf(C2511309m0.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLJJIZ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS1S0002100_32(i2, i, j, 0), 196), new AConsumerS119S0100000_32((Function1) new ALambdaS1S0002100_32(i, i2, j, 1), 196)), this.c);
    }

    public final void LIZ(int i, int i2, long j, long j2) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("action", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("gift_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/mostly_used_page/operate_gift/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLJJIZ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS0S0102200_32(this, j, j2, i, i2, 0), 196), new AConsumerS119S0100000_32((Function1) new ALambdaS0S0102200_32(this, j, i, i2, j2, 1), 196)), this.c);
    }
}
