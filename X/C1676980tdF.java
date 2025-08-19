package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676980tdF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, C1676990tdG param) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo = null;
        FeedCardEventTrackInfo feedCardEventTrackInfo = null;
        if (feedEventCardInfo != null) {
            if (!Intrinsics.areEqual(feedEventCardInfo.businessId, param.LIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("businessId=");
                sb.append(feedEventCardInfo.businessId);
                sb.append(", param.businessId=");
                sb.append(param.LIZ);
                sb.append(", error!");
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                feedEventCardInfo.businessId = param.LIZ;
            }
            if (!feedEventCardInfo.isFeedCardTemplate) {
                EnsureManager.ensureNotReachHere("isFeedCardTemplate is false, error!");
                feedEventCardInfo.isFeedCardTemplate = true;
            }
            FeedCardTemplateInfo feedCardTemplateInfo2 = feedEventCardInfo.feedCardTemplate;
            if (feedCardTemplateInfo2 != null) {
                feedCardTemplateInfo2.leftSlideType = param.LIZJ;
                FeedCardEventTrackInfo feedCardEventTrackInfo2 = feedCardTemplateInfo2.eventTrack;
                if (feedCardEventTrackInfo2 != null) {
                    feedCardEventTrackInfo2.transType = param.LIZIZ;
                    feedCardEventTrackInfo = feedCardEventTrackInfo2;
                }
                feedCardTemplateInfo2.eventTrack = feedCardEventTrackInfo;
                feedCardTemplateInfo = feedCardTemplateInfo2;
            }
            feedEventCardInfo.feedCardTemplate = feedCardTemplateInfo;
        } else {
            feedEventCardInfo = null;
        }
        aweme.feedEventCardInfo = feedEventCardInfo;
    }
}
