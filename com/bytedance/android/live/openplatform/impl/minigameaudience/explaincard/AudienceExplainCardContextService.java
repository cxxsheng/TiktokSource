package com.bytedance.android.live.openplatform.impl.minigameaudience.explaincard;

import X.AbstractC1465370o7w;
import X.C0AE5;
import X.C1471820oIL;
import X.C1616760s47;
import X.C1626410sJg;
import X.C268930AZc;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.utils.MiniGameLiveJsBridgeUtils;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceExplainCardContextService extends AbstractC1465370o7w {
    public C1471820oIL a;
    public boolean b;

    public final void LJI() {
        Observable<C1626410sJg> observableLIZ;
        Disposable disposableSubscribe;
        C268930AZc.LIZJ("AudienceExplainCardContextService", "call initExplainCard");
        C0AE5 c0ae5 = new C0AE5();
        c0ae5.a = 1;
        c0ae5.b = 9;
        C1616760s47<C1626410sJg> c1616760s47LIZ = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(getOpenPlatformContext().c).LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
        if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 17), 426))) != null) {
            autoDispose(disposableSubscribe);
        }
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("loop_card_content", new ALambdaS914S0100000_30(this, 973)));
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("click_bottom_right_card", new ALambdaS914S0100000_30(this, 974)));
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("close_bottom_right_card", new ALambdaS914S0100000_30(this, 975)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceExplainCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }
}
