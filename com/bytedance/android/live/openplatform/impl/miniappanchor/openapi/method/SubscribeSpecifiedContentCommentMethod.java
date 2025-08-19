package com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.method;

import X.AbstractC1474130oM4;
import X.C1474120oM3;
import X.C1474160oM7;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.AnchorOpenApi;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class SubscribeSpecifiedContentCommentMethod extends AbstractC1474130oM4 {
    public final String LJFF;

    @Override // X.AbstractC1474130oM4
    public final String LIZJ() {
        return this.LJFF;
    }

    @Override // X.AbstractC1474130oM4
    public final void LIZIZ(JSONObject params, C1474160oM7 callback) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("keyWordList")) != null && jSONArrayOptJSONArray.length() != 0) {
            Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
            AnchorOpenApi anchorOpenApi = (AnchorOpenApi) C1474120oM3.LIZIZ().LIZ(AnchorOpenApi.class);
            String str = this.LIZLLL;
            long j = this.LIZIZ.f;
            String string = jSONArrayOptJSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Disposable disposableSubscribe = anchorOpenApi.subscribeSpecifiedContentComment(str, j, string).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 895), 397), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 896), 397));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LIZ(disposableSubscribe);
            return;
        }
        C1474160oM7.LIZIZ(callback, OpenApiErrorInfo.INCORRECT_PARAMS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeSpecifiedContentCommentMethod(OpenPlatformContext openPlatformContext, Queue<Long> callHistory, String appId) {
        super(openPlatformContext, callHistory, appId);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LJFF = "subscribeSpecifiedContentComment";
    }
}
