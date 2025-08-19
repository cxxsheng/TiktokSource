package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendCampaignBanner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192250102z implements C100K {
    public final String a;
    public RecommendCampaignBanner b;

    public C192250102z() {
        this("");
    }

    @Override // X.C100K
    public final String id() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_campaign_");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C100K
    public final boolean areItemTheSame(C100K c100k) {
        return C100H.LIZ(this, c100k);
    }

    public C192250102z(String activityType) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        this.a = activityType;
    }

    @Override // X.C100K
    public final boolean areContentsTheSame(C100K other) {
        String activityVersion;
        C192250102z c192250102z;
        RecommendCampaignBanner recommendCampaignBanner;
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(other.id(), id())) {
            String activityVersion2 = null;
            if ((other instanceof C192250102z) && (c192250102z = (C192250102z) other) != null && (recommendCampaignBanner = c192250102z.b) != null) {
                activityVersion = recommendCampaignBanner.getActivityVersion();
            } else {
                activityVersion = null;
            }
            RecommendCampaignBanner recommendCampaignBanner2 = this.b;
            if (recommendCampaignBanner2 != null) {
                activityVersion2 = recommendCampaignBanner2.getActivityVersion();
            }
            if (Intrinsics.areEqual(activityVersion, activityVersion2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
