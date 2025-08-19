package com.bytedance.android.live.openplatform.impl.miniappaudience.openapi;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.openapi.AbsOpenApiHandler;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppAudienceOpenApiHandler extends AbsOpenApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAudienceOpenApiHandler(OpenPlatformContext openPlatformContext, String appId) {
        super(openPlatformContext, appId);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        LIZIZ("getSelfCommentCountDuringPluginRunning", new ALambdaS155S1100000_30(openPlatformContext, appId, 18));
    }
}
