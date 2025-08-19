package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincard;

import X.AbstractC1465370o7w;
import X.C0AE5;
import X.C12M5;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469930oFI;
import X.C1471820oIL;
import X.C1474120oM3;
import X.C1616760s47;
import X.C1626410sJg;
import X.C1637570sbg;
import X.C18485075s;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1623930sFg;
import Y.AConsumerS117S0100000_30;
import android.graphics.Bitmap;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.ShelfApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.UpdateShelfCardStatusResponse;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorExplainCardContextService extends AbstractC1465370o7w {
    public boolean a;
    public C1471820oIL b;

    public final void LJI() {
        Observable<C1626410sJg> observableLIZ;
        Disposable disposableSubscribe;
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(getOpenPlatformContext().c);
        C0AE5 c0ae5 = new C0AE5();
        c0ae5.a = 1;
        c0ae5.b = 3;
        C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgCardStateDispatcher.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
        if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 8), 388))) != null) {
            autoDispose(disposableSubscribe);
        }
        AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(198);
        Observable<C18485075s> observableObserveOn = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("click_anchor_microapp_card").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLJII = RxUtilKt.LJII(observableObserveOn, new ALambdaS147S1100000_22("click_anchor_microapp_card", (String) aFLambdaS388S0000000_30, (Function1<? super C18485075s, Unit>) 3));
        Intrinsics.checkNotNullExpressionValue(disposableLJII, "subscribeOnErrorNoOp(...)");
        autoDispose(disposableLJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorExplainCardContextService(OpenPlatformContext openPlatformContext) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 872));
        }
    }

    public final void LJII(long j, long j2, Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<UpdateShelfCardStatusResponse>> observableUpdateShelfCardStatus = ((ShelfApi) C1474120oM3.LIZ().LIZ(ShelfApi.class)).updateShelfCardStatus(getOpenPlatformContext().f, j, j2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableUpdateShelfCardStatus.compose(new C945080aal()).doOnError(new C1469930oFI(new ALambdaS861S0100000_30(this, 588))).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 873), 388), new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(function1, (Function1<? super Bitmap, Unit>) 49), 388));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }
}
