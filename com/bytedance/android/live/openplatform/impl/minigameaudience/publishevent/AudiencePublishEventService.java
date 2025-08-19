package com.bytedance.android.live.openplatform.impl.minigameaudience.publishevent;

import X.AbstractC1465370o7w;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.utils.MiniGameLiveJsBridgeUtils;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudiencePublishEventService extends AbstractC1465370o7w {
    public final String a;

    public final void LJI() {
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("preload_mg", new ALambdaS914S0100000_30(this, 979)));
        autoDispose(MiniGameLiveJsBridgeUtils.LIZ("live_open_mg", new ALambdaS914S0100000_30(this, 980)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiencePublishEventService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "AudiencePublishEventService";
    }
}
