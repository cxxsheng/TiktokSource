package X;

import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224550hrW {
    public static final void LIZ(SmartRoute smartRoute, SocialCampaignExpressParam param) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LIZ()) {
            smartRoute.withParam("activity_id", param.a);
            smartRoute.withParam(MiPushMessage.KEY_TOPIC, param.b);
            smartRoute.withParam("task_token", param.c);
        }
    }
}
