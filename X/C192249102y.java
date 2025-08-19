package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendCampaignBanner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192249102y {
    public static final /* synthetic */ int LIZIZ = 0;
    public final RecommendCampaignBanner LIZ;

    public final Keva LIZ() {
        RecommendCampaignBanner recommendCampaignBanner = this.LIZ;
        Intrinsics.checkNotNullParameter(recommendCampaignBanner, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_campaign_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(recommendCampaignBanner.getActivityType());
        sb.append('_');
        sb.append(recommendCampaignBanner.getActivityVersion());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public C192249102y(RecommendCampaignBanner config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
