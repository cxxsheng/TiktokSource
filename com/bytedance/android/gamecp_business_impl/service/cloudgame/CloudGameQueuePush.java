package com.bytedance.android.gamecp_business_impl.service.cloudgame;

import X.C1EWE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CloudGameQueuePush extends LocalBaseInnerPushHandler {
    public static final CloudGameQueuePush a = new CloudGameQueuePush();

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "gmcp_cg_queue";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "subscription_reminder";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "appointment_to_number";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 19689L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "cloudgame_queue";
    }

    public final void LJIIIIZZ(CloudGameQueueBannerInfo bannerInfo, boolean z) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        InnerPushPriority innerPushPriority = InnerPushPriority.Priority80;
        Intrinsics.checkNotNullParameter(this, "handler");
        InnerPushRequest innerPushRequest = new InnerPushRequest("gmcp_cg_queue", innerPushPriority, new BannerWindowConfig(new CloudGameQueueBanner(this), bannerInfo, "gmcp_cg_queue"), KickInnerPushPolicy.None, null, AFLambdaS346S0000000_48.get$arr$(2));
        if (z) {
            innerPushRequest.setForceUseDialogWindow(true);
        }
        String strAddInnerPushRequest = addInnerPushRequest(innerPushRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showQueueReadyPush, id=");
        sb.append(strAddInnerPushRequest);
        C1EWE.LIZIZ(4, "CloudGameQueuePush", StringBuilderCache.release(sb));
    }
}
