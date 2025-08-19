package com.bytedance.android.live.openplatform.impl.minigameanchor.preview;

import X.AbstractC1465370o7w;
import X.C1467810oBs;
import X.C1637570sbg;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewMiniGameContextService extends AbstractC1465370o7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewMiniGameContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void LJI(String str, String str2) {
        Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
        Observable<C941030aUE<Object>> observablePreviewSwitchTask = ((MiniGameAnchorApi) C1467810oBs.LIZ().LIZ(MiniGameAnchorApi.class)).previewSwitchTask(str, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observablePreviewSwitchTask.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(237), 423), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(238), 423));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }
}
