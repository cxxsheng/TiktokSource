package com.bytedance.android.live.openplatform.impl.minigameanchor.explaincard;

import X.AbstractC1465370o7w;
import X.C1467810oBs;
import X.C1637570sbg;
import X.C268930AZc;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformMgClient;
import com.bytedance.android.live.openplatform.impl.minigameanchor.api.MiniGameAnchorApi;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorExplainCardContextService extends AbstractC1465370o7w {
    public final String a;
    public volatile boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorExplainCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "AnchorExplainCardContextService";
    }

    public final void LJI(Function1<? super Boolean, Unit> onCallback) {
        Intrinsics.checkNotNullParameter(onCallback, "onCallback");
        if (this.b) {
            C268930AZc.LIZJ(this.a, "start request live/card/delete");
            Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
            Observable<C941030aUE<Object>> observableDeleteExplainCard = ((MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class)).deleteExplainCard(getOpenPlatformContext().f);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableDeleteExplainCard.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (AnchorExplainCardContextService) onCallback, (Function1<? super Boolean, Unit>) 105), 421), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (AnchorExplainCardContextService) onCallback, (Function1<? super Boolean, Unit>) 106), 421));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }

    public final void LJII(String taskId, Function1<? super Boolean, Unit> onCallback) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(onCallback, "onCallback");
        if (!this.b) {
            C268930AZc.LIZJ(this.a, "start request live/card/set");
            Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
            Observable<C941030aUE<Object>> explainCard = ((MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class)).setExplainCard(getOpenPlatformContext().f, taskId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = explainCard.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (AnchorExplainCardContextService) onCallback, (Function1<? super Boolean, Unit>) 107), 421), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (AnchorExplainCardContextService) onCallback, (Function1<? super Boolean, Unit>) 108), 421));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }
}
