package com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method;

import X.AbstractC1474130oM4;
import X.C1474120oM3;
import X.C1474160oM7;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.AnchorOpenApi;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UnsubscribeSpecifiedContentCommentMethod extends AbstractC1474130oM4 {
    public final String LJFF;

    @Override // X.AbstractC1474130oM4
    public final String LIZJ() {
        return this.LJFF;
    }

    @Override // X.AbstractC1474130oM4
    public final void LIZIZ(JSONObject params, C1474160oM7 callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Disposable disposableSubscribe = ((AnchorOpenApi) C1474120oM3.LIZIZ().LIZ(AnchorOpenApi.class)).unsubscribeAllSpecifiedContentComment(this.LIZLLL, this.LIZIZ.f).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 901), 400), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 902), 400));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsubscribeSpecifiedContentCommentMethod(OpenPlatformContext openPlatformContext, Queue<Long> callHistory, String appId) {
        super(openPlatformContext, callHistory, appId);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LJFF = "unsubscribeAllSpecifiedContentComment";
    }
}
