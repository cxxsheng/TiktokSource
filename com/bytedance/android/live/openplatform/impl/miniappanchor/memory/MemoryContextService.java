package com.bytedance.android.live.openplatform.impl.miniappanchor.memory;

import X.AbstractC1465370o7w;
import X.C12M5;
import X.C1471200oHL;
import X.C1473970oLo;
import X.C1474120oM3;
import X.C1475410oO8;
import X.C1566205xx;
import X.C1637570sbg;
import X.C268930AZc;
import X.C639520Ovz;
import X.C945080aal;
import X.InterfaceC639510Ovy;
import X.InterfaceC639530Ow0;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.MiniAppMemoryApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS142S0110000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MemoryContextService extends AbstractC1465370o7w implements InterfaceC639510Ovy {
    public static final /* synthetic */ int c = 0;
    public MemoryStatus a;
    public Disposable b;

    @Override // X.InterfaceC639510Ovy
    public final void LIZLLL() {
        C268930AZc.LIZJ("MemoryContextService", "on start live clicked");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager;
        super.onDestroy();
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && (interfaceC639530Ow0StartLiveManager = iBroadcastService.startLiveManager()) != null) {
            ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ.remove(this);
        }
    }

    public final void LJII() {
        C268930AZc.LIZJ("MemoryContextService", "requestMemoryData begin");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<C1473970oLo>> memoryData = ((MiniAppMemoryApi) C1474120oM3.LIZ().LIZ(MiniAppMemoryApi.class)).getMemoryData();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = memoryData.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 889), 395), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 395));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new MemoryStatus(0);
    }

    public final void LJI(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        C268930AZc.LIZJ("MemoryContextService", "requestMemoryAbilityStatus begin");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<C1471200oHL>> memoryAbility = ((MiniAppMemoryApi) C1474120oM3.LIZ().LIZ(MiniAppMemoryApi.class)).getMemoryAbility(getOpenPlatformContext().f, appId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = memoryAbility.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 888), 395), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(199), 395));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService.LJIIIIZZ(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo):void");
    }

    public final void LJIIJ(int i, boolean z) {
        int i2;
        int i3 = 2;
        int i4 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (z) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                        LJIIIZ(this, 0, 0, 0, i2, new ALambdaS142S0110000_30(this, z, 5), 7);
                        return;
                    }
                    return;
                }
                if (z) {
                    i4 = 2;
                }
                LJIIIZ(this, 0, 0, i4, 0, new ALambdaS142S0110000_30(this, z, 4), 11);
                return;
            }
            if (!z) {
                i3 = 1;
            }
            LJIIIZ(this, 0, i3, 0, 0, new ALambdaS142S0110000_30(this, z, 3), 13);
            return;
        }
        if (!z) {
            i3 = 1;
        }
        LJIIIZ(this, i3, 0, 0, 0, new ALambdaS142S0110000_30(this, z, 2), 14);
    }

    public static void LJIIIZ(MemoryContextService memoryContextService, int i, int i2, int i3, int i4, Function0 function0, int i5) {
        if ((i5 & 1) != 0) {
            i = -1;
        }
        if ((i5 & 2) != 0) {
            i2 = -1;
        }
        if ((i5 & 4) != 0) {
            i3 = -1;
        }
        if ((i5 & 8) != 0) {
            i4 = -1;
        }
        memoryContextService.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMemoryAbilityStatus begin, remember miniApp=");
        sb.append(i);
        sb.append(", remember card=");
        sb.append(i2);
        sb.append(", show live data=");
        sb.append(i3);
        C268930AZc.LIZJ("MemoryContextService", StringBuilderCache.release(sb));
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<C1475410oO8>> observableUpdateMemoryAbility = ((MiniAppMemoryApi) C1474120oM3.LIZ().LIZ(MiniAppMemoryApi.class)).updateMemoryAbility(memoryContextService.getOpenPlatformContext().f, i, i2, i3, i4);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableUpdateMemoryAbility.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 890), 395), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(202), 395));
    }
}
